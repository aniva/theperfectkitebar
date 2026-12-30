# Auto-Untwist Swivel — Variant 5 (`51103CE` Bearing, 2× Knotted `4 mm` Sheeting Ends)

100% native SolidCraft B-rep redesign of the below-the-bar swivel for **Auto-Untwist V5**, using **two separate knotted ends** of `4 mm` Marlow Excel Racing / Evolution Race (cover stripped to `~3 mm` Dyneema core inside the swivel) while keeping the **unchanged Variant 4 SLM Titanium housing (`4.5×36`, `4.5×42`, or `5×45`)** and **`51103CE` ceramic thrust bearing** (`ID 17 / OD 30 / H 9 mm`).

---

## Parts & Print Files

| Part | Qty | Process / Material | Manufacturing Files | Editable Source | Volume / Est. Mass |
| :--- | :---: | :--- | :--- | :--- | :--- |
| **V5 Ti Swivel Shaft** | **1×** | SLM Titanium `TC4` (`Ti-6Al-4V`) | [`swivel-shaft_v5_17x3x9_slm.step`](swivel-shaft_v5_17x3x9_slm.step) \| [`.stl`](swivel-shaft_v5_17x3x9_slm.stl) | [`swivel-shaft_v5_17x3x9_slm.sc`](swivel-shaft_v5_17x3x9_slm.sc) | `3,462.63 mm³` (`~15.3 g` Ti) |
| **V5 Split Half-Ring** | **2×** | MJF `PA11-HP` Nylon *(identical halves, rotated `180°`)* | [`swivel-halfring_v5_mjf.step`](swivel-halfring_v5_mjf.step) \| [`.stl`](swivel-halfring_v5_mjf.stl) | [`swivel-halfring_v5_mjf.sc`](swivel-halfring_v5_mjf.sc) | `2,486.2 mm³` (`~2.54 g` ea) |
| **V5 Knurled Bell Cap** | **1×** | MJF `PA11-HP` Nylon | [`swivel-bellcap_v5_mjf.step`](swivel-bellcap_v5_mjf.step) \| [`.stl`](swivel-bellcap_v5_mjf.stl) | [`swivel-bellcap_v5_mjf.sc`](swivel-bellcap_v5_mjf.sc) | `12,124.1 mm³` (`~12.4 g`) |

### Unchanged Mating Parts & Hardware (BOM)
- **Swivel Housing:** Unchanged V4 SLM Titanium housing (`hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_4/swivel-housing_4.5x36x17x3x9_slm.step`, or `4.5×42` / `5×45`).
- **Bearing:** `51103CE` zirconia ceramic thrust bearing (`ID 17.0 / OD 30.0 / H 9.0 mm`).
- **Fasteners:** **2× M3 × 14 mm** DIN 912 socket-head cap screws (SHCS) + **2× M3 hex nuts** (built to proven `experimental/fasteners/m3x14_substr.step` tolerances: `Ø 5.60 × 3.10 mm` head counterbore, `Ø 3.10 mm` bore, `5.70 mm` AF captive hex-nut pocket, `11.20 mm` grip).

---

## Key Dimensions & Engineering Highlights

- **V5 Ti Swivel Shaft (`Z = -7.00..+23.00 mm`, `30.0 mm` tall):**
  - Exact V4 bearing fit: flange `OD 24.60 mm` (`Z = -7.0..-4.3 mm`, `R 0.60 mm` outer fillets, `R 0.50 mm` neck stress-relief fillet), barrel `OD 16.80 mm` (`0.20 mm` slip fit in `17.0 mm` bearing ID), `ID 12.50 mm` (`2.15 mm` wall, `R 0.80 mm` top & bottom bore fillets).
  - **2× opposing `Ø 6.80 mm` radial holes** on `±X` (`Y = 0`) at `Z = +15.00 mm` to accept the full-depth plastic grommets, with a **`4.60 mm` solid Ti crown** above the holes (`Z = +18.4..+23.0 mm`, `~3.1×` stronger in arch bending than `2.6 mm`).
- **V5 Split Half-Ring (`OD 36.0 mm`, `Z = +9.00..+21.00 mm`, `2.0 mm` sand-flush gap above housing):**
  - **Full-depth inward plastic grommet spigot** (`OD 6.60 mm / ID 3.80 mm`, `1.40 mm` wall, `0.20 mm` slip fit in Ti shaft) trimmed flush to `ID 12.50 mm` with `R 0.70 mm` inner lip fillet — **zero metal contact** on the stripped `3 mm` Dyneema core.
  - **Reinforced whole-cylinder spherical knot seat:** `Ø 12.0 mm` solid cylinder trimmed flush to `OD 36.0 mm`, `Ø 9.0 mm` unbroken spherical cave (`R 1.00 mm` throat fillet, `≥ 1.65 mm` throat wall).
  - **Open filleted U-shaped tail exit (`+Y` side, facing away from bolt column):** `4.10 mm` wide U-slot (`R 0.60 mm` outer / `R 0.45 mm` inner tangent-chained fillets) opening into the circumferential groove for `30–35 mm` tucked knot tails, with **native ordered continuous groove fillets** (`R = 2.00 mm` vertical fillets at both the knot-saddle-to-hub and bolt-column-to-hub junctions, smoothly wrapped by `R = 0.90 mm` horizontal groove floor/ceiling fillets).
  - **Merged `-45°` M3 bolt boss (`(+9.546, -9.546)`, `R = 13.5 mm`) + Snug Tapered M3 Nut Well (`0.30 mm` chamfered mouth) + Inline `-45°` Bolt-Column Keyway + `2.0 mm` Bolt Pilot:** Directly united with the `-Y` wall of the knot saddle (`0.80 mm × 45°` hollow structural chamfers at BOTH base & top of the M3 bolt column trimmed flush to `OD 36.0 mm` & `ID 17.0 mm`, `R 1.00 mm` inner groove hub root fillets, and `R 0.60 mm` knot-saddle root fillets), with a **full-depth `7.50 mm` tapered captive M3 hex-nut well** (`Z = +9.00..+16.50 mm`, `0.30 mm × 45°` entry chamfer on all 6 hex mouth edges, tapering from `5.70 mm` AF entry to **`5.38 mm` AF** at the `Z = +16.50 mm` nut seat — `~1.2°` draft/flat so M3 hex nuts press-fit snugly in PA11 while giving full `M3 × 14 mm` thread engagement), an **inline vertical alignment keyway** exiting straight out of the `-45°` bolt-column apex (`R = 1.25 mm` on `OD 36.0 mm`, `Z = +17.20..+21.00 mm` + `45°` bottom run-out to `Z = +16.35 mm`, `R 0.25 mm` vertical edge fillets, `≥ 1.70 mm` wall to M3 bore and `≥ 1.65 mm` untouched hex-nut outer wall), and a **`2.00 mm` tall `Ø 6.20 mm` alignment pilot** (`1.55 mm` wall around `Ø 3.10 mm` M3 bore, `0.50 mm` top lead-in chamfer, `0.50 mm` root fillet, `0.30 mm` bore chamfer) on top (`Z = +21.0..+23.0 mm`).
- **V5 Knurled Bell Cap (`OD 41.0 mm / ID 36.4 mm`, `Z = +9.00..+34.80 mm`):**
  - `2.0 mm` sand-flush gap above V4 housing (`Z = +7.0 → +9.0 mm`), **20× extended vertical knurling flutes** (`Z = +10.50..+31.00 mm`, `H = 20.50 mm`, `R = 1.10 mm`) matching the raised cap body cleanly to the `R 3.20` top shoulder, a **`0.50 mm × 45°` inner bottom skirt lead-in chamfer** (`Z = +9.0 mm`), and **2× inline internal vertical alignment guide ribs** continuing straight out of the `-45°` & `+135°` M3 bolt standoffs (`R = 1.10 mm` on `ID 36.4 mm`, `Z = +17.50..+21.50 mm` + `1.00 mm × 45°` conical lead-in tip to `Z = +16.50 mm`, `R 0.40 mm` rib-to-skirt vertical fillets, `0.35 mm` radial clearance in the half-ring keyways).
  - **Full SLS Internal Junction Fillets & Fastener Chamfers:** **`R = 1.00 mm`** inner roof-to-skirt wall ring & M3 standoff root fillets, **`R = 0.45 mm`** outer curved-chute-to-roof root fillet, **`R = 0.40 mm`** rib-to-skirt fillets, and **`0.30 mm × 45°` entry chamfers** on both `Ø 5.60 mm` M3 bolt-head counterbores (`Z = +34.80 mm`).
  - **Top Deck Assembly Markings (`Z = +34.80 mm`, `0.45 mm` engraved):** Circular **Arial Bold** `"TPKB 4mm v5"` (`3.1 mm` tall) curving cleanly along the `-135°` rim + right-side **`R →`** assembly orientation indicator at `(+X, Y = 0)`.
  - **`9.00 mm` top chamber** above half-rings (`Z = +21.0..+30.0 mm`, **`7.00 mm` vertical clearance above the `Z = +23.0 mm` Ti shaft crown**) bridged by 2× widened **`R = 5.10 mm` M3 standoffs** at `-45°` / `+135°` fused into the inner skirt wall, with **`R = 0.85 mm` structural root fillets** around the inner roof-to-skirt wall ring & both M3 standoffs, **`Ø 6.45 × 2.20 mm` alignment sockets** (`0.50 mm` lead-in chamfer), and the **same `M3 × 14 mm` bolt head seat at `Z = +27.70 mm`** (deepened counterbore `Z = +27.70..+34.80 mm`).
  - **2× `Ø 5.00 mm` filleted sheeting exits (`R 0.70` top / `R 0.65 mm` bottom):** Dead-on `Y = 0` at `(±4.00, 0.00)` (`8.00 mm` pitch, aligned directly with the `±X` shaft grommets).
  - **Right-Aligned D-Shaped Safety Opening + Curved `")"` Sliding Chute (`66.0 mm²` ≈ `Ø 9.17 mm` circle equivalent):** Unobstructed D-shaped arch opening shifted to the **right (`+X`) side** (`cx = +1.25`, `X = -4.15..+6.65`, `Y = +4.20..+11.60 mm`, `R = 1.80 mm` bottom corners, **`R = 0.85` top / `R = 0.80 mm` bottom continuous rope fillets**) with a **`1.80 mm`-wall curved `")"` sliding chute** wrapping the outer arch (`R 0.35 mm` side fillets, `R 0.30 mm` bottom lip fillet) that funnels smoothly into the `ID 12.50 mm` (`R = 6.25 mm`) Ti shaft throat, ending at **`Z = +24.20 mm` (`+1.20 mm` clear above the `Z = +23.00 mm` Ti shaft crown)** at `R_in = 6.00 mm` (`0.25 mm` inside the shaft bore) so a **`2.5 mm` safety-line to front-line loop-to-loop knot (`≥ Ø 9.0 mm`)** slides straight in and out without snagging on the shaft rim.

## Validation
- `1` closed solid per part (`0` timeline errors/warnings, `0` assembly interferences across Housing ↔ Shaft ↔ Half-Ring ↔ Bell Cap).
- **Bell Cap SLS/MJF wall audit (`min 1.50 mm`):** `below_min: 0` — minimum wall **`1.849 mm`** everywhere.
