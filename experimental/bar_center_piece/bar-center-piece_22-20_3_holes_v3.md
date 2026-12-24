# `bar-center-piece_22-20_3_holes_v3.step` (v3 — 150.0 mm Overall, 14 / 14 / 14 / 13 mm Holes, >1.20 mm Walls)

100% native SolidCraft B-rep combining a clean **`150.0 mm` overall length** (`40.0 mm` hub + `55.0 mm` sleeves), **`14 / 14 / 14 / 13 mm`** single-jig `120°` hole spacing (`d = 14, 28, 42 mm` from the carbon tube cut end), smooth continuous toroidal center funnel with **`R = 1.80 mm`** outer rim fillets, and **`> 1.20 mm` wall thickness everywhere** (`0` kernel/tolerance warnings).

## Target Carbon Tube & Fit
- **Target tube:** Two split carbon fiber tube halves, **OD `22.00 mm` / ID `20.00 mm`** (`1.00 mm` wall)
- **Sleeve OD:** **`19.930 mm`** (`R = 9.965 mm`, unchanged from original)
- **Sleeve ID:** `17.450 mm` (`R = 8.725 mm`, **`1.24 mm` wall**)
- **Tube-to-sleeve clearance:** **`0.07 mm` diametral** (`0.035 mm` per side — tight slip fit)
- **Hub shoulder:** `|X| = 20.00 mm` (**`40.0 mm` middle section**, `OD 23.70 mm`, **`R = 0.40 mm`** outer shoulder fillets at `R = 11.85 mm` with a crisp `90°` inner root at `R = 9.965 mm` for flush carbon tube seating, plus a smooth internal stress-relief ramp `|X| = 13.5 → 20.0 mm`, `R = 9.50 → 8.725 mm`)

## Overall Dimensions & Mass
- **Bounding box:** `150.00 × 23.70 × 23.70 mm` (`X: -75.0 to +75.0 mm` — `6.0 mm` shorter overall than the `156.0 mm` original)
- **Middle hub length:** **`40.0 mm`** (`X: -20.0 to +20.0 mm`)
- **Sleeve length:** **`55.0 mm`** per side (`|X| = 20.0 to 75.0 mm`)
- **O-ring end groove:** Centered at `|X| = 72.0 mm` (`R = 8.465 mm` groove floor over `R = 7.20 mm` inner bore → **`1.265 mm` groove-floor wall**, `4.88 mm` clear from Hole 3's outer hex chamfer)
- **Minimum wall thickness:** **`1.240 mm`** (`> 1.20 mm` everywhere)
- **Volume:** `17,021.64 mm³` (`17.02 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~75.4 g`**

## Bolt Hole Placement (3 Holes per Side, 6 Total)
- **Pattern:** 3 evenly spaced holes per sleeve, **`120°` apart** around the tube, **`14.0 mm` pitch** along `X`.
- **Axial spacing from hub shoulder / carbon tube cut end (`|X| - 20`):** **`14 / 14 / 14 / 13 mm`** (`d = 14, 28, 42 mm` from cut end, `13 mm` from Hole 3 to sleeve tip).
- **First hole orientation:** Innermost hole (`|X| = 34.0 mm`) faces **straight up (`+Z`, `0°`)** for bolt entry, with its hex-nut pocket on `-Z` (bottom).
- **Drilling jig compatibility:** **Single jig works for both sides** — uses **`180°` Z-rotational symmetry** so rotating either carbon tube `180°` around `Z` aligns all 3 holes identically (`d = 14, 28, 42 mm` from cut end).

| Sleeve | `X` (`mm`) | Distance from hub shoulder (`mm`) | Bolt-Entry Angle (`0° = +Z`) | Bolt-Entry Surface Point `(X, Y, Z)` |
| :--- | :---: | :---: | :---: | :--- |
| **Left (`-X`)** | `-34.0` | `14.0` | `0°` (`+Z` top) | `(-34.0,  0.00, +9.97)` |
| **Left (`-X`)** | `-48.0` | `28.0` | `240°` | `(-48.0, +8.63, -4.98)` |
| **Left (`-X`)** | `-62.0` | `42.0` | `120°` | `(-62.0, -8.63, -4.98)` |
| **Right (`+X`)** | `+34.0` | `14.0` | `0°` (`+Z` top) | `(+34.0,  0.00, +9.97)` |
| **Right (`+X`)** | `+48.0` | `28.0` | `120°` | `(+48.0, -8.63, -4.98)` |
| **Right (`+X`)** | `+62.0` | `42.0` | `240°` | `(+62.0, +8.63, -4.98)` |

## Hole & Hardware Geometry
- **Fastener:** M2 countersunk bolts + M2 hex nuts (6× total)
- **Clearance bore:** `Ø 2.20 mm` (`7.13 mm` cylindrical depth; `7.93 mm` total from sleeve OD to nut seat)
- **Countersink (bolt-entry side):** `Ø 3.80 mm`, `90°` (`0.80 mm` deep)
- **Hex-nut pocket (opposite side):** Regular hex, `3.70 mm` across flats at the internal seat (`2.035 mm` past centerline), drafted outward at `2.5°` with a `45°` outer opening chamfer
- **Internal structure:** Individual hex titanium pillars (`1.25 mm` wall thickness, `1.25 mm` nut seat, `Ø 4.70 mm` bolt boss) spanning across the hollow sleeve

## Improved Center Sheeting-Line Hole
- **Throat at `Z = 0`:** `22.4 × 10.4 mm` (`X: ±11.2`, `Y: ±5.2`)
- **Continuous barrel/toroidal funnel:** Smooth continuous circular-arc loft through `Z = 0` (`R_x = 18.0 mm`, `R_y = 47.6 mm`) — no centerline `Z = 0` kink.
- **Outer rim roll-over:** Generous **`R = 1.80 mm` constant rolling-ball fillet** (`type: "constant"`) around both top and bottom outer slot lips (verified **`>= 2.0 mm`** wall thickness to the interior hub bore/cheek fillets and **`1.80 mm`** at the funnel throat).
- **SLM powder drainage & interior fillets:** Hollow `±Y` hub cheeks remain open to both hollow sleeves, with **`R = 0.50 mm` interior stress-relief fillets** on all 4 crescent corners where the funnel walls meet the `R = 9.50 mm` internal hub bore.

## Verification & Files
- **Companion editable file:** `bar-center-piece_22-20_3_holes_v3.sc`
- **Kernel validation:** Passed strict `each_feature` SMLib validation (`0` warnings, `0` errors, `0` sliver faces `< 1.5 mm²`) and `finalize_part` fresh-session STEP round-trip (`1` closed solid, `197` faces).
