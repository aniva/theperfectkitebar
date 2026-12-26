# `bar-center-piece_22-20_3_holes_v4_split.step` (v4 Split — 160.0 mm Overall, 50.0 mm Hub, Ø 5.0 mm Hourglass Divider)

100% native SolidCraft B-rep extending the `v3` titanium center piece to a **`50.0 mm` middle hub** (`160.0 mm` overall length, keeping the unchanged **`55.0 mm` sleeves** and **`14 / 14 / 14 / 13 mm`** single-jig `120°` hole spacing), an enlarged **`32.4 × 11.0 mm`** continuous toroidal center funnel with **`R = 1.80 mm`** outer rim roll-overs, and a **solid `Ø 5.0 mm` perpendicular hourglass divider pin (`R = 3.80 mm` flared roots)** splitting the aperture into two smooth auto-untwist line channels (`~13.7 × 11.0 mm` each).

## Target Carbon Tube & Fit
- **Target tube:** Two split carbon fiber tube halves, **OD `22.00 mm` / ID `20.00 mm`** (`1.00 mm` wall)
- **Sleeve OD:** **`19.930 mm`** (`R = 9.965 mm`)
- **Sleeve ID:** `17.450 mm` (`R = 8.725 mm`, **`1.24 mm` wall**)
- **Tube-to-sleeve clearance:** **`0.07 mm` diametral** (`0.035 mm` per side — tight slip fit)
- **Hub shoulder:** `|X| = 25.00 mm` (**`50.0 mm` middle section**, `OD 23.70 mm`, **`R = 0.40 mm`** outer shoulder fillets at `R = 11.85 mm` with a crisp `90°` inner root at `R = 9.965 mm` for flush carbon tube seating, plus a smooth internal stress-relief ramp `|X| = 18.5 → 25.0 mm`, `R = 9.50 → 8.725 mm`)

## Overall Dimensions & Mass
- **Bounding box:** `160.00 × 23.70 × 23.70 mm` (`X: -80.0 to +80.0 mm`)
- **Middle hub length:** **`50.0 mm`** (`X: -25.0 to +25.0 mm`)
- **Sleeve length:** **`55.0 mm`** per side (`|X| = 25.0 to 80.0 mm`)
- **O-ring end grooves:** Gold-standard dovetail groove (`experimental/docs/oring_groove_spec.md`) centered at `|X| = 76.80 mm` (`R = 8.465 mm` groove floor over `R = 7.20 mm` inner bore → **`1.265 mm` groove-floor wall**, `R = 0.32 mm` lip & floor fillets)
- **Minimum structural wall thickness:** **`1.240 mm`** (`> 1.20 mm` everywhere)
- **Volume:** `18,598.15 mm³` (`18.60 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~82.4 g`**

## Bolt Hole Placement (3 Holes per Side, 6 Total)
- **Pattern:** 3 evenly spaced holes per sleeve, **`120°` apart** around the tube, **`14.0 mm` pitch** along `X`.
- **Axial spacing from hub shoulder / carbon tube cut end (`|X| - 25`):** **`14 / 14 / 14 / 13 mm`** (`d = 14, 28, 42 mm` from cut end, `13 mm` from Hole 3 to sleeve tip).
- **First hole orientation:** Innermost hole (`|X| = 39.0 mm`) faces **straight up (`+Z`, `0°`)** for bolt entry, with its hex-nut pocket on `-Z` (bottom).
- **Drilling jig compatibility:** **100% compatible with the existing single 3-hole `120°` drill jig** (`180°` Z-rotational symmetry).

| Sleeve | `X` (`mm`) | Distance from hub shoulder (`mm`) | Bolt-Entry Angle (`0° = +Z`) | Bolt-Entry Surface Point `(X, Y, Z)` |
| :--- | :---: | :---: | :---: | :--- |
| **Left (`-X`)** | `-39.0` | `14.0` | `0°` (`+Z` top) | `(-39.0,  0.00, +9.97)` |
| **Left (`-X`)** | `-53.0` | `28.0` | `240°` | `(-53.0, +8.63, -4.98)` |
| **Left (`-X`)** | `-67.0` | `42.0` | `120°` | `(-67.0, -8.63, -4.98)` |
| **Right (`+X`)** | `+39.0` | `14.0` | `0°` (`+Z` top) | `(+39.0,  0.00, +9.97)` |
| **Right (`+X`)** | `+53.0` | `28.0` | `120°` | `(+53.0, -8.63, -4.98)` |
| **Right (`+X`)** | `+67.0` | `42.0` | `240°` | `(+67.0, +8.63, -4.98)` |

## Hole & Hardware Geometry
- **Fastener:** M2 countersunk bolts + M2 hex nuts (6× total), following [`../docs/hole_geometry_spec.md`](../docs/hole_geometry_spec.md).
- **Clearance bore:** `Ø 2.20 mm` (`7.13 mm` cylindrical depth; `7.93 mm` total from sleeve OD to nut seat)
- **Countersink (bolt-entry side):** `Ø 3.80 mm`, `90°` (`0.80 mm` deep)
- **Hex-nut pocket (opposite side):** Regular hex, `3.70 mm` across flats at the internal seat (`2.035 mm` past centerline), drafted outward at `2.5°` with a `45°` outer opening chamfer

## Split Center Sheeting-Line Aperture (Auto-Untwist)
- **Overall throat at `Z = 0`:** `32.4 × 11.0 mm` (`X: ±16.2`, `Y: ±5.5`) — `+10.0 mm` longer and `+0.6 mm` wider than `v3`.
- **Perpendicular Hourglass Divider Pin:**
  - **Center waist:** Solid **`Ø 5.00 mm`** circular cylinder (`R = 2.50 mm` smooth rope bend radius, zero flat vertical drag) spanning across `Y` at `X = 0, Z = 0`.
  - **Wall gusset flares:** **`R = 3.80 mm`** circular/toroidal fillets blending smoothly into both `±Y` inner funnel walls (`12.6 mm` tall at the walls), creating two self-centering **`~13.7 × 11.0 mm`** oval/D-shaped passages (`-X` and `+X`) aligned with the V5 auto-untwist swivel's `±X` sheeting exits.
  - **Polishing:** Round hourglass geometry allows direct shoe-shine polishing with `80 → 1000` grit abrasive cord and diamond paste (`12 → 7 → 3 µm`).
- **Continuous barrel/toroidal funnel & rim:** Smooth continuous loft through `Z = 0` with **`R = 1.80 mm`** outer rim roll-over fillets (`1.80 mm` throat wall thickness).
- **SLM powder drainage:** Hollow `±Y` hub cheeks remain 100% open to both hollow sleeves (pin anchors cleanly into the inner funnel walls without obstructing the cheeks).

## Verification & Files
- **Companion editable file:** [`bar-center-piece_22-20_3_holes_v4_split.sc`](bar-center-piece_22-20_3_holes_v4_split.sc)
- **Kernel validation:** Passed `finalize_part` fresh-session STEP round-trip (`all_closed: true`, `207` faces, `0` missing outer bounds, `18,598.15 mm³`), `inspect.holes` (`0.000°` deviation on all 6 M2 holes), and `0` timeline errors/warnings.
