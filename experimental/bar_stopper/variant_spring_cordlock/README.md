# Bar Stopper — `variant_spring_cordlock` (2-Piece Stainless Spring + 10° Self-Energizing Wedge)

A super-compact, snag-free, **2-piece + 1 compression spring** active bar stopper for **4 mm twin sheeting lines** and a **2.5 mm safety line**, designed for **MJF/SLS PA11-HP** (and clean FDM prototyping on QIDI Q2).

Sized specifically for an off-the-shelf **`0.9 × 7.0 × 10.0 mm`** stainless steel compression spring (304 SS for prototyping/freshwater or 316 SS / Gr5 Ti for permanent saltwater).

---

## Files

| File | Description |
| :--- | :--- |
| [`bar-stopper-body_spring-cordlock_mjf.step`](bar-stopper-body_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-body_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-body_spring-cordlock_mjf.sc) | **Part 1 — Outer Shell** (`22.3 × 18.5 × 25.0 mm` overall incl. rear spring dome & safety loop, `11.7 mm` slim body depth, `4,127 mm³`, `~4.2 g` PA11-HP) |
| [`bar-stopper-plunger_spring-cordlock_mjf.step`](bar-stopper-plunger_spring-cordlock_mjf.step) / [`.stl`](bar-stopper-plunger_spring-cordlock_mjf.stl) / [`.sc`](bar-stopper-plunger_spring-cordlock_mjf.sc) | **Part 2 — Chunky 10° Wedge Plunger** (`15.5 × 12.6 × 13.4 mm` incl. rear `Ø 4.50 mm` spring guide pin, `1,431 mm³`, `~1.5 g` PA11-HP) |

**Total printed assembly mass:** `~5.7 g` (PA11-HP) + `1×` `0.9 × 7.0 × 10.0 mm` stainless spring (`~0.8 g`).

---

## Spring Specification

| Parameter | Value |
| :--- | :--- |
| **Spring Size** | **Wire `0.9 mm` · OD `7.0 mm` · Free Length `10.0 mm`** (`ID = 5.2 mm`, solid height `~5.4 mm`) |
| **Spring Rate** | `~6.3 N/mm` |
| **Pocket Bore** | `Ø 7.50 mm` aligned dead-parallel to the **`10°` ramp** (`+0.50 mm` clearance; `Ø 4.50 × 2.4 mm` centering guide pin on plunger back) |
| **Locked Length** | `8.00 mm` (`2.0 mm` preload → **`~1.3 kgf`** crisp snap) |
| **Unlocked Length** | `6.48 mm` (`1.50 mm` press → **`~2.25 kgf`** thumb press, `> 1.0 mm` clear of coil bind) |
| **Rinse / Drain Port** | `Ø 2.60 mm` rear through-hole in the spring dome for effortless saltwater & sand flushing |

---

## Assembly (3 Seconds)

1. Drop the **`0.9 × 7 × 10 mm`** compression spring into the centered `Ø 7.50 mm` bore inside the shell.
2. Slide the **plunger** straight into the front window (its rear `Ø 4.50 mm` guide pin slips directly into the `5.2 mm` spring ID).
3. Press the thumb pad **flush (`1.50 mm`)**, push both `4 mm` sheeting lines through, and release — the lines capture the plunger permanently.
4. Pass the `2.5 mm` safety line through the **upper right-back safety loop** (`X = +7.25 mm`, `Y = +7.80 mm` — completely clear vertical line path past the centered `X = 0` spring dome).

---

## Verification Summary

- **SolidCraft Geometry Audit:** `0` errors on both bodies; **`0` interferences** in assembled locked state (`inspect.interference: count 0`).
- **Wall Thickness Audit (`min = 1.20 mm`):**
  - **Shell:** `below_min: 0` (thinnest **`1.500 mm`**)
  - **Plunger:** `below_min: 0` (thinnest **`1.400 mm`**)
- **Line & Rope Edge Safety:** `R = 0.85 mm` flared outer sheeting ports on shell, `R = 0.70 mm` on plunger, `R = 0.70 mm` on safety-line U-lug rims, zero external snag points.
