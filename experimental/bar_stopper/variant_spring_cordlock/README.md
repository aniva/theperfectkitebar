# Bar Stopper — `variant_spring_cordlock` (Symmetric Rounded-Pebble, Buried 8 × 10 mm Spring)

A sleek, snag-free, **symmetric rounded-pebble** active bar stopper for **4 mm twin sheeting lines** and a **2.5 mm safety line**, designed for **SLS/MJF PA11** (and clean FDM prototyping on QIDI Q2).

- **Zero rear spring bump & zero external safety ring:** Both the buried **`8.0 × 10.0 mm`** compression spring and the internal **`Ø 3.60 mm` safety-line bore** live cleanly inside one **`22.0 × 15.6 × 19.0 mm`** rounded pebble.
- **300 kg jump-safe:** Under extreme line tension, the lines simply compress the plunger slightly against the spring instead of bursting rigid plastic walls, then snap right back to locked when load drops.

---

## Files

| File | Description |
| :--- | :--- |
| [`bar-stopper-body_spring-cordlock_mjf.step`](bar-stopper-body_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-body_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-body_spring-cordlock_mjf.sc) | **Part 1 — Symmetric Rounded-Pebble Shell** (`24.4 × 17.2 × 24.0 mm`, `6,793 mm³`, `~7.0 g` PA11) |
| [`bar-stopper-plunger_spring-cordlock_mjf.step`](bar-stopper-plunger_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-plunger_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-plunger_spring-cordlock_mjf.sc) | **Part 2 — Straight Sliding Inner Lock** (`15.5 × 9.45 × 11.4 mm` incl. centering pin, `1,139 mm³`, `~1.2 g` PA11) |

**Total printed assembly mass:** `~8.2 g` (PA11) + `1×` `8 × 10 mm` stainless spring.

---

## Spring & Geometry Specification

| Feature | Specification |
| :--- | :--- |
| **Spring (Locked Spec)** | **OD `8.0 mm` · Free Length `10.0 mm`** (`0.9 mm` wire → `ID 6.2 mm`, solid height `~5.4 mm`) |
| **Buried Spring Pocket** | `Ø 8.50 mm` bore (`Y = +2.15..+10.15 mm`: **`8.00 mm`** locked → **`6.50 mm`** unlocked at `1.50 mm` stroke, `> 1.0 mm` clear of coil bind) |
| **Dual Centering Pins + Rinse Port** | `Ø 5.20 mm` hollow centering pin on shell back + `Ø 5.20 mm` pin on plunger cup, with a straight-through **`Ø 2.50 mm`** saltwater/sand rinse port |
| **Sheeting Bores** | `2× Ø 4.50 mm` at `X = ±4.00 mm` (Shell `Y = 0.00`, Lock `Y = -1.50` → `1.50 mm` pinch offset); `R = 0.85 mm` flared outer lips, `R = 0.70 mm` on plunger |
| **Internal Safety-Line Bypass Channel** | **Continuous smooth C2 lofted `Ø 5.00 mm` bore** (passes `2.5 mm` safety line + front-line **loop-to-loop connection** freely with zero kinks); enters/exits at **`(X = +4.00, Y = +6.25 mm)`** (exact **`1.50 mm`** wall behind right sheeting bore — dead-aligned with V5 swivel cap) and smoothly curves around the buried `Ø 8.50 mm` spring bore to `(+8.20, +9.20 mm)` (`R = 0.65 mm` flared rims, `≥ 1.23 mm` walls everywhere) |
| **Plunger Fit** | Straight `0°` slide, `0.30 mm` slip clearance per side, `1.50 mm` proud rounded thumb pad (presses dead flush to align bores), `1.80 mm` max travel |
| **Verification Audit** | `0` CAD errors · **`0` interferences** · `below_min: 0` (`1.20 mm` floor): **Shell min wall `1.233 mm`**, **Plunger min wall `1.503 mm`** |

---

## Assembly (3 Seconds)

1. Drop the **`8 × 10 mm`** stainless compression spring onto the shell's rear `Ø 5.20 mm` centering pin.
2. Slide the **inner lock** straight into the front window (its rear centering pin slips directly into the spring).
3. Press the thumb pad **flush (`1.50 mm`)**, push both `4 mm` sheeting lines through, and release — the lines capture the lock permanently.
4. Pass the `2.5 mm` safety line through the internal right-back `Ø 3.60 mm` bore.
