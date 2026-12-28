# Experimental — Next-Gen Zero-Plastic Titanium Load Path & 3-Hole 120° Hardware

> **Core Architecture (Zero-Plastic Primary Load Path):**
> **`Ti (QR / Mini CL) → Dyneema → Ti (Swivel / Auto-Untwist) → Dyneema → Ti (V-Splitter) → Dyneema → Kite`**

Self-contained experimental R&D workspace for `theperfectkitebar`, covering the **3-hole `120°` single-jig `OD 22 / ID 20 mm` bar hardware**, the **Auto-Untwist V5 Titanium Swivel**, the **SLM Titanium V-Splitter**, the **Mini Chicken Loop (Seatbelt-Style Click-In)** option, and full **FEA validation** prior to promotion into `hardware/` under new variant IDs.

- **The Perfect Kite Bar (TPKB) Builder (3D Viewer):** **[Open Live 3D Builder](https://aniva.github.io/theperfectkitebar/experimental/builder/builder.html)** ([source](builder/builder.html), [manifest](builder/manifest.json)) — interactive 3D kite bar, **Auto-Untwist Swivel V5**, **V-Splitter V5**, and **Quick Release V6** configurator & inspector (brushed titanium for Ti SLM, rough dark charcoal MJF for SLS/MJF parts) with single-body JLC3DP **Print Pack (`.zip`)** + auto-generated **`PRINT_ORDER_GUIDE.md`** downloads.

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

Each subsystem lives in its own folder under `experimental/` so [`builder/manifest.json`](builder/manifest.json) and [`site/catalog.json`](site/catalog.json) stay decoupled while every field-proven component promotes cleanly 1:1 into the main [`hardware/`](../hardware/) tree under a descriptive `variant_<concept_slug>` directory (per [`docs/naming_migration.md`](../docs/naming_migration.md)):

| Component | Status | Manufacturing File (`.step`) | Editable SolidCraft Source (`.sc`) | Spec / Notes (`.md`) | Promotion Target (`hardware/`) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Bar Center Piece (`v4_split`, 45 mm Hub, Ti SLM)** | Ready | [`bar_center_piece/bar-center-piece_22-20_3_holes_v4_split.step`](bar_center_piece/bar-center-piece_22-20_3_holes_v4_split.step) *(79.6 g, 25 mm throat / MAX flared rim, Ø 4 mm hourglass pin)* | [`bar-center-piece_22-20_3_holes_v4_split.sc`](bar_center_piece/bar-center-piece_22-20_3_holes_v4_split.sc) | [`bar-center-piece_22-20_3_holes_v4_split.md`](bar_center_piece/bar-center-piece_22-20_3_holes_v4_split.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_inline_split_3hole/` |
| **Bar Center Piece (`v3` Single-Slot, 40 mm Hub, Ti SLM)** | Ready | [`bar_center_piece/bar-center-piece_22-20_3_holes_v3.step`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.step) *(76.0 g, 20 mm throat / MAX flared rim)* | [`bar-center-piece_22-20_3_holes_v3.sc`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.sc) | [`bar-center-piece_22-20_3_holes_v3.md`](bar_center_piece/bar-center-piece_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub_3hole/` |
| **Carbon Tube (`200 mm`, 22/20)** | Reference | [`carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.step) | [`carbon-tube_22-20_200mm_3_holes_v3.sc`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.sc) | [`carbon-tube_22-20_200mm_3_holes_v3.md`](carbon_tube/carbon-tube_22-20_200mm_3_holes_v3.md) | *(CAD reference only — not promoted to `hardware/`)* |
| **Bar End Body (single-body JLC3DP)** | Ready | [`bar_end/bar-end-body_22-20_3_holes_v3_native.step`](bar_end/bar-end-body_22-20_3_holes_v3_native.step) *(M2×20 nut saddles, open rear U-turn arch, 154° knob entry)* | [`bar-end_22-20_3_holes_v3_native.sc`](bar_end/bar-end_22-20_3_holes_v3_native.sc) | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_3hole/` |
| **Bar End Knob (single-body JLC3DP)** | Ready | [`bar_end/bar-end-knob_22-20_3_holes_v3_native.step`](bar_end/bar-end-knob_22-20_3_holes_v3_native.step) | *(from `bar-end_22-20_3_holes_v3_native.sc`)* | [`bar-end_22-20_3_holes_v3.md`](bar_end/bar-end_22-20_3_holes_v3.md) | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_3hole/` |
| **Drill Jig — Home FDM (X1C)** | Ready | [`jig/drill-guide_3_holes_v3_od22_triangle_fdm.step`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.step) | [`drill-guide_3_holes_v3_od22_triangle_fdm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.sc) | [`drill-guide_3_holes_v3_od22_triangle_fdm.md`](jig/drill-guide_3_holes_v3_od22_triangle_fdm.md) | `hardware/tools/drilling/2mm_bolt/` |
| **Drill Jig — Metal SLM (316L)** | Ready | [`jig/drill-guide_3_holes_v3_od22_triangle_slm.step`](jig/drill-guide_3_holes_v3_od22_triangle_slm.step) | [`drill-guide_3_holes_v3_od22_triangle_slm.sc`](jig/drill-guide_3_holes_v3_od22_triangle_slm.sc) | [`drill-guide_3_holes_v3_od22_triangle_slm.md`](jig/drill-guide_3_holes_v3_od22_triangle_slm.md) | `hardware/tools/drilling/2mm_bolt/` |
| **Auto-Untwist Swivel (Ti SLM + MJF)** | Prototype | [`swivel/variant_5/`](swivel/variant_5/) *(2× knotted ends shaft + half-rings + bell cap)* | [`swivel/variant_5/*.sc`](swivel/variant_5/) | [`swivel/variant_5/README.md`](swivel/variant_5/README.md) | `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/{swivel_housing_and_shaft,swivel_cap}/variant_autountwist/` |
| **Ti V-Splitter (SLM Ti TC4)** | FEA Validated | [`trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/`](trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/) *(open two-plate Ti, 9.84 g, SF 2.67× @ 300 kgf)* | [`v-splitter_v5_4x20_slm.sc`](trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/v-splitter_v5_4x20_slm.sc) | [`README.md`](trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/README.md) | `hardware/trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v_splitter/variant_ti_open/` |
| **Bar Stoppers (MJF Cord-Lock Prototypes)** | Prototype | [`bar_stopper/`](bar_stopper/) *(`variant_compliant_cordlock`, `variant_bungee_cordlock`, `variant_1`)* | [`bar_stopper/**/*.sc`](bar_stopper/) | [`compliant`](bar_stopper/variant_compliant_cordlock/README.md) · [`bungee`](bar_stopper/variant_bungee_cordlock/README.md) | `hardware/trim/sheeting_rope_4mm/bar_stopper/variant_<slug>/` |
| **Experimental Docs & 3D Catalog Site** | Staging | [`site/index.html`](site/index.html) · [`site/hardware.html`](site/hardware.html) · [`builder/builder.html`](builder/builder.html) | — | [`site/catalog.json`](site/catalog.json) · [`builder/manifest.json`](builder/manifest.json) | GitHub Pages (`docs/` or root static site) |
| **Mini Chicken Loop (Seatbelt CL)** | Concept | *(tracked in main repo)* | — | [`seatbelt_cl/README.md`](../hardware/quick_release/seatbelt_cl/README.md) | `hardware/quick_release/seatbelt_cl/` *(already in `hardware/`)* |

> **Promotion Checklist (when moving a part out of `experimental/`):**
> 1. Copy `.step`, `.sc`, `.md` (plus `.stl` + `.png` preview to match main `hardware/` conventions) into the target `variant_*` directory.
> 2. Keep part filenames self-describing (`<part>_<dims>_<process>.step`) so flat directories like `hardware/tools/drilling/2mm_bolt/` never collide with legacy files.
> 3. Update `docs/validation.md`, `docs/changelog.md`, and the parent component `README.md` in `hardware/`.

### Shared Reference Docs
- **Core Design Contracts (Do Not Break):** [`docs/design_contracts.md`](docs/design_contracts.md)
- **Unified Hole & Nut-Pocket Geometry:** [`docs/hole_geometry_spec.md`](docs/hole_geometry_spec.md)
- **Gold-Standard Dovetail O-Ring Groove Spec:** [`docs/oring_groove_spec.md`](docs/oring_groove_spec.md)
- **Pre-Export Validation Checklist:** [`docs/cad_validation_checklist.md`](docs/cad_validation_checklist.md)
- **Guide for AI Agents Working on These Files:** [`docs/ai_agent_guide.md`](docs/ai_agent_guide.md)
