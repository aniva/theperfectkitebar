# Bar Stopper — `variant_spring_cordlock` (Compact Spring-Knob + Integrated 3.0 mm C-Strap Safety Loop)

An ultra-light (`~4.0 g` PA11 total), compact active bar stopper for **4 mm twin sheeting lines** and a **2.5 mm safety line**, engineered to a strict **`≥ 1.50 mm` SLS PA11 wall floor everywhere**, with a rock-solid **`3.00 mm` thick C-strap safety loop** (`R = 1.25 mm` rims) and a **shaved back-right corner** so a **loop-to-loop connection** (safety line to front center line) passes completely freely during QR release without wearing through the loop.

---

## Files

| File | Description |
| :--- | :--- |
| [`bar-stopper-body_spring-cordlock_mjf.step`](bar-stopper-body_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-body_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-body_spring-cordlock_mjf.sc) | **Part 1 — Compact Shell + Rear Spring Knob + `3.00 mm` C-Strap Safety Loop** (`21.0 × 9.8 × 19.0 mm` main body with shaved back-right corner, `2,909 mm³`, `~2.97 g` PA11) |
| [`bar-stopper-plunger_spring-cordlock_mjf.step`](bar-stopper-plunger_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-plunger_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-plunger_spring-cordlock_mjf.sc) | **Part 2 — Straight Sliding Inner Lock** (`15.5 × 7.75 × 11.4 mm`, matching `R = 2.70 mm` back-right corner + `Ø 5.20 mm` rear centering pin, `1,012 mm³`, `~1.03 g` PA11) |

**Total printed assembly mass:** **`~4.0 g`** (PA11) + `1×` `0.9 × 8.0 × 10.0 mm` stainless spring.

---

## Key Dimensions & Audit

| Feature | Specification |
| :--- | :--- |
| **Spring (Locked Spec)** | **OD `8.0 mm` · Free Length `10.0 mm`** (`0.9 mm` wire → `ID 6.2 mm`, solid height `~5.4 mm`) |
| **Rear Spring Knob** | Centered at `(0.00, Z = 0.00)`, `OD 11.60 mm` (`1.55 mm` wall around `Ø 8.50 mm` bore, `Y = +5.80..+11.75 mm`), **`R = 1.20 mm` root fillet** into back wall, dual `Ø 5.20 mm` centering pins + `Ø 2.20 mm` rear saltwater rinse port (`1.50 mm` pin wall) |
| **Integrated `3.00 mm` C-Strap Safety Loop + Shaved Corner** | Rock-solid **`3.00 mm` uniform strap wall** (`9.0 mm` tall, `X_max = +19.00 mm`, concentric `R_in = 3.00 / R_out = 6.00 mm`, full **`R = 1.25 mm` rims**), **dead-flush** with spring knob back (`Y = +11.75 mm`), **`R = 1.00 mm` root fillets** wrapping both loop-to-body and loop-to-knob junctions for strength and aesthetics, sharing the spring knob's cylindrical side as the left inner wall, plus a **smoothly filleted `R = 3.40 mm` concave corner shave** cut cleanly before joining the strap (zero nick on the inner back wall) |
| **Sheeting Bores** | `2× Ø 4.50 mm` at `X = ±4.00 mm` (Shell `Y = 0.00`, Lock `Y = -1.50` → `1.50 mm` pinch offset); `R = 0.70 mm` flared rims |
| **Outer Shell Fillets** | `R = 2.50 mm` vertical corners, `R = 1.40 mm` continuous top/bottom perimeter (including shaved corner transitions) smoothly variable-tapered to `R = 1.00 mm` across the sheeting-hole span |
| **Verification Audit** | `0` CAD errors · **`0` interferences (locked & unlocked `+1.50 mm`)** · **Strict `≥ 1.50 mm` SLS PA11 floor (`below_min: 0` on both parts):** Shell min wall **`1.500 mm`** (ring strap **`3.00 mm`**), Plunger min wall **`1.502 mm`** |
