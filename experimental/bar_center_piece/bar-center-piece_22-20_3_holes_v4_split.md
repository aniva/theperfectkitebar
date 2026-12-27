# `bar-center-piece_22-20_3_holes_v4_split.step` (v4 Split — 160.0 mm Overall, 50.0 mm Hub, 38.0 mm Wide Mouth, Ø 4.0 mm Hourglass Divider)

100% native SolidCraft B-rep extending the `v3` titanium center piece to a **`50.0 mm` middle hub** (`160.0 mm` overall length, keeping the unchanged **`55.0 mm` sleeves** and **`14 / 14 / 14 / 13 mm`** single-jig `120°` hole spacing), a widened **`38.0 × 11.0 mm`** continuous toroidal center funnel (`44.5 mm` rim opening) with **`R = 1.80 mm`** outer rim roll-overs, and a **solid `Ø 4.0 mm` perpendicular hourglass divider pin (`R = 3.00 mm` flared roots)** aligned with the V5 auto-untwist swivel spacing, splitting the aperture into two smooth line channels (`~17.0 × 11.0 mm` at center, `~14.0 mm` near the walls) sized for clean `45°` hard-steering clearance on a `5 mm` sheeting line.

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
- **Volume:** `17,900.68 mm³` (`17.90 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~79.3 g`**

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
- **Fastener:** M2 × 20 mm DIN 965 countersunk bolts (McMaster-Carr `91801A540`) + M2 DIN 934 hex nuts (`94150A305`, `6×` total) — per [`experimental/docs/hole_geometry_spec.md`](../docs/hole_geometry_spec.md) Section 5
- **Clearance bore:** `Ø 2.20 mm` (`13.565 mm` straight cylindrical depth; `14.365 mm` total from sleeve OD to internal nut seat at `r = -4.40 mm`, giving **`3.00 mm` thread past nut** when bolt head sits flush with OD `22.00 mm` carbon tube; slim `Ø 4.70 mm` outer bolt column for wide-open SLM support removal)
- **Countersink (bolt-entry side):** `Ø 3.80 mm`, `90°` (`0.80 mm` deep)
- **Hex-nut pocket (opposite side):** Regular hex, **`3.95 mm` AF** at the internal seat (`r = -4.40 mm`, `-0.05 mm` light-tap press fit below `4.00 mm` nominal), drafted outward at **`1.8°` per wall** (`→ 4.25 mm` AF at mouth, `+0.25 mm` drop-in clearance) with a `0.80 mm × 45°` outer opening chamfer (`5.565 mm` total saddle depth from OD)

## Split Center Sheeting-Line Aperture (Auto-Untwist)
- **Overall throat at `Z = 0`:** `38.0 × 11.0 mm` (`X: ±19.0`, `Y: ±5.5`) — `+15.6 mm` longer and `+0.6 mm` wider than `v3`, opening to **`44.5 mm`** at the `Z = ±12.4 mm` loft rim (`≥ 1.80 mm` funnel wall throughout, staying cleanly inside the `±25.0 mm` hub shoulder).
- **Perpendicular Hourglass Divider Pin:**
  - **Center waist:** Solid **`Ø 4.00 mm`** circular cylinder (`R = 2.00 mm` smooth rope bend radius, zero flat vertical drag) spanning across `Y` at `X = 0, Z = 0`, matched to the V5 auto-untwist swivel's line separation.
  - **Wall gusset flares:** **`R = 3.00 mm`** circular/toroidal fillets blending smoothly into both `±Y` inner funnel walls (`10.0 mm` tall at the walls), creating two generous **`~17.0 × 11.0 mm`** center (`~14.0 mm` at walls) oval/D-shaped passages (`-X` and `+X`) aligned with the V5 auto-untwist swivel's `±X` sheeting exits and providing clean clearance for a `5 mm` line at `45°` steering angles.
  - **Polishing:** Round hourglass geometry allows direct shoe-shine polishing with `80 → 1000` grit abrasive cord and diamond paste (`12 → 7 → 3 µm`).
- **Continuous barrel/toroidal funnel & rim:** Smooth continuous symmetric loft through `Z = 0` with **`R = 1.80 mm`** outer rim roll-over fillets (`1.80 mm` throat wall thickness).
- **SLM powder drainage:** Hollow `±Y` hub cheeks remain 100% open to both hollow sleeves (pin anchors cleanly into the inner funnel walls without obstructing the cheeks).

### Funnel Loft & Divider Parameter Reference

Exact SolidCraft sketch slot straight-half-lengths (`±X` of `p1..p4`) and divider feature parameters (`SplitPinCyl` / `SplitPinRootFillets`):

| Parameter | Current (Wide Mouth) | Initial `v4_split` Profile |
| :--- | :---: | :---: |
| **`FI_3` / `FO_3` (`Z = 0.0 mm`)** | `X = ±13.50 mm` (`Y = ±5.50 / ±7.30`) → `38.0 mm` throat | `X = ±10.70 mm` (`Y = ±5.50 / ±7.30`) → `32.4 mm` throat |
| **`FI_2, FI_4` / `FO_2, FO_4` (`Z = ±7.5 mm`)** | `X = ±14.80 mm` (`Y = ±6.095 / ±8.095`) → `41.8 mm` mid | `X = ±11.742 mm` (`Y = ±6.095 / ±8.095`) → `35.7 mm` mid |
| **`FI_1, FI_5` / `FO_1, FO_5` (`Z = ±12.4 mm`)** | `X = ±15.10 mm` (`Y = ±7.145 / ±9.545`) → `44.5 mm` rim | `X = ±14.007 mm` (`Y = ±7.145 / ±9.545`) → `42.3 mm` rim |
| **`SplitPinCyl` radius (`Ø`)** | `2.00 mm` (`Ø 4.00 mm`) | `2.50 mm` (`Ø 5.00 mm`) |
| **`SplitPinRootFillets` radius** | `3.00 mm` (`10.0 mm` at walls) | `3.80 mm` (`12.6 mm` at walls) |
| **Volume / Ti Mass** | `17,900.68 mm³` / `~79.3 g` | `18,598.15 mm³` / `~82.4 g` |

## Verification & Files
- **Companion editable file:** [`bar-center-piece_22-20_3_holes_v4_split.sc`](bar-center-piece_22-20_3_holes_v4_split.sc)
- **Kernel validation:** Passed fresh-session `.sc` reload & STEP export (`closed: true`, `212` faces, `17,900.68 mm³`, exact bbox `160.0 × 23.7 × 23.7 mm`), `inspect.holes` (`0.000°` deviation on all 6 M2 holes, `13.565 mm` straight bore / `14.365 mm` total from OD), `inspect.thickness` (`0` violations `< 1.20 mm`, min `1.240 mm`), symmetric `±76.80 mm` flat-bottom dovetail O-ring grooves, and `0` timeline errors.
