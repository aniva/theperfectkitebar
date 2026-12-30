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

## 5. Unified `M2 × 20 mm` Design Requirements (Short Nut Saddle & Extended Bolt Column — SLM Ti & SLS PA12)

For all **`3-hole 120°` hollow-sleeve parts** — both **SLM Titanium (`Ti-6Al-4V`)** center pieces (`v3` and `v4_split`) and the **SLS PA12** Native `v3` bar end (`bar-end_22-20_3_holes_v3_native.sc`, where `sleeve_r = 9.950 mm` gives `14.350 mm` total grip / `13.550 mm` straight bore to the same `r = -4.40 mm` seat) — replace the legacy `12.0 mm`-deep hex pillar with the **extended bolt column + minimal nut saddle** architecture so a single **`12× M2 × 20 mm`** fastener kit assembles the entire bar:

### Target Fasteners (McMaster-Carr)
- **Bolt (`91801A540`):** DIN 965 **M2 × 20.0 mm** 316 SS Phillips Flat Head (`90°` CSK, `dk_max = 3.80 mm`, `k_max = 1.20 mm`, fully threaded). Seated flush at `OD 22.00 mm` carbon tube (`r = +11.00 mm`), tip reaches **`r = -9.00 mm`** (`0.965 mm` inside sleeve OD).
- **Nut (`94150A305`):** DIN 934 **M2** 316 SS Hex Nut (**`s = 3.82–4.00 mm` AF**, **`m = 1.35–1.60 mm`** thick).

### Mandatory SLM Ti Rules (Locked for `M2 × 20 mm`)
1. **Maximize bolt-column height (`14.365 mm` total):** Extend the slim **`Ø 4.70 mm`** (`Ø 2.20 mm` bore, `1.25 mm` wall) bolt column across the sleeve bore to the nut seat at **`r = -4.40 mm`** (`13.565 mm` straight bore + `0.80 mm` CSK from sleeve OD `+9.965 mm`).
2. **Minimize nut-saddle height (`5.565 mm` total pocket depth):** Place the internal hex nut seat at **`r = -4.40 mm`** (`r = -4.40` to `-9.965 mm`). With an `M2 × 20.0 mm` bolt seated flush with the `OD 22.00 mm` carbon tube (`+11.00 mm`, tip at `-9.00 mm`) and a `1.60 mm` thick M2 nut (`-4.40` to `-6.00 mm`), this leaves **exactly `3.00 mm` of exposed thread past the nut** (`~7.5` full threads) while keeping the bolt tip `0.965 mm` inside the Ti sleeve OD (`1.965 mm` inside carbon OD).
3. **Snug light-tap press fit in SLM Ti (`3.95 → 4.25 mm` AF, `1.8°` draft):** The hex pocket must retain the M2 nut snugly with light hammer/punch taps so it cannot fall out while pushing the center piece into the `ID 20 mm` carbon tube, while still seating dead-flat on the pocket floor.
   - **Locked SLM Ti Target:** **`3.95 mm` AF at the `r = -4.40 mm` seat** (`-0.05 mm` below nominal `4.00 mm` M2 nut AF) tapering at **`1.8°` outward per wall** (`3.6°` included) over the `4.80 mm` drafted wall (`-4.40` → `-9.20 mm`) to **`4.25 mm` AF at the mouth** (`+0.25 mm` above nominal for guaranteed 100% drop-in start even with worst-case SLM Ti roughness/shrinkage), finished with a **`0.80 mm × 45°` outer lead-in chamfer**.
4. **Maximize internal open bore space (JLC3DP SLM support removal):** A slim `Ø 4.70 mm` bolt column occupies far less cross-section than a `~7.5 mm` hex pillar. Maximizing empty bore volume around the 3 pillars is required so JLC3DP can cleanly remove internal SLM Ti supports without manufacturing holds/rejections.
5. **Internal boss root fillets (Titanium vs. PA12 Plastic):**
   - **SLM Titanium (`v3` / `v4_split`):** Internal bolt-boss roots may remain unfilleted (`~900 MPa` Ti-6Al-4V provides large static margin and keeps the center-piece sleeves simple).
   - **SLS / MJF PA12 (`bar-end_22-20_3_holes_v3_native.sc`):** Scale the exact same streamlined boss architecture by `+0.30 mm` per wall to clear the **`≥ 1.50 mm` PA12 minimum wall floor**, and **require structural root fillets** on the slender bolt-entry columns (sintered PA12 is notch-sensitive under cyclic bending/shear):
     - **Bolt column:** **`Ø 5.30 mm`** (`boss_cyl_dia = 5.3`, **`1.55 mm`** radial wall around `Ø 2.20 mm` bore).
     - **Drafted hex nut boss:** **`7.00 mm` AF** at `r = -2.85 mm` (`boss_hex_af = 7.0`, **`1.55 mm`** solid backing roof above `r = -4.40 mm` seat, **`1.57 mm`** uniform wall along the `1.8°`-drafted hex flats; preserves the exact `0.85 mm` cylinder-to-hex shelf step).
     - **Mandatory PA12 root fillets (all 3 holes):** **`R = 1.0 mm`** at the slim cylinder → inner bore wall anchor (`BossCylBoreRootFillet`) and **`R = 0.80 mm`** at the slim cylinder → `r = -2.85 mm` hex step (`BossCylHexStepFillet`). Do **not** fillet the outer convex hex corners (thins nut-pocket wall) or the hex-to-bore base (stubby hex sits directly against the `3.00 mm` outer sleeve wall).
