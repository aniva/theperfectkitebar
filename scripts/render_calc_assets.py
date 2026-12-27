#!/usr/bin/env python3
"""
Render orthographic shaded transparent PNGs directly from the project's .stl CAD files
for use in docs/rope_calculator.html.
"""

import struct
from pathlib import Path
import numpy as np
from PIL import Image

REPO_ROOT = Path(__file__).resolve().parent.parent
HW = REPO_ROOT / "hardware"
OUT_DIR = REPO_ROOT / "images" / "calculator"


def load_stl(path: Path) -> tuple[np.ndarray, np.ndarray]:
    """Load binary STL triangles and face normals."""
    with open(path, "rb") as f:
        f.read(80)
        n = struct.unpack("<I", f.read(4))[0]
        dt = np.dtype([
            ("n", "<3f"),
            ("v1", "<3f"),
            ("v2", "<3f"),
            ("v3", "<3f"),
            ("attr", "<H"),
        ])
        data = np.fromfile(f, dtype=dt, count=n)
    verts = np.stack([data["v1"], data["v2"], data["v3"]], axis=1)  # (N, 3, 3)
    # Recompute geometric normals for clean shading
    e1 = verts[:, 1] - verts[:, 0]
    e2 = verts[:, 2] - verts[:, 0]
    normals = np.cross(e1, e2)
    lens = np.linalg.norm(normals, axis=1, keepdims=True)
    lens[lens == 0] = 1.0
    normals = normals / lens
    return verts, normals


def render_ortho(
    meshes: list[tuple[Path, tuple[int, int, int]]],
    axes: tuple[int, int, int],
    px_per_mm: float = 4.0,
    flip_y: bool = True,
    flip_x: bool = False,
    padding_px: int = 8,
) -> Image.Image:
    """
    Rasterize one or more (stl_path, base_rgb) meshes orthographically onto an RGBA image.
    axes = (u_axis, v_axis, depth_axis), where depth increases toward the camera.
    """
    all_verts = []
    all_norms = []
    all_colors = []

    for path, rgb in meshes:
        v, n = load_stl(path)
        all_verts.append(v)
        all_norms.append(n)
        all_colors.append(np.tile(np.array(rgb, dtype=np.float32), (len(v), 1)))

    verts = np.concatenate(all_verts, axis=0)
    norms = np.concatenate(all_norms, axis=0)
    colors = np.concatenate(all_colors, axis=0)

    u_ax, v_ax, d_ax = axes
    u = verts[:, :, u_ax].copy()
    v = verts[:, :, v_ax].copy()
    d = verts[:, :, d_ax].copy()

    if flip_x:
        u = -u
    if flip_y:
        v = -v

    u_min, u_max = u.min(), u.max()
    v_min, v_max = v.min(), v.max()

    # Supersample 2x for crisp anti-aliased edges
    ss = 2
    scale = px_per_mm * ss
    pad = padding_px * ss
    W = max(16, int(np.ceil((u_max - u_min) * scale)) + 2 * pad)
    H = max(16, int(np.ceil((v_max - v_min) * scale)) + 2 * pad)

    px = (u - u_min) * scale + pad
    py = (v - v_min) * scale + pad

    # Light direction in (u, v, d) view space
    nu = norms[:, u_ax] * (-1.0 if flip_x else 1.0)
    nv = norms[:, v_ax] * (-1.0 if flip_y else 1.0)
    nd = norms[:, d_ax]

    # Front-facing filter (allow both sides if normals are flipped, shade abs(nd))
    light_dir = np.array([-0.35, -0.45, 0.82], dtype=np.float32)
    light_dir /= np.linalg.norm(light_dir)
    n_view = np.stack([nu, nv, nd], axis=1)
    # Orient normal toward camera for double-sided safety
    flip_mask = n_view[:, 2] < 0
    n_view[flip_mask] *= -1.0

    ndotl = np.clip(np.sum(n_view * light_dir, axis=1), 0.0, 1.0)
    # Rim + ambient + specular highlight
    rim = np.clip(1.0 - np.abs(n_view[:, 2]), 0.0, 1.0) ** 2.2
    half_vec = light_dir + np.array([0.0, 0.0, 1.0], dtype=np.float32)
    half_vec /= np.linalg.norm(half_vec)
    spec = np.clip(np.sum(n_view * half_vec, axis=1), 0.0, 1.0) ** 24

    intensity = 0.28 + 0.65 * ndotl + 0.14 * rim
    tri_rgb = np.clip(colors * intensity[:, None] + 255.0 * 0.22 * spec[:, None], 0, 255).astype(np.uint8)

    zbuf = np.full((H, W), -1e9, dtype=np.float32)
    img_buf = np.zeros((H, W, 4), dtype=np.uint8)

    # Bounding boxes per triangle
    x0 = np.floor(px.min(axis=1)).astype(np.int32).clip(0, W - 1)
    x1 = np.ceil(px.max(axis=1)).astype(np.int32).clip(0, W - 1)
    y0 = np.floor(py.min(axis=1)).astype(np.int32).clip(0, H - 1)
    y1 = np.ceil(py.max(axis=1)).astype(np.int32).clip(0, H - 1)

    ax, ay = px[:, 0], py[:, 0]
    bx, by = px[:, 1], py[:, 1]
    cx, cy = px[:, 2], py[:, 2]
    area = (bx - ax) * (cy - ay) - (by - ay) * (cx - ax)

    valid = np.abs(area) > 1e-4
    for idx in np.nonzero(valid)[0]:
        xa, xb = x0[idx], x1[idx]
        ya, yb = y0[idx], y1[idx]
        if xb < xa or yb < ya:
            continue
        xs = np.arange(xa, xb + 1, dtype=np.float32)[None, :] + 0.5
        ys = np.arange(ya, yb + 1, dtype=np.float32)[:, None] + 0.5

        w0 = (bx[idx] - xs) * (cy[idx] - ys) - (by[idx] - ys) * (cx[idx] - xs)
        w1 = (cx[idx] - xs) * (ay[idx] - ys) - (cy[idx] - ys) * (ax[idx] - xs)
        w2 = (ax[idx] - xs) * (by[idx] - ys) - (ay[idx] - ys) * (bx[idx] - xs)
        a = area[idx]
        if a > 0:
            inside = (w0 >= 0) & (w1 >= 0) & (w2 >= 0)
        else:
            inside = (w0 <= 0) & (w1 <= 0) & (w2 <= 0)
        if not np.any(inside):
            continue

        inv_a = 1.0 / a
        z = (w0 * d[idx, 0] + w1 * d[idx, 1] + w2 * d[idx, 2]) * inv_a
        sub_z = zbuf[ya : yb + 1, xa : xb + 1]
        mask = inside & (z > sub_z)
        if np.any(mask):
            sub_z[mask] = z[mask]
            sub_img = img_buf[ya : yb + 1, xa : xb + 1]
            sub_img[mask, 0] = tri_rgb[idx, 0]
            sub_img[mask, 1] = tri_rgb[idx, 1]
            sub_img[mask, 2] = tri_rgb[idx, 2]
            sub_img[mask, 3] = 255

    im = Image.fromarray(img_buf, mode="RGBA")
    im = im.resize((W // ss, H // ss), Image.Resampling.LANCZOS)
    return im


def main() -> None:
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    nylon_dark = (72, 82, 98)
    nylon_light = (210, 218, 228)
    titanium = (155, 165, 178)
    mjf_grey = (92, 102, 118)

    renders = [
        # Bar End (OD 22mm, Variant 7): X horizontal, Z vertical, Y depth
        # Left bar end: light colour, flip_x=True so 100mm sleeve points RIGHT into the bar and J-horn is on the far LEFT
        ("bar_end_left.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.stl", nylon_light)], (0, 2, 1), True, True, 3.0),
        # Right bar end: dark colour, flip_x=False so 100mm sleeve points LEFT into the bar and J-horn is on the far RIGHT
        ("bar_end_right.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.stl", nylon_dark)], (0, 2, 1), True, False, 3.0),
        ("bar_end_knob_left.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end-knob_22-20_sls.stl", nylon_light)], (0, 2, 1), True, True, 3.0),
        ("bar_end_knob_right.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end-knob_22-20_sls.stl", nylon_dark)], (0, 2, 1), True, False, 3.0),
        # Center Piece Variant 7 (SLS clamp): X horizontal, Y vertical, Z depth
        ("center_v7.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m2.5x12_sls.stl", nylon_dark)], (0, 1, 2), True, False, 3.5),
        # Center Piece Variant 8 (SLM titanium hub): X horizontal, Z vertical, Y depth
        ("center_v8.png", [(HW / "bar/carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub/bar-center-piece_22-20_slm.stl", titanium)], (0, 2, 1), True, False, 3.0),
        # Swivel Assembly (housing + shaft + cap): Y horizontal, Z vertical, X depth
        ("swivel_assembly.png", [
            (HW / "swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_standard/swivel-housing_4.5x42x17x3x9_slm.stl", titanium),
            (HW / "swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_standard/swivel-shaft_17x3x9_slm.stl", titanium),
            (HW / "swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_cap/variant_standard/swivel-cap_sls.stl", nylon_dark),
        ], (1, 2, 0), True, False, 3.5),
        # Cleat Base + Trim Stopper: X vertical (rotated via axes=(2, 0, 1)), Z horizontal
        ("cleat_base.png", [
            (HW / "trim/sheeting_rope_4mm/cleat/variant_cl268/cleat-base_4_mjf.stl", mjf_grey),
        ], (2, 0, 1), True, False, 3.5),
        ("cleat_assembly.png", [
            (Path("/mnt/c/Users/me/Downloads/cleat-base_stopper_4_mjf.stl")
             if Path("/mnt/c/Users/me/Downloads/cleat-base_stopper_4_mjf.stl").exists()
             else HW / "trim/sheeting_rope_4mm/cleat/variant_cl268/cleat-base_stopper_4_mjf.stl", mjf_grey),
        ], (2, 0, 1), True, False, 3.5),
        ("trim_stopper.png", [
            (HW / "trim/sheeting_rope_4mm/cleat/variant_cl268/trim_stopper_4_mjf.stl", nylon_light),
        ], (2, 0, 1), False, False, 3.5),
        # V-Splitter: longer T-end on the left (flip_x=False) for the left-side safety line
        ("v_splitter.png", [
            (HW / "trim/sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.stl", mjf_grey),
        ], (1, 2, 0), True, False, 4.0),
        # QR Case: X horizontal, Z vertical, Y depth
        ("qr_case.png", [
            (HW / "quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.stl", nylon_dark),
        ], (0, 2, 1), True, False, 3.5),
    ]

    import argparse
    ap = argparse.ArgumentParser()
    ap.add_argument("--only", nargs="*", help="Only render specific output filenames")
    args = ap.parse_args()

    for fname, meshes, axes, fy, fx, ppm in renders:
        if args.only and fname not in args.only:
            continue
        im = render_ortho(meshes, axes=axes, px_per_mm=ppm, flip_y=fy, flip_x=fx)
        out = OUT_DIR / fname
        im.save(out)
        print(f"Rendered {fname}: {im.size}")


if __name__ == "__main__":
    main()
