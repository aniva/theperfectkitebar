# Gold-Standard Dovetail O-Ring Groove Specification

Complete geometric and parametric specification for the sleeve-end **dovetail O-ring retention groove**, measured directly from the upstream gold-standard bar end (`hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_7/bar-end_22-20_sls.step`) and standardized across both the **bar end** and **bar center piece** sleeves.

A dovetail undercut locks the elastomeric O-ring mechanically inside the groove so it cannot roll or pop out during carbon-tube assembly/disassembly, while providing a watertight radial compression seal inside the `ID 20.00 mm` carbon tube.

---

## 1. Cross-Section Profile (Revolved Around Tube Axis `X`)

| Feature | Gold-Standard Value (`22/20 mm`) | Parametric Formula | Notes |
| :--- | :---: | :---: | :--- |
| **Sleeve outer radius (`sleeve_r`)** | `9.950 mm` (bar end) / `9.965 mm` (center piece) | `(tube_id - clearance) / 2` | `0.10 mm` (SLS) or `0.07 mm` (SLM) diametral slip fit |
| **Groove radial depth** | **`1.450 mm`** (bar end) / **`1.500 mm`** (center piece) | `1.45` (SLS) / `1.50` (SLM) | Radial depth from `sleeve_r` to groove floor |
| **Groove floor radius (`oring_floor_r`)** | **`8.500 mm`** (bar end) / **`8.465 mm`** (center piece) | `sleeve_r - 1.45` (bar end) / `sleeve_r - 1.50` (center piece) | Target O-ring ID stretches snugly over `Ø 16.9–17.0 mm` |
| **Outer mouth width (at `sleeve_r`)** | **`2.500 mm`** | `2.50` | Narrower than floor (`±1.25 mm` from groove center) to retain O-ring |
| **Inner floor width (at `oring_floor_r`)** | **`3.500 mm`** | `3.50` | Wider than mouth (`±1.75 mm` from groove center) |
| **Dovetail wall angle** | **`~19.0°–20.0°`** per side | `atan(0.50 / 1.45) = 19.03°` | `0.50 mm` axial undercut per side over `1.45 mm` depth |
| **Corner fillets (all 4 corners)** | **`R = 0.32 mm`** | `0.32` | Applied to both outer mouth rims (prevents O-ring slicing) and both inner floor roots (stress relief) |
| **Minimum wall under groove floor** | **`≥ 1.25 mm`** (SLM Ti) / **`≥ 1.50 mm`** (SLS PA12) | `oring_floor_r - bore_r` | Center piece: `8.465 - 7.20 = 1.265 mm`; Bar end: `8.500 - 7.00 = 1.500 mm` |

### Target O-Ring Size & Workshop Stock (`OD 22 / ID 20 mm` Carbon Tube)
- **Primary O-ring (In Stock — 120 pcs):** **`16.0 × 2.0 mm`** black NBR (`ID 16 / OD 20 / CS 2.0 mm`, workshop `item_id: 199`) — **`5.8%` ID stretch** on `Ø 16.93 mm` groove floor (`CS_eff ≈ 1.94 mm`), seats snugly with zero roll.
- **Secondary In-Stock Option (50 pcs):** **`17.0 × 2.0 mm`** black NBR (`ID 17 / OD 21 / CS 2.0 mm`, `item_id: 285`) — `0%` stretch on floor (relies on dovetail undercut for retention).
- *Not recommended from stock:* `15 × 2.0 mm` (`~13%` over-stretch, exceeds `5–8%` static guideline) and `19 × 2.0 mm` (`OD 23 mm`, too loose on `Ø 16.93 mm` floor).
- **Why SLM Titanium stays at `R = 8.465 mm` (do not round up to `8.50 mm`):** Rounding the rigid titanium floor up to `8.50 mm` (`H = 1.500 mm`, `25%` nominal squeeze) sits directly on the tightest handbook ceiling with zero margin for unmachined SLM overhang surface roughness (`+0.03–0.05 mm`) or tight carbon tube IDs (`19.95 mm`), risking O-ring pinching/shaving on the cut carbon lip during insertion. `R = 8.465 mm` (`H = 1.535 mm`, `~21%` stretched squeeze) keeps rigid metal parts safely centered in the `1.50–1.60 mm` gland window (while compliant SLS PA12 nylon tolerates `R = 8.500 mm` to preserve its `1.50 mm` inner wall).

### `oringhandbook.com` Static Radial Piston Gland Validation (`CS = 2.0 mm`, Bore `ID 20.00 mm`)
Reference: **[O-Ring Handbook — Groove Charts](https://oringhandbook.com/groove-charts/)** (Static Radial Piston Gland):

| Parameter | `oringhandbook.com` Standard (`CS = 2.0 mm`) | TPKB Center Piece (`R_floor = 8.465 mm`) | Status |
| :--- | :---: | :---: | :---: |
| **Radial gland height (`H`)** | `1.50 – 1.60 mm` | **`1.535 mm`** (`10.000 - 8.465`) | Pass |
| **Radial squeeze (%)** | `15% – 25%` *(sweet spot `~20%`, max `30%`)* | **`23.3%` nominal / `20.9%` stretched** | Pass |
| **Gland width (`b`)** | `2.40 – 2.70 mm` *(rect)* | **`2.50 mm` mouth / `3.50 mm` floor** *(dovetail)* | Pass |
| **Gland volume fill (%)** | `65% – 85%` *(hard cap `< 90%`)* | **`68.2%`** (`3.14 / 4.61 mm²`) | Pass |
| **ID stretch on groove floor** | `1% – 5%` *(max `8%`)* | **`5.8%`** (`16 × 2.0 mm` on `Ø 16.93 mm`) | Pass |
| **Corner radii (`r1 / r2`)** | `0.20 – 0.50 mm` *(anti-nick)* | **`R = 0.32 mm`** on all 4 corners | Pass |
| **Lead-in chamfer** | `15° – 20°` *(or smooth chamfer)* | **`0.70 mm × 45°`** at sleeve tip | Pass *(lube on install)* |

---

## 2. Axial Placement & Sleeve-Tip Lead-In

| Part | Sleeve Tip (`X`) | Groove Center (`X`) | Mouth Span (`X`) | Floor Span (`X`) | Tip Lead-In Chamfer |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **Bar End (v3)** | `-100.00 mm` | **`-96.80 mm`** (`3.20 mm` from tip) | `-98.05 .. -95.55 mm` | `-98.55 .. -95.05 mm` | `0.70 mm × 45°` |
| **Bar Center Piece (v3, `±X`)** | `±75.00 mm` | **`±71.80 mm`** (`3.20 mm` from tip) | `±73.05 .. ±70.55 mm` | `±73.55 .. ±70.05 mm` | `0.50 mm × 45°` |
| **Bar Center Piece (v4 Split, `±X`)** | `±77.50 mm` | **`±74.30 mm`** (`3.20 mm` from tip) | `±75.55 .. ±73.05 mm` | `±76.05 .. ±72.55 mm` | `0.50 mm × 45°` |

> **Rule:** Keep the groove centered **`3.20 mm`** inboard of the sleeve tip so the outer retention lip (`1.95 mm` axial land minus `0.70 mm` tip chamfer = `1.25 mm` full-diameter land) stays strong against axial O-ring shear during assembly.

---

## 3. CAD Construction Pattern (SolidCraft / Parametric Sketches)

Build the dovetail groove directly inside the **primary sleeve revolve profile** (not as a secondary boolean cut) so it resizes parametrically with `tube_id` and `sleeve_r` with zero sliver faces:

1. **Sketch plane:** Place the sleeve revolve profile on the **`XZ` plane** (keeping the revolve seam at `Y = 0`, away from side-entry leader channels at `Z = 0, Y = ±sleeve_r`).
2. **Groove polyline points** (relative to groove center `X_c`, moving toward the sleeve tip):
   - `[X_c + 1.25, sleeve_r]` → `[X_c + 1.75, oring_floor_r]` → `[X_c - 1.75, oring_floor_r]` → `[X_c - 1.25, sleeve_r]`
3. **Sketch fillets:** Apply **`R = 0.32 mm`** to all 4 groove vertices inside the revolve sketch before revolving `360°` around the `X` axis.
4. **Tip chamfer:** Include the `0.70 mm × 45°` tip lead-in directly in the same revolve profile (`[X_tip + 0.70, sleeve_r]` → `[X_tip, sleeve_r - 0.70]`).
5. **Bore clearance check:** Confirm `oring_floor_r - bore_r ≥ 1.25 mm` (SLM Ti) or `≥ 1.50 mm` (SLS PA12) in `XZ` and `XY` cross-sections, and verify clean rebuild on `24/22 mm` parameter resize (`inspect.parameter_variants`).
