# Bar End 22/20 (`variant_j_horn_hex_nut` Upgrade) — Native 3-Hole 120° `M2 × 20 mm` + Wide Bungee Arch

100% native parametric SolidCraft B-rep upgrade of `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.step`, unifying the bar end onto the **exact same 3-hole `120°` `M2 × 20 mm` through-bolt + short hex-nut saddle spec** as `bar-center-piece_22-20_3_holes_v3.step` and `v4_split.step`, widening the knob & barrel bungee channel (`Ø 4.20 mm` bore, aligned `18°` front barrel taper into a `144°` `R = 3.10 mm` knob U-turn with `R = 0.78 mm` bellmouths), and preserving the open-bore rear `180°` tubular U-turn arch and dovetail O-ring groove.

## What Changed vs. Original Variant 7
| Feature | Original (`bar-end_22-20_sls.step`) | Rebuilt (`bar-end_22-20_3_holes_v3.step`) |
|---|---|---|
| Hole count | 4 through-bolts (`10 / 16 / 40 / 46 mm`) | **3 through-bolts** (`14.0 / 28.0 / 42.0 mm`) |
| Angular spacing & clocking | `±Z` (2×) and `±Y` (2×) (`90°` pairs) | **`0° (+Z, TOP) / 120° / 240°`** — **Hole 1 aligned at the top, identical to center piece v3** |
| Through-bolt structure | `Ø 2.20 mm` through + opposite M2 hex-nut pocket | **100% matches center piece v3 / v4_split (`M2 × 20 mm` spec):** `Ø 2.20 mm` clearance bore (`13.55 mm` straight) + **`Ø 3.80 mm × 90°` (`0.80 mm` deep) bolt-entry countersink** + internal nut seat at **`r = -4.40 mm`** (`14.35 mm` bolt grip from sleeve OD, exact `3.00 mm` thread past nut) + **`3.95 mm` AF hex pocket** (2 flats parallel to `X`) **drafted outward at `1.8°` per wall** (`→ 4.25 mm` AF at mouth) + **`45°` (`0.80 mm` wide) 6-sided outer hex chamfer**. Wrapped in **streamlined PA12 bosses** (`Ø 5.30 mm` slim cylinder + `7.00 mm` AF `1.8°`-drafted hex from `r = -2.85 mm`, `≥ 1.55 mm` wall everywhere) with **`R = 1.0 mm`** bore-root and **`R = 0.80 mm`** cylinder-to-hex step fillets on all 3 holes |
| Leader-line channels (`2.5 mm` line) | `±Y` → `90°` spiral → `±Z` | **`144°` (`R = 3.10 mm`, `18°` straight tangent, `2.00 mm` septum, `R = 0.78 mm` bellmouths, `≥ 1.56 mm` wall everywhere) knob U-turn** handing off seamlessly (`0.00 mm` alignment offset) into a matching `18°` front barrel taper (`X = 18..35 mm`, `R = 0.70 mm` socket mouths), smooth bowed barrel path, and **`-90°` quarter-turn cosine curve** (`X = -11.0..-44.0 mm`), cut with a native **`Ø 4.20 mm` swept pipe at `r = 8.10 mm`** (`≥ 2.65 mm` min solid wall to every through-bolt & hex-nut pocket, `1.50 mm` continuous outer lip chamfer) and connecting through a flush open rear **`180°` (`Ø 4.20 mm` bore / `Ø 7.30 mm` arch, `1.55 mm` wall)** U-turn arch with `R = 0.28 mm` bore mouths and 4-corner rounded knot pockets (`R = 0.35 mm` internal corners, `R = 0.65 mm` channel entry) |
| Old 4-hole shaft (`X = -5.5..-50.0 mm`) | 4 through-holes, 4 hex pockets, hollow central bore | **Rebuilt natively** (`OD 19.90 mm`, zero leftover edges) with a solid bending root (`X = 0..-10.20 mm`, `R = 1.20 mm` front bore channel-casing fillets), **`Ø 13.90 mm` (`R = 6.95 mm`) hollow central bore** stepping smoothly via an analytic **`R = 1.40 mm` toroidal fillet** at `X = -50.0 mm` into the **`1.55 mm` rear sleeve wall** (`bore_rear_r = sleeve_r - 1.55`), **`Ø 7.30 mm` (`1.55 mm` wall) channel casings**, **`1.55 mm` radial / `1.65 mm` axial knot-pocket casings** with **`2.55 mm × 45°` internal transition ramps**, `R = 0.60 mm` rear inner bore rim, open `±Y` crescent windows around the rear U-turn arch (zero trapped SLS powder, `1` closed shell per part!), and **3 streamlined filleted bolt bosses** (`inspect.thickness(min=1.50)` → `below_min: 0` on both `BarEndBody` and `BarEndKnob`). Volumes: **`36,790.11 mm³`** body (`~37.3 g` PA12) + **`1,710.66 mm³`** knob (`~1.7 g`). |
| Outer collar shoulder (`X = 0`) | `OD 23.50 mm` (`0.75 mm` step) + `R 0.80 mm` fillet | Consolidated with `v3` & `v4_split` center pieces: **`OD 23.70 mm` (`hub_r = 11.85 mm`, exact `0.85 mm` flush shrink-tube step)** with a **crisp `90°` outer shoulder edge (no outer shoulder fillet)** for a zero-gap heat-shrink transition. |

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
- **Target tube:** Carbon tube `OD 22.00 mm / ID 20.00 mm` (bar-end shaft `OD 19.90 mm`, `0.10 mm` diametral clearance, `100 mm` insertion depth; outer collar `OD 23.70 mm` / `R = 11.85 mm` with crisp `90°` shoulder = exact `0.85 mm` flush heat-shrink wall step matching both titanium center pieces).
- **Fasteners:** 3× **M2 × 20 mm countersunk bolts** + 3× **M2 hex nuts** per bar end (unified with the `v3` / `v4_split` titanium center pieces — `12× M2 × 20 mm` bolts + `12× M2` nuts for the entire bar) + 1× **`16.0 × 2.0 mm` NBR O-ring** per bar end.
- **Bungee cord (`2.5 mm` standard / `3.0 mm` compatible):** The `Ø 4.20 mm` knob/barrel channel (`4.00 × 4.20 mm` inside the `ID 20 mm` carbon tube) and `Ø 4.20 mm` rear U-turn pass both `2.5 mm` and `3.0 mm` shock cord cleanly (heat-seal/taper the cut tip when feeding). The rear knot pocket (`6.50 mm` W × `8.00 mm` L × `6.45 mm` D at `X = -82..-90 mm`) fits a figure-8 knot on `2.5 mm` bungee; if using **`3.0 mm` bungee**, tie a **single tight overhand knot** so it compresses flush below the `OD 19.90 mm` sleeve when sliding into the carbon tube.
- **Material:** PA12 SLS / MJF nylon (recommended) or high-infill ASA/PETG.

## Files
- Bar end body STEP (single body, JLC3DP-ready): [`bar-end-body_22-20_3_holes_v3_native.step`](bar-end-body_22-20_3_holes_v3_native.step)
- Bar end knob STEP (single body, JLC3DP-ready): [`bar-end-knob_22-20_3_holes_v3_native.step`](bar-end-knob_22-20_3_holes_v3_native.step)
- SolidCraft parametric source (`BarEndBody` + `BarEndKnob`): [`bar-end_22-20_3_holes_v3_native.sc`](bar-end_22-20_3_holes_v3_native.sc)
