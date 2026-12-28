# `bar-center-piece_22-20_3_holes_v3.step` (v3 — 150.0 mm Overall, 40.0 mm Hub, 20.0 mm Throat / MAX Flared Rim, >1.20 mm Walls)

100% native SolidCraft B-rep combining a clean **`150.0 mm` overall length** (`40.0 mm` hub + `55.0 mm` sleeves), **`14 / 14 / 14 / 13 mm`** single-jig `120°` hole spacing (`d = 14, 28, 42 mm` from the carbon tube cut end), a deep-flared **`20.0 × 10.4 mm`** continuous toroidal center funnel opening out to a **`~38.1 mm` MAX outer bell-mouth rim** (`36.8 mm` inner loft + `R = 1.80 mm` outer rim roll-over right up to the `±20.0 mm` hub shoulders), a **straight `R = 8.725 mm` (`ID 17.450 mm`) internal sleeve bore** all the way into the funnel wall, and **`> 1.20 mm` wall thickness everywhere** (`0` kernel/tolerance warnings).

## Target Carbon Tube & Fit
- **Target tube:** Two split carbon fiber tube halves, **OD `22.00 mm` / ID `20.00 mm`** (`1.00 mm` wall)
- **Sleeve OD:** **`19.930 mm`** (`R = 9.965 mm`, unchanged from original)
- **Sleeve ID:** `17.450 mm` (`R = 8.725 mm`, **`1.24 mm` wall**)
- **Tube-to-sleeve clearance:** **`0.07 mm` diametral** (`0.035 mm` per side — tight slip fit)
- **Hub shoulder:** `|X| = 20.00 mm` (**`40.0 mm` middle section**, `OD 23.70 mm` / `R = 11.85 mm`, exact **`0.85 mm` radial step** above the `OD 22.00 mm` carbon tube for flush heat-shrink grip, **crisp `90°` outer shoulder edge with no outer shoulder fillet** and crisp `90°` inner root at `R = 9.965 mm`, plus a **straight `R = 8.725 mm` (`ID 17.450 mm`) internal sleeve bore** all the way into the funnel wall)

## Overall Dimensions & Mass
- **Bounding box:** `150.00 × 23.70 × 23.70 mm` (`X: -75.0 to +75.0 mm` — `6.0 mm` shorter overall than the `156.0 mm` original)
- **Middle hub length:** **`40.0 mm`** (`X: -20.0 to +20.0 mm`)
- **Sleeve length:** **`55.0 mm`** per side (`|X| = 20.0 to 75.0 mm`)
- **O-ring end groove:** Centered at `|X| = 72.0 mm` (`R = 8.465 mm` groove floor over `R = 7.20 mm` inner bore → **`1.265 mm` groove-floor wall**, `4.88 mm` clear from Hole 3's outer hex chamfer)
- **Minimum wall thickness:** **`1.240 mm`** (`> 1.20 mm` everywhere)
- **Volume:** `17,158.97 mm³` (`17.16 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~76.0 g`**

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
- **Fastener:** M2 × 20 mm DIN 965 countersunk bolts (McMaster-Carr `91801A540`) + M2 DIN 934 hex nuts (`94150A305`, `6×` total) — per [`experimental/docs/hole_geometry_spec.md`](../docs/hole_geometry_spec.md) Section 5
- **Clearance bore:** `Ø 2.20 mm` (`13.565 mm` straight cylindrical depth; `14.365 mm` total from sleeve OD to internal nut seat at `r = -4.40 mm`, giving **`3.00 mm` thread past nut** when bolt head sits flush with OD `22.00 mm` carbon tube; slim `Ø 4.70 mm` outer bolt column for wide-open SLM support removal)
- **Countersink (bolt-entry side):** `Ø 3.80 mm`, `90°` (`0.80 mm` deep)
- **Hex-nut pocket (opposite side):** Regular hex, **`3.95 mm` AF** at the internal seat (`r = -4.40 mm`, `-0.05 mm` light-tap press fit below `4.00 mm` nominal), drafted outward at **`1.8°` per wall** (`→ 4.25 mm` AF at mouth, `+0.25 mm` drop-in clearance) with a `0.80 mm × 45°` outer opening chamfer (`5.565 mm` total saddle depth from OD)
- **Internal structure:** Shortened hex titanium pillars (`6.40 mm` AF at `r = -3.15 mm`, `1.264 mm` wall thickness, `1.25 mm` nut-seat backing roof) paired with slim `Ø 4.70 mm` bolt bosses spanning across the hollow sleeve

## Improved Center Sheeting-Line Hole (Compact Throat + MAX Trumpet Bell-Mouth)
- **Throat at `Z = 0`:** **`20.0 × 10.4 mm`** (`X: ±10.0`, `Y: ±5.2`) — keeps the dual sheeting/safety line bundle (`~8 mm`) centered tightly in neutral riding while opening along a progressive **`23.1° → 46.7°` trumpet horn curve** (`26.4 mm` at `Z = ±7.5 mm`, **`36.8 mm` inner loft / `~38.1 mm` MAX outer bell-mouth rim** at `Z = ±12.4 mm`, leaving a **`~1.6 mm` shoulder land** before the `±20.0 mm` hub shoulders) for kink-free `45°` hard-steering clearance.
- **Outer rim roll-over:** Generous **`R = 1.80 mm` constant rolling-ball fillet** (`type: "constant"`) around both top and bottom outer slot lips.
- **SLM powder drainage & interior fillets:** Hollow `±Y` hub cheeks remain open to both hollow sleeves, with **`R = 0.50 mm` interior stress-relief fillets** on all 4 crescent corners where the funnel walls meet the straight `R = 8.725 mm` internal bore.

### Funnel Loft Parameter Reference

Exact SolidCraft sketch slot straight-half-lengths (`±X` of `p1..p4`):

| Parameter | Current (`40 mm` Hub, `20 mm` Throat / MAX Rim) | Previous (`40 mm` Hub, `28 mm` Throat) |
| :--- | :---: | :---: |
| **`FI_3` / `FO_3` (`Z = 0.0 mm`)** | `X = ±4.80 mm` (`Y = ±5.20 / ±7.00`) → **`20.0 mm`** throat | `X = ±8.80 mm` (`Y = ±5.20 / ±7.00`) → `28.0 mm` throat |
| **`FI_2, FI_4` / `FO_2, FO_4` (`Z = ±7.5 mm`)** | `X = ±7.40 mm` (`Y = ±5.795 / ±7.795`) → **`26.4 mm`** mid | `X = ±10.10 mm` (`Y = ±5.795 / ±7.795`) → `31.8 mm` mid |
| **`FI_1, FI_5` / `FO_1, FO_5` (`Z = ±12.4 mm`)** | `FI: X = ±11.55 mm` (`36.8 mm` loft, **`~1.6 mm` shoulder land**) / `FO: X = ±10.70 mm` | `X = ±10.40 mm` (`Y = ±6.845 / ±9.245`) → `34.5 mm` loft |
| **Volume / Ti Mass** | `17,158.97 mm³` / **`~76.0 g`** | `16,505.93 mm³` / `~73.1 g` |

## Verification & Files
- **Companion editable file:** [`bar-center-piece_22-20_3_holes_v3.sc`](bar-center-piece_22-20_3_holes_v3.sc)
- **Kernel validation:** Passed fresh-session `.sc` reload & STEP export (`closed: true`, `202` faces, `17,158.97 mm³`, exact bbox `150.0 × 23.7 × 23.7 mm`), `inspect.holes` (`0.000°` deviation on all 6 M2 holes, `13.565 mm` straight bore / `14.365 mm` total from OD), `inspect.thickness` (`0` violations `< 1.20 mm`, min `1.240 mm`), straight `R = 8.725 mm` internal bore, and `0` timeline errors.
