# Bar Stopper — `variant_compliant_cordlock` (1-Piece PA11-HP T-Plunger Cord-Lock)

Ultra-compact, monolithic **1-piece PA11-HP compliant cord-lock bar stopper** for the TPKB **Auto-Untwist V5** architecture (`2× 4.0 mm` parallel sheeting lines + `1× 2.5 mm` right-side aligned free safety line).

> **Naming:** Uses the project `variant_<concept>` `snake_case` convention (`docs/naming_migration.md`).  
> **Status:** Prototype ready for QIDI Q2 FDM fit/feel test print prior to MJF PA11-HP order.

---

## 1. Key Specifications

- **Overall Envelope:** **`22.3 × 19.9 × 34.0 mm`** (`X: ±11.15`, `Y: -8.2..+11.7`, `Z: ±17.0 mm`) — narrower than the `23.7 mm` Ti center hub OD, with a `~17.7 mm` Y-seating footprint so it rests solidly on `v4_split` (`11.0 mm` Y-throat) without wedging.
- **Volume / Est. Mass:** `5,991.8 mm³` (`5.99 cm³`) → **`~6.2 g`** in MJF PA11-HP (`1.03 g/cm³`).
- **Process / Material:** **MJF or SLS PA11-HP** (`~45%` elongation at break for elastic cantilever flexure + cold-water impact durability).
- **Minimum Wall Thickness:** **`1.393 mm`** (`0` violations `< 1.20 mm` across the entire part; `≥ 1.45 mm` on plunger hole side walls, back shell wall, and safety-line eye).

---

## 2. Line Routing & Locking Mechanism

| Feature | Coordinates / Dimensions | Function |
| :--- | :--- | :--- |
| **2× Sheeting Line Bores (Body)** | `X = ±4.00 mm, Y = 0.00 mm`, `Ø 4.60 mm` (`R = 0.90 mm` top/bottom & internal lip fillets) | Keeps both `4.0 mm` Marlow Excel Racing lines parallel at `8.00 mm` pitch (`4.00 mm` gap) |
| **1× Safety Line Eye (Right-Back)** | `X = +4.00 mm, Y = +7.80 mm`, `Ø 4.60 mm` (`OD 7.80 mm`, `R = 0.90 mm` entry/exit fillets) | Aligned behind the **right sheeting line** (`+X`) so the `2.5 mm` safety line runs straight through `v4_split`'s right passage to the right front-line loop-to-loop at the V-splitter, 100% isolated from the lock |
| **1-Piece T-Plunger Crossbar** | `15.5 × 10.2 × 9.0 mm` (`Z = +2.0..+11.0 mm`, `0.80 mm` MJF side clearance), `2× Ø 4.60 mm` holes at `(±4.00, -1.80 mm)` (`R = 0.90 mm` lips) | At rest (**LOCKED**), holes are offset `1.80 mm` toward `-Y` (`2.80 mm` effective pinch on `4.0 mm` rope). Press the `-Y` thumb pad `1.80 mm` inward → holes align at `Y = 0.00` (**UNLOCKED**) for zero-drag sliding |
| **Vertical PA11 Flexure T-Stem** | `4.60 mm` wide (`X = ±2.30`) × `1.90 mm` thick (`Y = -6.0..-4.1`) × `14.0 mm` free length (`Z = -12.0..+2.0`) | Centered cleanly between both sheeting lines; `2.44%` peak elastic strain at `1.80 mm` press (`< 3.5%` PA11-HP yield), `~0.9–1.0 kgf` tactile thumb press |
| **Emergency QR Overload Slip** | `R = 0.90 mm` rounded lips on all 8 shearing edges + `2.05 mm` internal travel stop | Under a hard QR release (`>20–30 kgf`), taut lines push the plunger open smoothly so the stopper slides up to the V-splitter without breaking or chewing the cover |

---

## 3. Files & QIDI Q2 FDM Test-Print Tip

- **Manufacturing / Test Print Files:** [`bar-stopper_compliant-cordlock_mjf.step`](bar-stopper_compliant-cordlock_mjf.step) | [`bar-stopper_compliant-cordlock_mjf.stl`](bar-stopper_compliant-cordlock_mjf.stl)
- **Editable SolidCraft Source:** [`bar-stopper_compliant-cordlock_mjf.sc`](bar-stopper_compliant-cordlock_mjf.sc)
- **Kernel Validation:** `1` closed solid (`54` faces), `0` timeline errors, `0` STL warnings, `below_min: 0` (`min wall = 1.393 mm`).
- **QIDI Q2 Test Print Orientation:** Print lying **on its side** (flat `X = ±11.15 mm` cheek on the build plate, `0.12–0.16 mm` layers in PETG or PLA) — the T-plunger, `0.80 mm` side clearance, and `1.90 mm` flexure stem print cleanly with **zero internal supports**.
