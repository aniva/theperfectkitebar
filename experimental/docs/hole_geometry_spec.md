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

---

## 5. Updated SLM Titanium Design Requirements (`M2 × 20 mm` Bolts — Short Nut Saddle & Extended Bolt Column)

For all new **SLM Titanium (`Ti-6Al-4V`)** hollow-sleeve parts (`v3` / `v4_split` and future variants), replace the legacy `12.0 mm`-deep hex pillar with the **extended bolt column + minimal nut saddle** architecture:

### Target Fasteners (McMaster-Carr)
- **Bolt (`91801A540`):** DIN 965 **M2 × 20.0 mm** 316 SS Phillips Flat Head (`90°` CSK, `dk_max = 3.80 mm`, `k_max = 1.20 mm`, fully threaded). Seated flush at `OD 22.00 mm` carbon tube (`r = +11.00 mm`), tip reaches **`r = -9.00 mm`** (`0.965 mm` inside sleeve OD).
- **Nut (`94150A305`):** DIN 934 **M2** 316 SS Hex Nut (**`s = 3.82–4.00 mm` AF**, **`m = 1.35–1.60 mm`** thick).

### Mandatory SLM Ti Rules
1. **Maximize bolt-column height:** Extend the slim **`Ø 4.70 mm`** (`Ø 2.20 mm` bore, `1.25 mm` wall) bolt column across the sleeve bore (e.g., to `r = -4.00 mm` → `13.965 mm` bore from sleeve OD, or further to `r = -5.50 mm` for `M2 × 20 mm` bolts).
2. **Minimize nut-saddle height:** Keep the wide hex nut saddle as short as practical (`~4.5–6.0 mm` total pocket depth from sleeve OD, e.g. seat at `r = -4.00` to `-5.50 mm`), leaving room for the `1.60 mm` nut + bolt tip protrusion while staying strictly inside `r = -9.965 mm` sleeve OD.
3. **Snug light-tap press fit in SLM Ti (`3.95 mm` AF at seat, `1.0°` draft):** The hex pocket must retain the M2 nut snugly with light hammer/punch taps so it cannot fall out while pushing the center piece into the `ID 20 mm` carbon tube, while still seating dead-flat on the pocket floor.
   - **Locked SLM Ti Target:** **`3.95 mm` AF at the seat** (`-0.05 mm` below nominal `4.00 mm` M2 nut AF) tapering to **`4.25 mm` AF at the mouth** (`+0.25 mm` above nominal, `ΔAF = 0.30 mm` / `0.15 mm` per wall) for guaranteed 100% drop-in start even with worst-case SLM Ti roughness/shrinkage, finished with a **`0.80 mm × 45°` outer lead-in chamfer**:
     - Over a **`5.2 mm`** drafted wall (`Z = -4.0` seat → `-9.2` chamfer start): **`1.65°` per wall** (`1.7°` CAD round → `4.26 mm` mouth, `3.3°` included).
     - Over a **`4.5 mm`** drafted wall (`Z = -4.7` seat → `-9.2` chamfer start): **`1.9°` per wall** (`3.8°` included).
     - Accounting for JLC3DP SLM Ti internal roughness (`~0.05 mm/wall`), this gives effortless entry at the mouth and ideal light-tap retention down to a dead-flat floor seat without galling 316 SS nut corners or camming out Phillips #1 heads.
4. **Maximize internal open bore space (JLC3DP SLM support removal):** A slim `Ø 4.70 mm` bolt column occupies far less cross-section than a `~7.5 mm` hex pillar. Maximizing empty bore volume around the 3 pillars is required so JLC3DP can cleanly remove internal SLM Ti supports without manufacturing holds/rejections.
