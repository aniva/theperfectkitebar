# Auto-Untwist Swivel — Variant 5 (`51103CE` Bearing, 2× Knotted `4 mm` Sheeting Ends)

100% native SolidCraft B-rep redesign of the below-the-bar swivel for **Auto-Untwist V5**, using **two separate knotted ends** of `4 mm` Marlow Excel Racing / Evolution Race (cover stripped to `~3 mm` Dyneema core inside the swivel) while keeping the **unchanged Variant 4 SLM Titanium housing (`4.5×36`, `4.5×42`, or `5×45`)** and **`51103CE` ceramic thrust bearing** (`ID 17 / OD 30 / H 9 mm`).

---

## Parts & Print Files

| Part | Qty | Process / Material | Manufacturing Files | Editable Source | Volume / Est. Mass |
| :--- | :---: | :--- | :--- | :--- | :--- |
| **V5 Ti Swivel Shaft** | **1×** | SLM Titanium `TC4` (`Ti-6Al-4V`) | [`swivel-shaft_v5_17x3x9_slm.step`](swivel-shaft_v5_17x3x9_slm.step) \| [`.stl`](swivel-shaft_v5_17x3x9_slm.stl) | [`swivel-shaft_v5_17x3x9_slm.sc`](swivel-shaft_v5_17x3x9_slm.sc) | `3,462.63 mm³` (`~15.3 g` Ti) |
| **V5 Split Half-Ring** | **2×** | MJF `PA11-HP` Nylon *(identical halves, rotated `180°`)* | [`swivel-halfring_v5_mjf.step`](swivel-halfring_v5_mjf.step) \| [`.stl`](swivel-halfring_v5_mjf.stl) | [`swivel-halfring_v5_mjf.sc`](swivel-halfring_v5_mjf.sc) | `2,401.95 mm³` (`~2.5 g` ea) |
| **V5 Knurled Bell Cap** | **1×** | MJF `PA11-HP` Nylon | [`swivel-bellcap_v5_mjf.step`](swivel-bellcap_v5_mjf.step) \| [`.stl`](swivel-bellcap_v5_mjf.stl) | [`swivel-bellcap_v5_mjf.sc`](swivel-bellcap_v5_mjf.sc) | `10,546.29 mm³` (`~10.9 g`) |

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
  - **Open filleted U-shaped tail exit (`-Y` side):** `4.10 mm` wide U-slot (`R 0.60 mm` outer / `R 0.45 mm` inner tangent-chained fillets) opening into the circumferential groove for `30–35 mm` tucked knot tails.
  - **Merged `45°` M3 bolt boss (`R = 13.5 mm`):** Directly united with the `+Y` wall of the knot saddle (zero gap), with `5.70 mm` AF captive M3 hex-nut pocket aligned **tangent to the `R = 18.0 mm` outer ring** (`1.65 mm` outer wall, `≥ 2.0 mm` wall to knot cave).
- **V5 Knurled Bell Cap (`OD 41.0 mm / ID 36.4 mm`, `Z = +9.00..+30.80 mm`):**
  - `2.0 mm` sand-flush gap above V4 housing (`Z = +7.0 → +9.0 mm`), 20× vertical knurling flutes (`≥ 1.60 mm` wall at valleys).
  - **`5.00 mm` top chamber** above half-rings (`Z = +21.0..+26.0 mm`, `3.00 mm` clear above `Z = +23.0 mm` shaft top) bridged by 2× internal M3 standoffs at `45°` / `-135°`.
  - **2× `Ø 4.60 mm` filleted sheeting exits (`R 0.65 / 0.55 mm`):** Dead-on `Y = 0` at `(±4.00, 0.00)` (`8.00 mm` pitch, aligned directly with the `±X` shaft grommets).
  - **Smooth C2 Internal Safety-Line Channel (`Ø 5.00 mm`, `R 0.65 mm` flared entrance & exit):** Printed guide funnel starts at `(0.00, +4.60, Z = +23.30 mm)` (`0.30 mm` clear above the `Z = +23.00 mm` Ti shaft crown) and smoothly lofts to **`(+3.90, +6.25, Z = +30.80 mm)`** (`1.45 mm` wall behind the right sheeting exit, `1.24 mm` clear of the `45°` M3 head counterbore) — dead-aligned with `v4_split`'s right (`+X`) passage and `bar_stopper/variant_spring_cordlock`'s `(+4.00, +6.25 mm)` safety bore, passing a `2.5 mm` safety + front-line loop-to-loop knot freely.

## Validation
- `1` closed solid per part (`0` timeline errors/warnings, `0` assembly interferences across Housing ↔ Shaft ↔ Half-Ring ↔ Bell Cap).

## Right-Side Aligned Safety-Line Channel (Implemented)
- The `2.5 mm` safety line enters the bell cap's smooth C2 lofted `Ø 5.00 mm` guide funnel at `(0.00, +4.60, Z = +23.30 mm)` (`0.30 mm` above the Ti shaft) and exits at **`(+3.90, +6.25, Z = +30.80 mm)`** directly behind the right sheeting line (`+X = +4.00 mm`, away from rider) — aligning straight through `v4_split`'s right passage (zero rub on the `Ø 4.0 mm` center divider pin) → straight through `bar_stopper/variant_spring_cordlock` (`+4.00, +6.25 mm`) → straight to the right front-line loop-to-loop at the V-splitter.
