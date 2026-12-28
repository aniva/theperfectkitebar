# Bar Stopper — `variant_bungee_cordlock` (2-Piece Self-Energizing Wedge + 2.5 mm Bungee)

A compact, **2-piece zero-metal, zero-thin-flexure** active bar stopper for **4 mm twin sheeting lines** and a **2.5 mm safety line**, designed for **MJF/SLS PA11-HP** (and clean support-free FDM prototyping on QIDI Q2).

Instead of relying on a thin plastic cantilever stem (which risks creep or snapping under impact) or a metal coil spring (which corrodes in saltwater), this variant uses a **chunky solid 10° wedge plunger** biased by a short loop of **2.5 mm marine shock cord (bungee)**.

---

## Files

| File | Description |
| :--- | :--- |
| [`bar-stopper-body_bungee-cordlock_mjf.step`](bar-stopper-body_bungee-cordlock_mjf.step) / [`.stl`](bar-stopper-body_bungee-cordlock_mjf.stl) / [`.sc`](bar-stopper-body_bungee-cordlock_mjf.sc) | **Part 1 — Outer Shell** (`22.3 × 19.5 × 26.0 mm` overall incl. safety loop, `13.3 mm` body depth, `4,270 mm³`, `~4.4 g` PA11-HP) |
| [`bar-stopper-plunger_bungee-cordlock_mjf.step`](bar-stopper-plunger_bungee-cordlock_mjf.step) / [`.stl`](bar-stopper-plunger_bungee-cordlock_mjf.stl) / [`.sc`](bar-stopper-plunger_bungee-cordlock_mjf.sc) | **Part 2 — 10° Wedge Plunger** (`15.5 × 11.5 × 16.0 mm`, `1,889 mm³`, `~1.9 g` PA11-HP) |

**Total printed assembly mass:** `~6.3 g` (PA11-HP) + `~40 mm` of `2.5 mm` marine bungee.

---

## How It Works (10° Self-Energizing Wedge)

1. **LOCKED (Resting State):** The `2.5 mm` bungee pulls the plunger **down and out** (`-Z, -Y`) along the internal **10° ramp**, offsetting the plunger's twin `Ø 4.50 mm` sheeting bores by **`1.50 mm`** relative to the shell's bores (`3.00 mm` clear pinch on `4.0 mm` Dyneema).
2. **SELF-ENERGIZING UNDER BAR PUSH:** When the kite bar pushes **upward** against the bottom of the stopper, the sheeting lines try to drag the plunger **down** relative to the shell — pulling it *deeper* down the `10°` wedge and increasing pinch proportionally to load.
   - Under an extreme QR-release slam while the rider holds the bar, the Dyneema still slips before any structural failure, allowing the stopper to ride up to the V-splitter without damaging the lines.
3. **ONE-THUMB RELEASE:** Pressing the rounded front thumb pad (`1.60 mm` proud when locked) **inward by `1.50 mm`** slides the plunger **up and in** (`+Z, +Y`) along the `10°` ramp, bringing all four `Ø 4.50 mm` bores into dead-center alignment (`Y = 0.00`) so the stopper glides freely up or down the sheeting lines.

---

## Key Dimensions & Verification

| Feature | Specification |
| :--- | :--- |
| **Overall Envelope** | `22.3 mm (X) × 19.5 mm (Y, incl. safety loop) × 26.0 mm (Z)` (`13.3 mm` shell depth) |
| **Sheeting Line Bores** | `2× Ø 4.50 mm` at `X = ±4.00 mm, Y = 0.00 mm` (`8.0 mm` pitch — matches V5 swivel & `v4_split` center piece); `R = 0.85 mm` flared outer lips on shell, `R = 0.70 mm` on plunger |
| **Safety Line Loop** | Short right-back tangent U-lug at `(+4.00, +7.80 mm)`, `Ø 4.60 mm` bore (`2.5 mm` safety line), `6.5 mm` tall (`Z = +0.5..+7.0 mm`), `R = 0.70 mm` top/bottom rims — aligns directly behind the right sheeting line |
| **Plunger Clearance** | `0.40 mm` slip fit per side (`15.5 mm` plunger in `16.3 mm` pocket), `1.80 mm` internal stroke (`1.50 mm` needed to align) |
| **Bungee Path** | `Ø 2.90 mm` bores (`R = 0.45 mm` anti-chafe transition fillets) + fully enclosed `Ø 4.40 × 3.2 mm` bottom knot pocket in shell & `Ø 4.30 mm` top knot pocket in plunger |
| **SolidCraft Geometry Audit** | `0` errors on both bodies; `0` interferences in assembled locked state (`inspect.interference: count 0`) |
| **Wall Thickness Audit (`min = 1.20 mm`)** | **Shell:** `0` faces below min (thinnest `1.545 mm`) · **Plunger:** `0` faces below min (thinnest `1.350 mm`) |

---

## Assembly & Rigging (2.5 mm Marine Bungee)

1. Cut **`~50 mm`** of `2.5 mm` marine-grade shock cord (bungee).
2. Tie a tight **overhand stopper knot** (or figure-8) at one end and seat it in the **plunger's top recessed knot pocket** (`Ø 4.30 mm`), feeding the free end down through the plunger's `Ø 2.90 mm` bore.
3. Slide the plunger into the shell's front pocket while guiding the bungee tail down through the **shell's bottom `Ø 2.90 mm` bore**.
4. Pull moderate preload tension on the bungee tail (`~25–40%` stretch so the plunger snaps crisply back to LOCKED), tie an **overhand stopper knot** tight against the bottom recessed pocket (`Ø 4.40 mm`), trim flush, and melt the cut end cleanly.
5. **Line Rigging Order:** Thread the twin `4 mm` sheeting lines through the aligned bores (press thumb pad flush while threading) between the V-splitter and bar center piece; pass the `2.5 mm` safety line through the right-back safety loop.

---

## FDM Prototyping Notes (QIDI Q2 — PLA / PETG / PA)

- **Print Orientation:**
  - **Shell:** Lay flat on its **side (`±X` face)** or **back (`+Y`)** — wait: laying flat on the **front face (`-Y`, `Z` horizontal)** or **upright (`-Z` bottom on bed)** works cleanly; **upright (`-Z` on build plate)** keeps all vertical bores perfectly round and needs only minimal tree support under the `10°` pocket ceiling (`10°` ramp itself is shallow enough that a small support plug pops right out).
  - **Plunger:** Lay on its **flat side (`±X`)** or **upright** — zero internal supports needed!
- **Layer Height:** `0.12–0.16 mm` (keeps the `10°` sliding ramp smooth; light rub with `400`-grit paper makes the action buttery).
