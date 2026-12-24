# OD 22 mm Triangular 3-Hole (120°) Zero-Support FDM Drill Guide (ASA / PETG)

Home-printable, zero-support triangular roll-and-drill guide designed for **Bambu Lab X1C** (and similar enclosed FDM printers) in **ASA** or **PETG**, matched directly to [`bar-center-piece_22-20_3_holes_v3.step`](../bar-center-piece_22-20_3_holes_v3.step).

## Key Features
- **Zero supports required:** Drops directly into Bambu Studio upright on the closed stopper end (`Z = 0`). 100% vertical outer walls with flush countersunk drill pads (no protruding bushings to support or snap off).
- **No adapter needed:** Direct **`ID 22.25 mm`** bore (`0.25 mm` diametral clearance for `OD 22.00 mm` carbon tube, accounting for slight ASA/PETG hole shrinkage) with a **`1.0 mm × 45°` top lead-in chamfer**.
- **Built-in axial tube stopper:** `2.40 mm` bottom end-stop wall (`Z = 0..2.40 mm`) with a **`Ø 16.0 mm` sight hole** to visually confirm the carbon tube is seated dead-flush before drilling.
- **Bench roll-and-drill geometry:** Truncated equilateral triangle with three **`25.98 mm`-wide flat resting faces** (`R_flat = 13.50 mm`, `2.38 mm` min wall) opposite three **`10.39 mm`-wide flat drill pads** (`R_drill = 18.00 mm`, **`6.88 mm` guided drill length**).
- **Single jig for both sides:** Matches the `180°` Z-rotational symmetry of v3 — the same guide drills both left and right carbon tubes identically.

## Dimensions & Hole Layout
| Parameter | Value |
|---|---|
| Overall envelope | `36.37 × 31.50 × 50.00 mm` |
| Solid CAD volume | `21.23 cm³` (~18–22 g printed with 4 walls + 20% gyroid) |
| Bore diameter | `Ø 22.25 mm` (`Z = 2.40..50.00 mm`) |
| Axial stopper | `2.40 mm` thick (`Z = 0..2.40 mm`), `Ø 16.0 mm` sight hole |
| Drill hole diameter | `Ø 2.20 mm` (for `2.0 mm` bit / M2 bolt) + `0.5 mm` outer countersink |
| Guided drill length | `6.88 mm` per hole (flush with truncated apex) |
| Hole 1 (`0°`, `+Y`) | `d = 14.0 mm` from tube end (`Z = 16.4 mm`) |
| Hole 2 (`120°`) | `d = 28.0 mm` from tube end (`Z = 30.4 mm`) |
| Hole 3 (`240°`) | `d = 42.0 mm` from tube end (`Z = 44.4 mm`) |

## Recommended Bambu Lab X1C Print Settings (ASA / PETG)
- **Orientation:** Upright as exported (`Z = 0` stopper face on build plate).
- **Supports:** **OFF** (none needed).
- **Layer height:** `0.16 mm` or `0.20 mm` (`0.4 mm` nozzle).
- **Wall loops:** `4`–`5` walls (makes the `2.38 mm` flats solid perimeters and gives thick solid plastic around the `Ø 2.2 mm` drill channels).
- **Infill:** `20–25%` Gyroid.
- **Brim:** Optional `3–5 mm` outer brim for ASA to prevent corner lift; none needed for PETG on textured PEI.
- **Fit tuning:** If your ASA shrinks slightly more than `0.5%`, adjust **X-Y hole compensation** by `+0.05` to `+0.10 mm` in Bambu Studio (Quality → Precision) so the `OD 22 mm` carbon tube slides in snugly without play.
- **Drilling tip:** Pre-chase the 3 guide holes gently by hand with a `2.0 mm` bit before inserting the carbon tube; drill at moderate RPM with light pressure so heat doesn't soften the plastic guide walls.

## Files
- STEP: `drill-guide_3_holes_v3_od22_triangle_fdm.step`
- SolidCraft source: `drill-guide_3_holes_v3_od22_triangle_fdm.sc`
