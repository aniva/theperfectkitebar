# V-Splitter — Trim Variant 5 (SLM Titanium `TC4`, 4 mm Sheeting × 1.7–2.0 mm Front Lines)

> **Status:** FEA Validated (`SF 2.15×` @ `300 kgf` Peak / `SF 1.29×` @ `500 kgf` Ultimate) — Ready for Test Print & SLM Ti Order
> **Promotion Target:** `hardware/trim/sheeting_rope_4mm/front_line_1.7-2.0mm/v-splitter/variant_5/`
> **Interactive 3D Viewer:** [The Perfect Kite Bar (TPKB) Builder](https://aniva.github.io/theperfectkitebar/experimental/builder/builder.html)

Eliminates the last polymer component from the primary front-line load path (`Ti QR → Dyneema → Ti Swivel → Dyneema → Ti V-Splitter → Dyneema → Kite`).

![V-Splitter V5 — SLM Titanium (9.84 g, 17-20 Mark)](v-splitter_v5_4x20_slm.png)

---

## Final Geometry & Manufacturing Specs

- **Architecture:** Open two-plate tapered truss (`2.50 mm` parallel Ti plates + `0.30 mm` raised `17-20` text marks on both cheeks, `5.60 mm` open center channel) with a compact **`Ø 12.6 mm` bottom stem**, **solid `Ø 4.36 mm` sheeting saddle pin** (parallel `4 mm` sheeting lines end-to-end), **asymmetric left-wing inner wall gussets**, `Ø 4.48 mm` round right-shoulder pin, and `4.40 mm` rounded left safety wing (`R = 2.5 mm` under-wing fillet).
- **Envelope:** `34.75 × 23.70 × 11.20 mm` (includes raised `17-20` cheek markings)
- **Volume & Mass:** `2,221.2 mm³` (**`9.84 g`** in SLM Ti-6Al-4V, 1 closed watertight solid, `284` faces)
- **Symmetry:** Equal `13.00 mm` lever arms from the sheeting saddle (`Y = 0`) to both the left safety bore (`Y = +13.0 mm`) and right round shoulder pin (`Y = -13.0 mm`) for dead-level trim indication at 12 o'clock.
- **Thinnest Structural Wall:** `2.35 mm` (`0` violations below JLC3DP's `1.50 mm` SLM Ti floor).
- **Zero Sharp Rope Edges:**
  - Outer plate faces (perimeter, tapered struts, bottom stem, trapezoidal window, left wingtip): `R = 0.80 mm`
  - Inner plate edges (continuous uniform perimeter `R = 0.50 mm`, inner trapezoidal window `R = 0.75 mm`, left wing inner bottom `R = 0.55 mm`)
  - Solid `Ø 4.20 mm` sheeting saddle pin concave rope channel: `R = 1.20 mm` root fillets
  - Right `Ø 4.50 mm` shoulder pin roots: `R = 0.45 mm`
  - Left `Ø 5.20 mm` safety bore bell-mouths: `R = 1.00 mm` top / `R = 0.45 mm` bottom
- **Mandatory Post-Processing (SLM Ti):** Hand-polish all Dyneema contact surfaces (`80 → 200 → 600 → 1000` grit + `12 → 7 → 3 µm` diamond paste) before rigging.

---

## 3D FEA Validation Summary (SLM Ti-6Al-4V, `E = 110 GPa`, `ν = 0.34`, Yield `σ_y = 800 MPa`)

![V-Splitter V5 3D FEA Von Mises Stress (300 kgf Peak, 30° V-Spread)](v-splitter_v5_4x20_slm_fea.png)

Evaluated on a **44,600-tet 3D linear elasticity mesh** (`gmsh` + `scikit-fem`) under worst-case **`30°` full V-split spread (`±15°` each front line)** with the upper solid sheeting saddle pin arc constrained:

| Load Case | Total Load | 99.5th %ile (Bulk) | Max Disp. | Safety Factor (`800 MPa` Yield) | Target |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **Operating** | `150 kgf` (`1.47 kN`) | `150 MPa` | `0.044 mm` | **`5.34×`** (`2.65×` BC edge) | PASS |
| **Peak / Jump** | `300 kgf` (`2.94 kN`) | `300 MPa` | `0.087 mm` | **`2.67×`** | PASS (`≥ 1.5×`) |
| **Ultimate / Proof** | `500 kgf` (`4.91 kN`) | `500 MPa` | `0.145 mm` | **`1.60×`** | PASS (`≥ 1.0×`) |
| **Flag-Out (Left Wing Only)** | `150 kgf` (`1.47 kN`) | `515 MPa` (max) | `0.194 mm` | **`1.55×`** | PASS |
| **Bottom Saddle Pin (`Ø 4.36 mm`)** | `300 / 500 kgf` | `171 / 284 MPa` (max) | — | **`4.69×` @ 300 / `2.82×` @ 500** | PASS |
| **Right Shoulder Pin (`Ø 4.48 mm`)** | `300 / 500 kgf` | `222 / 370 MPa` (max) | — | **`3.60×` @ 300 / `2.16×` @ 500** | PASS |

---

## Files

| File | Description |
| :--- | :--- |
| [`v-splitter_v5_4x20_slm.step`](v-splitter_v5_4x20_slm.step) | Manufacturing single-body STEP (1 closed solid, fully filleted, ready for JLC3DP SLM Ti) |
| [`v-splitter_v5_4x20_slm.stl`](v-splitter_v5_4x20_slm.stl) | High-detail STL mesh for FDM/SLA fit-check prototyping |
| [`v-splitter_v5_4x20_slm.sc`](v-splitter_v5_4x20_slm.sc) | SolidCraft assembly/fillet history (mirrors Shapr3D half-body across `YZ` + applies all fillets) |
| [`v-splitter_v5_4x17_slm_sharpr3d.step`](v-splitter_v5_4x17_slm_sharpr3d.step) | Editable Shapr3D half-body source (`-X` half) |
| [`v-splitter_v5_4x20_slm.png`](v-splitter_v5_4x20_slm.png) | Rendered preview of final `9.84 g` SLM Ti V-Splitter V5 |
| [`v-splitter_v5_4x20_slm_fea.png`](v-splitter_v5_4x20_slm_fea.png) | 3D FEA von Mises stress contour plot (`300 kgf` peak, `30°` V-spread) |
| [`v-splitter_4x20_slm_sharpr3d.dxf`](v-splitter_4x20_slm_sharpr3d.dxf) | 2D profile DXF export from Shapr3D |
