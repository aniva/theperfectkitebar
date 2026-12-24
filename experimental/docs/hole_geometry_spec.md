# Original Center Piece (`bar-center-piece_22-20_slm.step`) — Bolt Hole & Hex-Nut Pocket Anatomy

Complete geometric specification measured directly from the original upstream `variant_8` STEP (`bar-center-piece_22-20_slm.step`, Hole at `X = +37.0 mm`, `0°` bolt entry on `+Z`, `180°` hex pocket on `-Z`). All 8 holes on the original center piece share this exact setup (just rotated/translated).

## 1. Bolt-Entry Side (`+Z`, `r = +9.965 mm` down to `r = +2.035 mm`)
| Feature | Measured Value | Notes |
| :--- | :---: | :--- |
| **Clearance bore diameter** | **`Ø 2.200 mm`** (`R = 1.100 mm`) | M2 bolt clearance (`F3:face:11`) |
| **Bolt-entry countersink / chamfer** | **`Ø 3.80 mm`, `90°` (`45°` per side)** | `0.80 mm` radial depth (`F3:face:10`), seats M2 countersunk head flush |
| **Straight cylindrical bore depth** | `7.13 mm` | `7.93 mm` total from sleeve OD (`+9.965 mm`) to nut seat (`+2.035 mm`) |
| **Surrounding bolt-side boss OD** | **`Ø 4.600 mm`** (`R = 2.300 mm`) | `1.20 mm` radial wall thickness around the `Ø 2.20 mm` bore (`F3:face:84/288`) |

## 2. Internal Nut Seat (`r = +2.035 mm` on the bolt-entry side of centerline)
| Feature | Measured Value | Notes |
| :--- | :---: | :--- |
| **Nut-seat plane position** | **`+2.035 mm`** past shaft centerline (toward bolt entry) | `7.93 mm` from bolt-entry OD; allows a shorter M2 bolt (`~10–12 mm`) |
| **Nut-seat backing wall thickness** | **`1.20 mm`** | Outer roof of hex pillar sits at `r = +3.235 mm` (`F3:face:87`) |

## 3. Hex-Nut Pocket (`r = +2.035 mm` out to `r = -9.965 mm`)
| Feature | Measured Value | Notes |
| :--- | :---: | :--- |
| **Total hex-pocket depth** | **`12.00 mm`** | Runs from `+2.035 mm` (seat) past centerline out through `-9.965 mm` |
| **Hex orientation** | **2 flats parallel to bar (`X`) axis** | Points face `±X`; flats face `±Y` (perpendicular to tube axis) |
| **Width across flats (AF) at seat** | **`3.70 mm` AF** (`±1.85 mm`) | Slightly undersized vs. `4.0 mm` M2 nut so the nut self-locks as it seats |
| **Outward draft angle** | **`2.50°` per wall** (`5.0°` included) | Widens smoothly outward from `3.70 mm` AF at seat to **`4.69 mm` AF** at mouth (`Z = -9.19 mm`) for easy nut insertion + anti-spin wedge fit (`F3:face:18–20, 103–105`) |
| **Outer opening chamfer** | **`~45°` (`~0.80 mm` wide)** | 6-sided chamfer around the hex exit on the `R = 9.965 mm` sleeve (`F3:face:12–17`, `54.25°` from vertical on the curved cylinder) |

## 4. Surrounding Internal Wall Structure (Hollow Sleeve)
- **Sleeve wall:** `OD 19.930 mm` / `ID 17.530 mm` (`1.20 mm` nominal wall).
- **Hex pillar outer walls:** Matching **`2.50°`-drafted regular hex prism** with **`1.20 mm` constant wall thickness** around the hex pocket (`F3:face:79, 80, 82, 83, 85, 86` — e.g., at `Z = -2.54 mm`, inner flat `±2.05 mm`, outer flat `±3.25 mm`).
- **Integration:** The `Ø 4.60 mm` bolt boss (`1.20 mm` wall) and the `2.50°`-drafted hex pillar (`1.20 mm` wall) meet at the `1.20 mm`-thick nut-seat deck (`r = +2.035..+3.235 mm`), spanning cleanly across the hollow sleeve.
