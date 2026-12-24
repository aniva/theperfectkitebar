# Experimental — 3-Hole 120° Single-Jig Hardware (OD 22 / ID 20 mm)

Self-contained experimental redesign of the `OD 22.00 mm / ID 20.00 mm` carbon-tube hardware for `theperfectkitebar`, unifying the **bar center piece**, **bar ends**, and **triangular drill jigs** onto a single 3-hole `120°` fastener pattern.

- **The Perfect Kite Bar (TPKB) Builder:** [`builder/builder.html`](builder/builder.html) (driven by [`builder/manifest.json`](builder/manifest.json)) — interactive 3D kite bar configurator & inspector with single-body JLC3DP **Print Pack (`.zip`)** + auto-generated **`PRINT_ORDER_GUIDE.md`** downloads.

---

## Directory & File Map

| Component | Manufacturing File (`.step`) | Editable SolidCraft Source (`.sc`) | Spec / Notes (`.md`) |
| :--- | :--- | :--- | :--- |
| **Bar Center Piece (v3, Ti SLM)** | [`bar_center_piece/bar-center-piece_22-20_3_holes_v3.step`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.step) | [`bar-center-piece_22-20_3_holes_v3.sc`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.sc) | [`bar-center-piece_22-20_3_holes_v3.md`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.md) |
| **Carbon Tube (`200 mm`, 22/20)** | [`carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step) | [`carbon-tube_22-20_200mm_3_holes_v3.sc`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.sc) | [`carbon-tube_22-20_200mm_3_holes_v3.md`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.md) |
| **Bar End (combined, PA12 SLS)** | [`bar_end/bar-end_22-20_3_holes_v3.step`](bar_end/bar-end_22-20_3_holes_v3.step) | [`bar-end_22-20_3_holes_v3.sc`](bar_end/bar-end_22-20_3_holes_v3.sc) | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) |
| **Bar End Body (single-body JLC3DP)** | [`bar_end/bar-end-body_22-20_3_holes_v3.step`](bar_end/bar-end-body_22-20_3_holes_v3.step) | *(from `bar-end_22-20_3_holes_v3.sc`)* | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) |
| **Bar End Knob (single-body JLC3DP)** | [`bar_end/bar-end-knob_22-20_3_holes_v3.step`](bar_end/bar-end-knob_22-20_3_holes_v3.step) | *(from `bar-end_22-20_3_holes_v3.sc`)* | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) |
| **Drill Jig — Home FDM (X1C)** | [`jig/drill-guide_3_holes_v3_od22_triangle_fdm.step`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.step) | [`drill-guide_3_holes_v3_od22_triangle_fdm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.sc) | [`drill-guide_3_holes_v3_od22_triangle_fdm.md`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.md) |
| **Drill Jig — Metal SLM (316L)** | [`jig/drill-guide_3_holes_v3_od22_triangle_slm.step`](jig/drill-guide_3_holes_v3_od22_triangle_slm.step) | [`drill-guide_3_holes_v3_od22_triangle_slm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_slm.sc) | [`drill-guide_3_holes_v3_od22_triangle_slm.md`](jig/drill-guide_3_holes_v3_od22_triangle_slm.md) |

### Shared Reference Docs
- **Unified Hole & Nut-Pocket Geometry:** [`docs/hole_geometry_spec.md`](docs/hole_geometry_spec.md)
- **Pre-Export Validation Checklist:** [`docs/cad_validation_checklist.md`](docs/cad_validation_checklist.md)

---

## Core Design Contracts (Do Not Break)

1. **Target Carbon Tube:** `OD 22.00 mm / ID 20.00 mm` (`1.00 mm` wall).
   - Center piece sleeve: `OD 19.93 mm` (`0.07 mm` diametral slip fit).
   - Bar end sleeve: `OD 19.90 mm` (`0.10 mm` diametral slip fit).
2. **Single-Jig 3-Hole `120°` Pattern (all 4 tube ends):**
   - Axial spacing from the carbon-tube cut end: **`14.0 / 28.0 / 42.0 mm`** (`14.0 mm` pitch).
   - Hole 1 (`d = 14.0 mm`) always enters from **`0°` (`+Z`, straight UP)**; Holes 2 & 3 follow at `120°` increments with **`180°` Z-rotational symmetry** on the center piece so one triangular jig drills all 4 tube ends identically.
   - Moving along `-X` from the tube cut end (`X = 0` on bar end, `X = -20` on center piece):
     - `d = 14 mm`: bolt entry `+Z` (`0°`)
     - `d = 28 mm`: bolt entry `(+0.866 Y, -0.5 Z)` (`+120°` / `240°`)
     - `d = 42 mm`: bolt entry `(-0.866 Y, -0.5 Z)` (`-120°` / `120°`)
3. **Unified M2 Fastener Anatomy (center piece & bar end):**
   - `Ø 2.20 mm` clearance bore, `Ø 3.80 mm × 90°` (`0.80 mm` deep) countersink.
   - Internal nut seat at **`r = +2.035 mm`** past centerline (`7.93 mm` bolt grip on center piece, `7.915 mm` on bar end).
   - `3.70 mm` AF regular hex (2 flats parallel to `X`), drafted outward at **`2.50°`** per wall, with a **`45°` outer hex chamfer**.
4. **Minimum Wall Thickness & Powder Drainage:**
   - **Center piece (SLM Ti-6Al-4V):** **`> 1.20 mm` everywhere** (`≥ 1.24 mm` sleeve, `≥ 1.80 mm` center funnel).
   - **Bar end (SLS PA12):** `≥ 1.30 mm` internal bolt pillars, `≥ 1.45 mm` curved channel casings, continuous hollow central bore from `X = -5 mm` dome out `X = -94 mm` rear (**zero trapped powder**).
   - **Drill jigs:** `≥ 0.80 mm` for JLC3DP SLM 316L; zero-support upright print (`Z = 0`) for Bambu X1C FDM (ASA/PETG).

---

## Guide for AI Agents Working on These Files

> **Prerequisites (for AI agents & parametric edits):** Editing the `.sc` source files requires **SolidCraft** and the **SolidCraft MCP server** connected to your AI agent (headless SMLib B-rep kernel). If you only want to inspect, slice, or manufacture the parts, use the exported **`.step`** files directly in any CAD tool or slicer.

Follow these rules when modifying the `.sc` files with SolidCraft MCP:

1. **Edit `.sc`, not `.step`:** Open the `.sc` parametric source file so you can edit timeline features cleanly (`timeline.edit`, `sketch.move_points`), then re-export `.step` with `finalize_part` and save `.sc` with `file.save`.
2. **Bar end validation mode:** `bar-end_22-20_3_holes_v3.sc` builds on top of the upstream Shapr3D STEP (which has 28 pre-existing SMLib tolerance quirks in the unmodified horn/knob). Run `diagnostics.validation {"mode": "off"}` before editing, and pass `allow_multiple: true` to `finalize_part` (2 bodies: `end v7 22x20` + `end v7 22x20 knob`).
3. **Avoid coincident Boolean seams:**
   - Inset boolean chamfer tools by `~0.05 mm` inward so they cleanly intersect drafted walls (prevents `0.002 mm²` annular sliver faces).
   - Offset curved cutter radii by `~0.05 mm` when cutting into an existing cylinder of the same nominal radius (e.g., `R = 6.95 mm` bore into an existing `R = 7.00 mm` bore).
4. **Always run the validation checklist before committing:**
   - Follow [`docs/cad_validation_checklist.md`](docs/cad_validation_checklist.md): verify `finalize_part` (`ok: true`), `inspect.holes` (`0.000°` deviation), sliver audit (`< 1.5 mm²`), and `XZ` / `XY` / `YZ` cross-sections for walls and powder drainage.
   - Hide all construction sketches (`browser.visibility {"folder": "sketches", "visible": false}`) before saving `.sc`, and keep each part's `.md` spec in sync with any dimension or volume changes.
