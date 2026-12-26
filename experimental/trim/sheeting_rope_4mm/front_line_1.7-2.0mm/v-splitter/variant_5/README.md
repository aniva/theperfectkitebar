# V-Splitter — Trim Variant 5 (SLM Titanium `TC4`, 4 mm Sheeting × 1.7–2.0 mm Front Lines)

> **Status:** FEA Validated (`SF 2.15×` @ `300 kgf` Peak / `SF 1.29×` @ `500 kgf` Ultimate) — Ready for Test Print & SLM Ti Order
> **Promotion Target:** `hardware/trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/`
> **Interactive 3D Viewer:** [The Perfect Kite Bar (TPKB) Builder](https://aniva.github.io/theperfectkitebar/experimental/builder/builder.html)

Eliminates the last polymer component from the primary front-line load path (`Ti QR → Dyneema → Ti Swivel → Dyneema → Ti V-Splitter → Dyneema → Kite`).

---

## Final Geometry & Manufacturing Specs

- **Architecture:** Open two-plate tapered truss (`2.50 mm` parallel Ti plates, `5.60 mm` open center channel) connected by a hollow `4 mm` sheeting saddle, a `Ø 4.50 mm` round right-shoulder pin, and a `4.40 mm` rounded left safety wing.
- **Envelope:** `34.2 × 28.5 × 10.6 mm`
- **Volume & Mass:** `2,661.2 mm³` (**`11.8 g`** in SLM Ti-6Al-4V)
- **Symmetry:** Equal `13.00 mm` lever arms from the sheeting saddle (`Y = 0`) to both the left safety bore (`Y = +13.0 mm`) and right round shoulder pin (`Y = -13.0 mm`) for dead-level trim indication at 12 o'clock.
- **Thinnest Structural Wall:** `1.70 mm` on the hollow `4 mm` sheeting saddle (`OD 8.40 / ID 5.00 mm`, `0` violations below JLC3DP's `1.50 mm` SLM Ti floor).
- **Zero Sharp Rope Edges:**
  - Outer plate faces (perimeter, tapered struts, bottom stem, trapezoidal window, hollow saddle bore, left wingtip): `R = 0.80 mm`
  - Inner plate edges (top rails `R = 0.45 mm`, bottom cheeks `R = 0.75 mm`)
  - `4 mm` sheeting saddle concave rope channel: `R = 1.35 mm` root fillets
  - Right `Ø 4.50 mm` shoulder pin roots: `R = 0.45 mm`
  - Left `Ø 5.20 mm` safety bore bell-mouths: `R = 1.00 mm` top / `R = 0.45 mm` bottom
- **Mandatory Post-Processing (SLM Ti):** Hand-polish all Dyneema contact surfaces (`80 → 200 → 600 → 1000` grit + `12 → 7 → 3 µm` diamond paste) before rigging.

---

## 3D FEA Validation Summary (SLM Ti-6Al-4V, `E = 110 GPa`, `ν = 0.34`, Yield `σ_y = 800 MPa`)

Evaluated under worst-case **`30°` full V-split spread (`±15°` each front line)** with the upper `4 mm` sheeting saddle arc constrained:

| Load Case | Total Load | Max Von Mises | 99.5th %ile | Max Disp. | Safety Factor (`800 MPa`) | Target |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **Operating** | `150 kgf` (`1.47 kN`) | `186 MPa` | `114 MPa` | `0.033 mm` | **`4.29×`** | PASS |
| **Peak / Jump** | `300 kgf` (`2.94 kN`) | `373 MPa` | `228 MPa` | `0.067 mm` | **`2.15×`** | PASS (`≥ 1.5×`) |
| **Ultimate / Proof** | `500 kgf` (`4.91 kN`) | `621 MPa` | `380 MPa` | `0.111 mm` | **`1.29×`** | PASS (`≥ 1.0×`) |
| **Flag-Out (Left Wing Only)** | `150 kgf` (`1.47 kN`) | `524 MPa` | — | `0.122 mm` | **`1.53×`** | PASS |

---

## Files

| File | Description |
| :--- | :--- |
| [`v-splitter_v5_4x20_slm.step`](v-splitter_v5_4x20_slm.step) | Manufacturing single-body STEP (1 closed solid, fully filleted, ready for JLC3DP SLM Ti) |
| [`v-splitter_v5_4x20_slm.stl`](v-splitter_v5_4x20_slm.stl) | High-detail STL mesh for FDM/SLA fit-check prototyping |
| [`v-splitter_v5_4x20_slm.sc`](v-splitter_v5_4x20_slm.sc) | SolidCraft assembly/fillet history (mirrors Shapr3D half-body across `YZ` + applies all fillets) |
| [`v-splitter_v5_4x17_slm_sharpr3d.step`](v-splitter_v5_4x17_slm_sharpr3d.step) | Editable Shapr3D half-body source (`-X` half) |
| [`v-splitter_4x20_slm_sharpr3d.dxf`](v-splitter_4x20_slm_sharpr3d.dxf) | 2D profile DXF export from Shapr3D |
