# Experimental — Next-Gen Zero-Plastic Titanium Load Path & 3-Hole 120° Hardware

> **Core Architecture (Zero-Plastic Primary Load Path):**
> **`Ti (QR / Mini CL) → Dyneema → Ti (Swivel / Auto-Untwist) → Dyneema → Ti (V-Splitter) → Dyneema → Kite`**

Self-contained experimental R&D workspace for `theperfectkitebar`, covering the **3-hole `120°` single-jig `OD 22 / ID 20 mm` bar hardware**, the **Auto-Untwist V5 Titanium Swivel**, the **SLM Titanium V-Splitter**, the **Mini Chicken Loop (Seatbelt-Style Click-In)** option, and full **FEA validation** prior to promotion into `hardware/` under new variant IDs.

- **The Perfect Kite Bar (TPKB) Builder:** [`builder/builder.html`](builder/builder.html) (driven by [`builder/manifest.json`](builder/manifest.json)) — interactive 3D kite bar configurator & inspector with single-body JLC3DP **Print Pack (`.zip`)** + auto-generated **`PRINT_ORDER_GUIDE.md`** downloads.

---

## Roadmap

### 1. Auto-Untwist V5 Swivel Shaft & Center Hub
- **Swivel & Shaft Baseline (from Variant 4):**
  - **Bearing:** `51103CE` ceramic thrust bearing (unchanged).
  - **Swivel housing:** Recommended `36 mm` long × `4.5 mm` loop dia (`swivel-housing_4.5x36x17x3x9_slm`, SLM **Titanium TC4**); also `42 mm` (`4.5 mm` loop) and heavy `45 mm` (`5 mm` loop).
  - **Swivel shaft:** Base on `swivel-shaft_17x3x9_slm` (SLM **Titanium TC4**), hollow center bore for **straight non-bungee safety line** down to `Safety Line Ring`.
  - **Cap & retainer:** Reuse `swivel-cap_sls` + `swivel-cap-retainer_sls` (print **MJF PA11-HP** for cold-water impact/ductility).
  - **V5 key change:** Shaft/cap interface must accept **2× separate knotted ends** of the `4 mm` sheeting line coming down from the perpendicular two-hole separator — **not** a single lark's-head loop.
- **Sheeting Line Architecture (Locked):**
  - **Rope:** `4 mm` Marlow Excel Racing or Evolution Race (low-friction / spliceable).
  - **Routing:** **Single continuous line** looped through the **Ti V-Splitter** at top (guarantees equal tension on both legs) → both legs pass down through the **two-hole perpendicular separator** in the bar center piece → **2× knots at the QR / swivel shaft** (no lark's-head pass-through; no bulky figure-8 knots inside the bar).
  - **Length budget:** `60 cm` throw + `25–30 cm` to V-splitter (×2 legs) + knot/splice allowance.
- **Bar Center Piece & Carbon Tube Evolution (3-Hole `120°` v3 → Auto-Untwist Hub):**
  - **Carbon tube:** `OD 22.00 mm / ID 20.00 mm` (in stock; optional future test: `OD 23 × ID 20 mm`).
  - **Target `500 mm` bar width:** Center body grows from `~40 mm` (V8) to **`~45 mm`** for the perpendicular two-hole separator → `(450 - 45) / 2 = 202.5 mm` → **`2× 200 mm`** off-the-shelf tubes.

### 2. New SLM Titanium V-Splitter (`TC4 / Ti-6Al-4V`)
- Eliminates the last polymer part from the primary front-line load path.
- **Smooth internal saddle/pin (`R ≥ 3–4 mm`)** so the continuous `4 mm` sheeting loop slides/equalizes freely, plus rounded exit chamfers for `1.4 / 1.7 mm` front lines.
- **Minimum wall thickness:** `> 1.20 mm` everywhere (SLM Ti).
- **Mandatory interior polishing:** `80 → 200 → 600 → 1000` grit + `12 → 7 → 3 µm` diamond paste (raw SLM Ti will chew Dyneema).
- *Alternative to evaluate:* Flat **SendCutSend `.187"` Grade 5 Ti** load plate (stronger wrought grain, smoother surface, cheaper) + optional snap-on non-structural MJF fairing (e.g., Insta360 mount).

### 3. Mini Chicken Loop (CL) Variant *(vs. Rope QR V6)*
- **Shared core:** Ti Swivel + 3-hole `120°` Center Hub + Ti V-Splitter.
- **Two swappable bottom ends:**
  - **Rope QR (V6):** sliding-rope attachment.
  - **Mini CL (Seatbelt-Style Click-In):** push-away **MJF PA11-HP** cuff + **SendCutSend Grade 5 Ti** tongue & pivoting latch + short stiffened **PU-tube chicken loop** (`4 mm SK78` core) + replaceable `2.5 mm` bungee or `316 SS` return spring.
  - Existing concept spec & interactive prototype: [`hardware/quick_release/seatbelt_cl/README.md`](../hardware/quick_release/seatbelt_cl/README.md) and [`docs/seatbelt_cl_prototype.html`](../docs/seatbelt_cl_prototype.html).

### 4. FEA Validation Plan & Prototype Gate
Run static linear (plus contact where pins engage) FEA across all primary metal load-path components using consistent load cases:
- **Operating:** `150 kgf` (`~1.47 kN`)
- **Peak / Jump / Gust:** `300 kgf` (`~2.94 kN`)
- **Ultimate / Proof target:** `450–500 kgf` (`~4.4–4.9 kN`)
- **Target Safety Factor:** **`≥ 1.5×` at peak / `≥ 1.0×` at ultimate** against **SLM Ti-6Al-4V yield `~800 MPa`** (`~880 MPa` for wrought SendCutSend Grade 5 Ti).

| Priority | Part | Critical Stress Mode |
| :--- | :--- | :--- |
| **1** | **Ti QR / Mini CL** *(shackle, claw, tongue, latch)* | Pin bearing, net-section tension, latch contact & shear |
| **2** | **Ti Swivel Housing & Shaft** (`4.5×36` & `5×45`) | Neck tension + bending around `51103CE` bearing seat |
| **3** | **Ti V-Splitter** *(new)* | Saddle bearing + Y-split angle tension (`15°–30°` spread) |
| **4** | **3-Hole `120°` Center Hub + Carbon Tube** | M2 bolt shear + **carbon laminate bearing/tear-out** at 3× `Ø 2.2 mm` holes |

> **Prototype Gate:** Test fit/kinematics in **SLA/SLS** (`~$10–$20 USD`) before ordering SLM Titanium. Pair FEA with physical **hanging-bodyweight / pull proof tests** to cover SLM porosity and fatigue.

---

## Directory, File Map & Promotion to `hardware/`

Each subsystem lives in its own flat folder under `experimental/` so [`builder/manifest.json`](builder/manifest.json) stays decoupled while every field-proven component promotes cleanly 1:1 into the main [`hardware/`](../hardware/) tree under the next sequential `variant_*` ID:

| Component | Status | Manufacturing File (`.step`) | Editable SolidCraft Source (`.sc`) | Spec / Notes (`.md`) | Promotion Target (`hardware/`) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Bar Center Piece (v3, Ti SLM)** | Ready | [`bar_center_piece/bar-center-piece_22-20_3_holes_v3.step`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.step) | [`bar-center-piece_22-20_3_holes_v3.sc`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.sc) | [`bar-center-piece_22-20_3_holes_v3.md`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_9/` |
| **Carbon Tube (`200 mm`, 22/20)** | Reference | [`carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step) | [`carbon-tube_22-20_200mm_3_holes_v3.sc`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.sc) | [`carbon-tube_22-20_200mm_3_holes_v3.md`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.md) | *(CAD reference only — not promoted to `hardware/`)* |
| **Bar End Body (single-body JLC3DP)** | Ready | [`bar_end/bar-end-body_22-20_3_holes_v3.step`](bar_end/bar-end-body_22-20_3_holes_v3.step) | [`bar-end_22-20_3_holes_v3.sc`](bar_end/bar-end_22-20_3_holes_v3.sc) | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_8/` |
| **Bar End Knob (single-body JLC3DP)** | Ready | [`bar_end/bar-end-knob_22-20_3_holes_v3.step`](bar_end/bar-end-knob_22-20_3_holes_v3.step) | *(from `bar-end_22-20_3_holes_v3.sc`)* | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_8/` |
| **Drill Jig — Home FDM (X1C)** | Ready | [`jig/drill-guide_3_holes_v3_od22_triangle_fdm.step`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.step) | [`drill-guide_3_holes_v3_od22_triangle_fdm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.sc) | [`drill-guide_3_holes_v3_od22_triangle_fdm.md`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.md) | `hardware/tools/drilling/2mm_bolt/` |
| **Drill Jig — Metal SLM (316L)** | Ready | [`jig/drill-guide_3_holes_v3_od22_triangle_slm.step`](jig/drill-guide_3_holes_v3_od22_triangle_slm.step) | [`drill-guide_3_holes_v3_od22_triangle_slm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_slm.sc) | [`drill-guide_3_holes_v3_od22_triangle_slm.md`](jig/drill-guide_3_holes_v3_od22_triangle_slm.md) | `hardware/tools/drilling/2mm_bolt/` |
| **Auto-Untwist Swivel (V5, Ti SLM + MJF)** | Planned | `swivel/` *(2× knotted ends shaft + cap)* | `swivel/*.sc` | `swivel/*.md` | `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/{swivel_housing_and_shaft,swivel-cap}/variant_5/` |
| **V-Splitter (SLM Ti TC4 / Gr5 Plate)** | Planned | `v_splitter/` *(R ≥ 3–4 mm saddle)* | `v_splitter/*.sc` | `v_splitter/*.md` | `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v-splitter/variant_5/` *(and `front_line_1.7mm/.../variant_5/`)* |
| **Mini Chicken Loop (Seatbelt CL)** | Concept | *(tracked in main repo)* | — | [`seatbelt_cl/README.md`](../hardware/quick_release/seatbelt_cl/README.md) | `hardware/quick_release/seatbelt_cl/` *(already in `hardware/`)* |

> **Promotion Checklist (when moving a part out of `experimental/`):**
> 1. Copy `.step`, `.sc`, `.md` (plus `.stl` + `.png` preview to match main `hardware/` conventions) into the target `variant_*` directory.
> 2. Keep part filenames self-describing (`<part>_<dims>_<process>.step`) so flat directories like `hardware/tools/drilling/2mm_bolt/` never collide with legacy files.
> 3. Update `docs/validation.md`, `docs/changelog.md`, and the parent component `README.md` in `hardware/`.

### Shared Reference Docs
- **Unified Hole & Nut-Pocket Geometry:** [`docs/hole_geometry_spec.md`](docs/hole_geometry_spec.md)
- **Gold-Standard Dovetail O-Ring Groove Spec:** [`docs/oring_groove_spec.md`](docs/oring_groove_spec.md)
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
   - **Center piece & V-splitter (SLM Ti-6Al-4V):** **`> 1.20 mm` everywhere** (`≥ 1.24 mm` sleeve, `≥ 1.80 mm` center funnel).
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
