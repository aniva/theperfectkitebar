# Bar End 22/20 (Variant 7) — 3-Hole 120° Through-Bolt + Hex-Nut Upgrade

Modified copy of `aniva/theperfectkitebar` `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_7/bar-end_22-20_sls.step`. Starting from the unmodified original STEP, only the old 4-hole section (`X = -5.5..-50.0 mm`) was **cut out and rebuilt natively** in SolidCraft with the **exact same through-bolt + opposite M2 hex-nut pocket structure** as `bar-center-piece_22-20_3_holes_v3.step`, while keeping the original horn, knob, rear hollow lightening shaft (`X = -50..-100 mm`), rear U-turn, and O-ring groove 100% intact.

## What Changed vs. Original Variant 7
| Feature | Original (`bar-end_22-20_sls.step`) | Rebuilt (`bar-end_22-20_3_holes_v3.step`) |
|---|---|---|
| Hole count | 4 through-bolts (`10 / 16 / 40 / 46 mm`) | **3 through-bolts** (`14.0 / 28.0 / 42.0 mm`) |
| Angular spacing & clocking | `±Z` (2×) and `±Y` (2×) (`90°` pairs) | **`0° (+Z, TOP) / 120° / 240°`** — **Hole 1 aligned at the top, identical to center piece v3** |
| Through-bolt structure | `Ø 2.20 mm` through + opposite M2 hex-nut pocket | **100% matches center piece v3 / v4_split (`M2 × 20 mm` spec):** `Ø 2.20 mm` clearance bore (`13.55 mm` straight) + **`Ø 3.80 mm × 90°` (`0.80 mm` deep) bolt-entry countersink** + internal nut seat at **`r = -4.40 mm`** (`14.35 mm` bolt grip from sleeve OD, exact `3.00 mm` thread past nut) + **`3.95 mm` AF hex pocket** (2 flats parallel to `X`) **drafted outward at `1.8°` per wall** (`→ 4.25 mm` AF at mouth) + **`45°` (`0.80 mm` wide) 6-sided outer hex chamfer** |
| Leader-line channels (`2.5 mm` line) | `±Y` → `90°` spiral → `±Z` | Flared **`154°` (`R = 4.20 mm`, `13°` tangent, `3.65 mm` knob tip wall) knob U-turn** handing off seamlessly into a smooth bowed barrel path and **`-90°` quarter-turn cosine curve** (`X = -11.0..-44.0 mm`), cut with a native **`Ø 4.20 mm` swept pipe at `r = 8.10 mm`** (`≥ 2.65 mm` min solid wall to every through-bolt & hex-nut pocket) and connecting through an open rear **`180°` (`Ø 4.50 mm`) U-turn arch** |
| Old 4-hole shaft (`X = -5.5..-50.0 mm`) | 4 through-holes, 4 hex pockets, hollow central bore | **Completely cut out & rebuilt natively** (`OD 19.90 mm`, zero leftover edges) with a **`Ø 13.90 mm` (`R = 6.95 mm`) hollow central bore** + **`Ø 8.0 mm` front drain bridge** into the `X = -5..-10 mm` dome (zero trapped SLS powder!), **`Ø 7.10 mm` (`1.45 mm` wall) channel casings**, and **3 internal bolt pillars** (`Ø 4.80 mm` bolt side / `Ø 7.80 mm` hex side, `≥ 1.30 mm` wall around all 3 holes). Total bar-end volume: **`34,937 mm³`** (`~35 g` PA12, lighter than original's `36,521 mm³`). |

## Jig Alignment & Drilling Guide (Same Orientation on All 4 Tube Ends!)
Compatible directly with **both** OD 22 mm triangular `120°` drill guides using the **exact same orientation as the center piece**:
- Home FDM (Bambu X1C, ASA/PETG): [`drill-guide_3_holes_v3_od22_triangle_fdm.step`](../jig/drill-guide_3_holes_v3_od22_triangle_fdm.step)
- JLC3DP SLM (316L steel): [`drill-guide_3_holes_v3_od22_triangle_slm.step`](../jig/drill-guide_3_holes_v3_od22_triangle_slm.step)

### Exact Hole Coordinates (from tube cut end `X = 0`, shaft along `-X`)
| Hole | Distance from tube end (`X`) | Bolt-Entry Side (`Ø 2.20` + `Ø 3.80` CSK) | Opposite Hex-Nut Pocket (`3.95 mm` AF @ `-4.40`, `1.8°` draft, `45°` chamfer) | Leader-Line Channels |
| :--- | :---: | :---: | :---: | :---: |
| **Hole 1** | `14.0 mm` (`X = -14.0`) | **`0°` (`+Z`, straight UP)** | `180°` (`-Z`, bottom) | `88°` & `268°` (`6.85 mm` wall) |
| **Hole 2** | `28.0 mm` (`X = -28.0`) | **`120°`** (`+0.866 Y, -0.5 Z`) | `300°` (`-0.866 Y, +0.5 Z`) | `43°` & `223°` (`5.57 mm` wall) |
| **Hole 3** | `42.0 mm` (`X = -42.0`) | **`240°`** (`-0.866 Y, -0.5 Z`) | `60°` (`+0.866 Y, +0.5 Z`) | `1° (+Z)` & `181° (-Z)` (`3.28 mm` wall) |

> **Bench alignment:** Slide the triangular drill jig onto **any of the 4 tube ends** (center piece left/right or bar end left/right) with **Hole 1 (`d = 14 mm`) facing straight UP (`+Z`)**, drill one wall of the carbon tube per hole, roll `120°`, repeat. The M2 hex nuts sit captive inside the bar-end pockets (inside the carbon tube), and the M2 countersunk bolts enter through the drilled holes on `0° / 120° / 240°`.

## Hardware & Fit
- **Target tube:** Carbon tube `OD 22.00 mm / ID 20.00 mm` (bar-end shaft `OD 19.90 mm`, `0.10 mm` diametral clearance, `100 mm` insertion depth).
- **Fasteners:** 3× **M2 × 20 mm countersunk bolts** + 3× **M2 hex nuts** per bar end (unified with the `v3` / `v4_split` titanium center pieces — `12× M2 × 20 mm` bolts + `12× M2` nuts for the entire bar).
- **Material:** PA12 SLS nylon (recommended) or high-infill ASA/PETG.

## Files
- Bar end body STEP (single body, JLC3DP-ready): `bar-end-body_22-20_3_holes_v3.step`
- Bar end knob STEP (single body, JLC3DP-ready): `bar-end-knob_22-20_3_holes_v3.step`
- SolidCraft source: `bar-end_22-20_3_holes_v3.sc`
