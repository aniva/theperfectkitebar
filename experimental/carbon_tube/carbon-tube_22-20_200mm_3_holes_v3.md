# Carbon Tube (`OD 22 / ID 20 mm`, `200 mm`) — 3-Hole 120° Single-Jig Spec

Pre-drilled `200.0 mm` carbon fiber tube half (`OD 22.00 mm / ID 20.00 mm`, `1.00 mm` wall) matching `bar-center-piece_22-20_3_holes_v3.step`, `bar-end_22-20_3_holes_v3.step`, and both triangular `120°` drill guides.

> **Symmetric Left/Right Reuse:** Because of the `180°` Z-rotational single-jig symmetry, **one identical `200 mm` tube part works for BOTH the right and left sides** (just rotate `180°` around `Z` for the left side).

## Dimensions & Mass
- **Length:** `200.00 mm` (`20.0 cm`) per side → **`44.0 cm`** bar-end shoulder-to-shoulder (`40 mm` hub + `2 × 200 mm`), **`53.1 cm`** total tip-to-tip
- **Outer diameter (OD):** `22.00 mm` (`R = 11.00 mm`)
- **Inner diameter (ID):** `20.00 mm` (`R = 10.00 mm`)
- **Wall thickness:** `1.00 mm`
- **Volume:** `13,171.85 mm³` (`13.17 cm³`, ~`20.4 g` at `1.55 g/cm³` carbon fiber)
- **Internal sleeve overlap:** `55 mm` center-piece sleeve + `45 mm` clear gap + `100 mm` bar-end shaft

## Drilled Holes (6× `Ø 2.20 mm` Single-Wall Holes)
Drilled through **one wall only** (matching the single-jig pattern `d = 14 / 28 / 42 mm` from each cut end):

| End | `X` (`mm`) | Distance from cut end (`mm`) | Radial Axis (`0° = +Z` UP) |
| :--- | :---: | :---: | :--- |
| **Inner (`X = 0`, center piece)** | `14.0` | `14.0` | `0°` (`+Z`) |
| **Inner (`X = 0`, center piece)** | `28.0` | `28.0` | `120°` (`-0.866 Y, -0.5 Z`) |
| **Inner (`X = 0`, center piece)** | `42.0` | `42.0` | `240°` (`+0.866 Y, -0.5 Z`) |
| **Outer (`X = 200`, bar end)** | `186.0` | `14.0` | `0°` (`+Z`) |
| **Outer (`X = 200`, bar end)** | `172.0` | `28.0` | `240°` (`+0.866 Y, -0.5 Z`) |
| **Outer (`X = 200`, bar end)** | `158.0` | `42.0` | `120°` (`-0.866 Y, -0.5 Z`) |

## Files
- STEP: `carbon-tube_22-20_200mm_3_holes_v3.step`
- SolidCraft source: `carbon-tube_22-20_200mm_3_holes_v3.sc`
