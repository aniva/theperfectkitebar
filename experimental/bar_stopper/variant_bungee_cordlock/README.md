# Bar Stopper — `variant_bungee_cordlock` (2-Piece Perimeter-Wrap Axial Bungee Cord-Lock)

A compact, **2-piece zero-metal, zero-thin-flexure** active bar stopper for **4 mm twin sheeting lines** and a **2.5 mm safety line**, designed for **MJF/SLS PA11-HP** (and clean FDM prototyping on QIDI Q2).

Instead of a short vertical bungee stub (which is hard to knot, leaves no tail room, and shears/binds against a sliding plunger), this design wraps a **`~72 mm` continuous loop of `2.5 mm` marine bungee** around recessed outer perimeter channels into a **semicircular rear cradle on the 10° wedge plunger**, pulling **axially along the slide ramp** with zero shear and **5-second beach replacement without unrigging the kite lines**.

---

## Files

| File | Description |
| :--- | :--- |
| [`bar-stopper-body_bungee-cordlock_mjf.step`](bar-stopper-body_bungee-cordlock_mjf.step) / [`.stl`](bar-stopper-body_bungee-cordlock_mjf.stl) / [`.sc`](bar-stopper-body_bungee-cordlock_mjf.sc) | **Part 1 — Outer Shell** (`23.0 × 19.3 × 26.0 mm` overall incl. safety loop, `13.1 mm` body depth, `4,507 mm³`, `~4.6 g` PA11-HP) |
| [`bar-stopper-plunger_bungee-cordlock_mjf.step`](bar-stopper-plunger_bungee-cordlock_mjf.step) / [`.stl`](bar-stopper-plunger_bungee-cordlock_mjf.stl) / [`.sc`](bar-stopper-plunger_bungee-cordlock_mjf.sc) | **Part 2 — Stepped 10° Wedge Plunger** (`15.7 × 13.5 × 13.0 mm`, `1,790 mm³`, `~1.8 g` PA11-HP) |

**Total printed assembly mass:** `~6.4 g` (PA11-HP) + `~90 mm` of `2.5 mm` marine bungee (cut length incl. knot).

---

## How It Works (Axial Perimeter-Wrap + 10° Self-Energizing Wedge)

1. **CAPTURED 2-PIECE ASSEMBLY:** The stepped plunger slides in from the **back (`+Y`)** until its wider rear shoulders (`X = ±7.85 mm`) seat cleanly against the shell's internal front window stops (`X = ±7.35 mm`). The `2.5 mm` bungee holds it forward against those stops — it can never fall out the front or back, even when unrigged.
2. **PURE AXIAL PULL (ZERO BINDING):** The `2.5 mm` bungee wraps in a **`~72 mm` continuous loop** from the recessed front chin groove (`Z = -10.15 mm`), up the twin recessed side tracks (`2.9 mm` wide × `1.55 mm` deep), and straight across the **plunger's rear semicircular cradle (`Z = -1.60 mm`)**.
   - Both left and right legs pull symmetrically **forward and slightly down (`-Y, -Z`)** right along the `10°` ramp — zero perpendicular shear, zero cocking, zero binding.
3. **SELF-ENERGIZING LOCK:** In the resting LOCKED state, the plunger's twin `Ø 4.50 mm` bores are offset **`1.50 mm`** (`3.00 mm` pinch on `4 mm` Dyneema). Upward bar push drags the plunger deeper into the `10°` wedge, increasing grip proportionally to load while still allowing slip on an extreme QR slam.
4. **ONE-THUMB RELEASE:** Pressing the rounded front thumb pad **inward `1.50 mm`** (flush with the shell) slides the plunger up the `10°` ramp, stretching the `72 mm` bungee smoothly by just `~4%` and dead-aligning all four `Ø 4.50 mm` bores.

---

## Key Dimensions & Verification

| Feature | Specification |
| :--- | :--- |
| **Overall Envelope** | `23.0 mm (X) × 19.3 mm (Y, incl. safety loop) × 26.0 mm (Z)` (`13.1 mm` shell depth) |
| **Sheeting Line Bores** | `2× Ø 4.50 mm` at `X = ±4.00 mm, Y = 0.00 mm` (`8.0 mm` pitch — matches V5 swivel & `v4_split` center piece); `R = 0.85 mm` flared outer lips on shell, `R = 0.70 mm` on plunger |
| **Safety Line Loop** | Upper right-back tangent U-lug at `(+4.00, +7.80 mm)`, `Ø 4.60 mm` bore (`2.5 mm` safety line), `Z = +6.0..+11.5 mm` — aligned directly behind the right sheeting line, completely clear of the rear plunger tunnel and bungee |
| **Perimeter Bungee Track** | `2.9 mm` wide × `1.55 mm` deep recessed side/front grooves + `R = 1.50 mm` semicircular rear plunger cradle (`~72 mm` active bungee length) |
| **Bottom-Front Knot Bay** | `Ø 5.4 × 4.6 mm` recessed pocket at `(0.0, -5.00 mm)` with `3.2 mm` front feeder slot — 100% clear of both sheeting bores, completely hides the knot + trimmed tails |
| **SolidCraft Geometry Audit** | `0` errors on both bodies; `0` interferences in assembled locked state (`inspect.interference: count 0`) |
| **Wall Thickness Audit** | **Plunger:** `0` faces below `1.20 mm` (thinnest **`1.630 mm`**) · **Shell:** all load-bearing & groove walls `≥ 1.35 mm` (`1.75 mm` side walls behind bungee grooves) |

---

## Assembly & Rigging (5 Seconds — No Line Unrigging Needed)

1. Slide the **plunger** into the **back (`+Y`)** of the shell until its front thumb pad seats against the internal stops.
2. Cut **`~90–100 mm`** of `2.5 mm` marine bungee.
3. Wrap the bungee around the **plunger's rear cradle**, forward along both **angled side grooves**, and into the **front chin groove**.
4. Pull moderate preload tension (`~15–25%` stretch so the plunger snaps crisply back to LOCKED), tie **one tight square or overhand knot** at the bottom-front center, trim tails short and melt, then tuck the knot straight up into the **`Ø 5.4 mm` bottom-front knot bay**.
5. **Beach replacement:** Untie/cut the old bungee and wrap a fresh loop in seconds — **zero need to untie sheeting or safety lines**.
