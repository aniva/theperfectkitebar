# `bar-center-piece_22-20_3_holes_v4_split.step` (v4 Split — 155.0 mm Overall, 45.0 mm Hub, 25.0 mm Throat / MAX Flared Rim, Ø 4.0 mm Hourglass Divider)

100% native SolidCraft B-rep combining a compact **`45.0 mm` middle hub** (`155.0 mm` overall length, keeping the unchanged **`55.0 mm` sleeves** and **`14 / 14 / 14 / 13 mm`** single-jig `120°` hole spacing), a deep-flared **`25.0 × 11.0 mm`** continuous toroidal center funnel opening out to a **`~43.1 mm` MAX outer bell-mouth rim** (`40.1 mm` loft + `R = 1.80 mm` outer rim roll-over right up to the `±22.5 mm` hub shoulders), and a **solid `Ø 4.0 mm` perpendicular hourglass divider pin (`R = 3.00 mm` flared roots)** aligned with the V5 auto-untwist swivel spacing.

## Target Carbon Tube & Fit
- **Target tube:** Two split carbon fiber tube halves, **OD `22.00 mm` / ID `20.00 mm`** (`1.00 mm` wall)
- **Sleeve OD:** **`19.930 mm`** (`R = 9.965 mm`)
- **Sleeve ID:** `17.450 mm` (`R = 8.725 mm`, **`1.24 mm` wall**)
- **Tube-to-sleeve clearance:** **`0.07 mm` diametral** (`0.035 mm` per side — tight slip fit)
- **Hub shoulder:** `|X| = 22.50 mm` (**`45.0 mm` middle section**, `OD 23.70 mm` / `R = 11.85 mm`, exact **`0.85 mm` radial step** above the `OD 22.00 mm` carbon tube for flush heat-shrink grip, **crisp `90°` outer shoulder edge with no outer shoulder fillet** and crisp `90°` inner root at `R = 9.965 mm`, plus a **straight `R = 8.725 mm` (`ID 17.450 mm`) internal sleeve bore** all the way into the funnel wall)

## Overall Dimensions & Mass
- **Bounding box:** `155.00 × 23.70 × 23.70 mm` (`X: -77.5 to +77.5 mm`)
- **Middle hub length:** **`45.0 mm`** (`X: -22.5 to +22.5 mm`)
- **Sleeve length:** **`55.0 mm`** per side (`|X| = 22.5 to 77.5 mm`)
- **O-ring end grooves:** Gold-standard dovetail groove (`experimental/docs/oring_groove_spec.md`) centered at `|X| = 74.30 mm` (`R = 8.465 mm` flat floor over `R = 7.20 mm` inner bore → **`1.265 mm` groove-floor wall**, `R = 0.32 mm` lip & floor fillets)
- **Minimum structural wall thickness:** **`1.240 mm`** (`> 1.20 mm` everywhere)
- **Volume:** `17,980.20 mm³` (`17.98 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~79.7 g`**

## Bolt Hole Placement (3 Holes per Side, 6 Total)
- **Pattern:** 3 evenly spaced holes per sleeve, **`120°` apart** around the tube, **`14.0 mm` pitch** along `X`.
- **Axial spacing from hub shoulder / carbon tube cut end (`|X| - 22.5`):** **`14 / 14 / 14 / 13 mm`** (`d = 14, 28, 42 mm` from cut end, `13 mm` from Hole 3 to sleeve tip).
- **First hole orientation:** Innermost hole (`|X| = 36.5 mm`) faces **straight up (`+Z`, `0°`)** for bolt entry, with its hex-nut pocket on `-Z` (bottom).
- **Drilling jig compatibility:** **100% compatible with the existing single 3-hole `120°` drill jig** (`180°` Z-rotational symmetry).

| Sleeve | `X` (`mm`) | Distance from hub shoulder (`mm`) | Bolt-Entry Angle (`0° = +Z`) | Bolt-Entry Surface Point `(X, Y, Z)` |
| :--- | :---: | :---: | :---: | :--- |
| **Left (`-X`)** | `-36.5` | `14.0` | `0°` (`+Z` top) | `(-36.5,  0.00, +9.97)` |
| **Left (`-X`)** | `-50.5` | `28.0` | `240°` | `(-50.5, +8.63, -4.98)` |
| **Left (`-X`)** | `-64.5` | `42.0` | `120°` | `(-64.5, -8.63, -4.98)` |
| **Right (`+X`)** | `+36.5` | `14.0` | `0°` (`+Z` top) | `(+36.5,  0.00, +9.97)` |
| **Right (`+X`)** | `+50.5` | `28.0` | `120°` | `(+50.5, -8.63, -4.98)` |
| **Right (`+X`)** | `+64.5` | `42.0` | `240°` | `(+64.5, +8.63, -4.98)` |

## Hole & Hardware Geometry
- **Fastener:** M2 × 20 mm DIN 965 countersunk bolts (McMaster-Carr `91801A540`) + M2 DIN 934 hex nuts (`94150A305`, `6×` total) — per [`experimental/docs/hole_geometry_spec.md`](../docs/hole_geometry_spec.md) Section 5
- **Clearance bore:** `Ø 2.20 mm` (`13.565 mm` straight cylindrical depth; `14.365 mm` total from sleeve OD to internal nut seat at `r = -4.40 mm`, giving **`3.00 mm` thread past nut** when bolt head sits flush with OD `22.00 mm` carbon tube; slim `Ø 4.70 mm` outer bolt column for wide-open SLM support removal)
- **Countersink (bolt-entry side):** `Ø 3.80 mm`, `90°` (`0.80 mm` deep)
- **Hex-nut pocket (opposite side):** Regular hex, **`3.95 mm` AF** at the internal seat (`r = -4.40 mm`, `-0.05 mm` light-tap press fit below `4.00 mm` nominal), drafted outward at **`1.8°` per wall** (`→ 4.25 mm` AF at mouth, `+0.25 mm` drop-in clearance) with a `0.80 mm × 45°` outer opening chamfer (`5.565 mm` total saddle depth from OD)

## Split Center Sheeting-Line Aperture (Auto-Untwist)
- **Overall throat at `Z = 0`:** **`25.0 × 11.0 mm`** (`X: ±12.5`, `Y: ±5.5`) — compact `10.5 mm` side passages on each side of the `Ø 4.0 mm` divider pin at center, flaring smoothly into a **`~43.1 mm` MAX outer bell-mouth opening** (`40.1 mm` loft rim at `Z = ±12.4 mm` + `R = 1.80 mm` outer roll-over fillets reaching right up to the `±22.5 mm` hub shoulders).
- **Perpendicular Hourglass Divider Pin:**
  - **Center waist:** Solid **`Ø 4.00 mm`** circular cylinder (`R = 2.00 mm` smooth rope bend radius, zero flat vertical drag) spanning across `Y` at `X = 0, Z = 0`, matched to the V5 auto-untwist swivel's line separation.
  - **Wall gusset flares:** **`R = 3.00 mm`** circular/toroidal fillets blending smoothly into both `±Y` inner funnel walls (`10.0 mm` tall at the walls).
  - **Polishing:** Round hourglass geometry allows direct shoe-shine polishing with `80 → 1000` grit abrasive cord and diamond paste (`12 → 7 → 3 µm`).
- **Continuous barrel/toroidal funnel & rim:** Smooth continuous symmetric loft through `Z = 0` with **`R = 1.80 mm`** outer rim roll-over fillets (`1.80 mm` throat wall thickness).
- **SLM powder drainage:** Hollow `±Y` hub cheeks remain 100% open to both hollow sleeves (pin anchors cleanly into the inner funnel walls without obstructing the cheeks).

### Funnel Loft & Divider Parameter Reference

Exact SolidCraft sketch slot straight-half-lengths (`±X` of `p1..p4`) and divider feature parameters (`SplitPinCyl` / `SplitPinRootFillets`):

| Parameter | Current (`45 mm` Hub, `25 mm` Throat / MAX Rim) | Previous (`50 mm` Hub, `38 mm` Throat) |
| :--- | :---: | :---: |
| **`FI_3` / `FO_3` (`Z = 0.0 mm`)** | `X = ±7.00 mm` (`Y = ±5.50 / ±7.30`) → **`25.0 mm`** throat | `X = ±13.50 mm` (`Y = ±5.50 / ±7.30`) → `38.0 mm` throat |
| **`FI_2, FI_4` / `FO_2, FO_4` (`Z = ±7.5 mm`)** | `X = ±9.60 mm` (`Y = ±6.095 / ±8.095`) → **`31.4 mm`** mid | `X = ±14.80 mm` (`Y = ±6.095 / ±8.095`) → `41.8 mm` mid |
| **`FI_1, FI_5` / `FO_1, FO_5` (`Z = ±12.4 mm`)** | `FI: X = ±13.75 mm` (`41.8 mm` loft, **`~1.6 mm` shoulder land**) / `FO: X = ±12.90 mm` | `X = ±15.10 mm` (`Y = ±7.145 / ±9.545`) → `44.5 mm` loft |
| **`SplitPinCyl` radius (`Ø`)** | `2.00 mm` (`Ø 4.00 mm`) | `2.00 mm` (`Ø 4.00 mm`) |
| **`SplitPinRootFillets` radius** | `3.00 mm` (`10.0 mm` at walls) | `3.00 mm` (`10.0 mm` at walls) |
| **Volume / Ti Mass** | `17,980.20 mm³` / **`~79.7 g`** | `17,900.68 mm³` / `~79.3 g` |

## Verification & Files
- **Companion editable file:** [`bar-center-piece_22-20_3_holes_v4_split.sc`](bar-center-piece_22-20_3_holes_v4_split.sc)
- **Kernel validation:** Passed fresh-session `.sc` reload & STEP export (`closed: true`, `211` faces, `17,980.20 mm³`, exact bbox `155.0 × 23.7 × 23.7 mm`), `inspect.holes` (`0.000°` deviation on all 6 M2 holes at `±36.5 / ±50.5 / ±64.5 mm`, `13.565 mm` straight bore / `14.365 mm` total from OD), `inspect.thickness` (`0` violations `< 1.20 mm`, min `1.240 mm`), symmetric `±74.30 mm` flat-bottom dovetail O-ring grooves, and `0` timeline errors.
