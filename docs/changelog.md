# Hardware Changelog

Summary of notable hardware additions, CAD updates, and field-validation milestones for **ThePerfectKiteBar (TPKB)**.

---

## 2026

### Dec 2026 — Experimental 3-Hole 120° Single-Jig Hardware (`experimental/`)
- **Experimental Redesign (22mm OD / 20mm ID):** Added self-contained **[`experimental/`](../experimental/README.md)** folder unifying the Ti SLM center piece, PA12 SLS bar end, `200 mm` carbon tube, and FDM/SLM triangular drill jigs on a single 3-hole `120°` M2 pattern (`14 / 28 / 42 mm` axial pitch), plus an interactive **[3D STEP Assembly Viewer](https://aniva.github.io/theperfectkitebar/experimental/viewer.html)** (Three.js + `occt-import-js`).

### Dec 2026 — V-Splitter Variant 4 (Integrated Insta360 X5 Mount)
- **Trim (4mm / 1.7mm V-Splitter Variant 4):** Added a bolt-clamped, no-tangle **Insta360 X5 line-mount V-splitter** (`v-splitter_I360X5_4x17_bolt_mjf.*`, MJF) under [Trim](../hardware/trim/README.md) ([Test Flight Video](https://youtu.be/Sfsh_cYUHtU)).

### Oct–Nov 2026 — Bar Center Piece Variant 8 (SLM Titanium) & QR Validation
- **Bar Center Piece Variant 8 (22mm OD):** Added the [Variant 8 Inline SLM Titanium Center-Hole Hub](../hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md#variant-8-inline-slm-titanium-center-hole-hub) for split 22mm OD / 20mm ID carbon tubes (`bar-center-piece_22-20_slm.*`), using the same 2mm bolt pattern and drilling jig as the bar ends. Now **fully validated in field use**, with installed photos and inside-hole polishing guidance added.
- **Quick Release Variant 5 & Variant 6:** Updated [Quick Release](../hardware/quick_release/README.md) status to **fully validated** from multi-season field testing (no accidental pin release observed; see [Validation Status](validation.md)).

### Sep 2026 — 8mm V-Splitter Variant 3 & 3D Print Material Updates
- **Trim (8mm V-Splitter):** Updated `v-splitter_8x2_mjf` CAD exports (`.step`, `.stl`, and preview) under [Trim](../hardware/trim/README.md).
- **3D Print Material Recommendations:** Updated material guidance in [Materials Guide](materials.md) — **3301PA** (SLS) recommended for new bar ends and center inserts, **PA11-HP** (MJF) preferred for V-splitters, and **PA12-HP** retained as the cleat base baseline.

### May 2026 — Trim, Tools & Variant Documentation Expansion
- **Bar & Trim Subfolders:** Added dedicated specification READMEs for [22mm Bar Ends](../hardware/bar/carbon_tube_od22_id20mm/bar_end/README.md), [24mm Bar Ends](../hardware/bar/carbon_tube_od24_id22mm/bar_end/README.md), and [22mm Center Piece](../hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md), plus updated [Trim](../hardware/trim/README.md) and [Tools](../hardware/tools/README.md) STL/STEP links.

---

## 2025

### Aug–Sep 2025 — Quick Release `.dxf` Laser-Cutting Exports
- **Quick Release:** Added `.dxf` laser-cutting exports across all M4 and M6 shackles and claws ([Quick Release](../hardware/quick_release/README.md)) and standardized Variant 5 & Variant 6 hardware documentation.

### Jun 2025 — Swivel 36mm Housing
- **Swivel:** Added a compact **36mm swivel housing** option alongside the 42mm and 45mm housings ([Swivel](../hardware/swivel/README.md)).

### May 2025 — New V-Splitter Variant & DIY Assembly Tools
- **Trim:** Added a new V-Splitter variant ([Trim](../hardware/trim/README.md)).
- **Tools:** Added [DIY Assembly Tools](../hardware/tools/README.md) — the **2mm bolt drilling jig** (SLM 316L + SLA adapters/alignment jig) and a **3D-printed Singer sewing presser foot** for stitching 3mm rope.
