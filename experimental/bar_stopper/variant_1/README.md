# Bar Stopper — Variant 1 (Auto-Untwist Dual Sheeting Lines + Free Safety Line)

First-draft requirements and mechanism architecture for a new **1-piece active adjustable bar-throw stopper** designed specifically for the TPKB **Auto-Untwist V5** architecture (`2× 4.0 mm` parallel sheeting lines + `1× 2.5 mm` free-running safety line).

> **Status:** Draft Requirements & Mechanism Selection (no prior TPKB variant — greenfield component).  
> **Industry Reference:** [Epic Kites Stopper Ball](https://www.epickiteskiteboarding.com/gear/accessories/epic-stopper-ball/) (concept inspiration; TPKB targets an **active-release**, 1-piece MJF PA11-HP mechanism rather than passive push-through friction).

---

## 1. Locked Functional Requirements

1. **Active Adjustable Bar-Throw Limiter (1-Piece Preferred)**
   - Sits on the dual sheeting lines **above the bar center piece** (`bar-center-piece_22-20_3_holes_v4_split`) and **below the V-splitter** (`v-splitter_v5_4x20_slm`).
   - Example geometry: V-splitter at `~1.0 m` above the swivel/bar; stopper positioned by the rider at e.g. `~60 cm` to limit bar throw (adjustable up and down on the water).
   - **Active locking mechanism:** Resists being pushed upward by normal bar rest / riding input (`~3–10 kgf` wet or dry on braided `4 mm` Marlow cover). Rider actively releases (squeezes/presses one-handed) to slide it up or down, then lets go to re-lock.
   - **Single-piece construction:** Avoid extra pieces, screws, springs, or O-rings; leverage **MJF / SLS PA11-HP** flexure elasticity (`~45%` elongation at break).

2. **Line Organization & Mating Geometry**
   - **Sheeting lines:** `2×` Marlow Excel Racing / Evolution Race **`4.0 mm`** (with cover), **`8.00 mm` center-to-center** (`X = ±4.00 mm, Y = 0.00 mm`, **`4.00 mm` clear gap** between ropes) — parallel end-to-end from V5 Swivel Bell Cap → V4 Split Center Piece → Bar Stopper → V5 V-Splitter.
   - **Safety line:** `1×` **`2.5 mm`** Dyneema front-line flag-out at **`(0.00, +5.10 mm)`** — dedicated smooth, generously filleted closed tunnel (`Ø 5.0–5.5 mm`, `R ≥ 1.5 mm` flared entries) that passes **100% freely** with zero pinch or snagging at all times.
   - **Hub seating footprint:** Stopper base wider than `11.0 mm` in `Y` (target `~24–28 mm` deep × `~32–36 mm` wide) so it rests cleanly on the `v4_split` top rim (`38.0 × 11.0 mm` throat, `R = 1.80 mm` rim fillet) without wedging into the funnel.

3. **Material, Load & Emergency QR Slip**
   - **Process / Material:** **MJF or SLS PA11-HP** (primary choice for compliant flexures & cold-water ductility) or **PA12**.
   - **Minimum wall thickness:** `≥ 1.40 mm` structural (`≥ 1.20 mm` absolute JLC3DP SLS/MJF floor).
   - **Rope-contact edges:** Generous fillets (`R ≥ 1.5–2.0 mm`) on all rope contact surfaces — zero sharp edges or teeth.
   - **Emergency QR Overload Slip (CRITICAL):** If the rider pops the **Quick Release (QR)** under load while still holding/pushing the bar, the stopper **MUST slip upward toward the V-splitter** (target slip threshold `~15–30 kgf`) **without breaking, jamming, or damaging the `4 mm` sheeting lines or `2.5 mm` safety line**.

4. **Rigging & Assembly Sequence (Thread-Through, Closed Holes)**
   Because the stopper is threaded during bar assembly, all 3 line passages can be **fully closed** (stronger, zero risk of lines escaping side slots):
   1. Cut `4 mm` sheeting rope to length (e.g., `~9 ft` / `~2.75 m`).
   2. Loop through **V-Splitter V5** at the midpoint.
   3. Thread **Bar Stopper** onto both sheeting legs.
   4. Thread **Bar Center Piece (`v4_split`)** onto both sheeting legs.
   5. Thread **V5 Swivel Bell Cap** onto both sheeting legs.
   6. Push stripped ends through **V5 Swivel Shaft + Half-Rings** and tie figure-8 knots.
   7. Bolt the **V5 Swivel Bell Cap** closed.

---

## 2. Physics Check & Refined 1-Piece Architectures

### Why a Simple Compliant S-Bend Fails Under Kite Tension
If a soft PA11 flexure deflects a taut sheeting line sideways by `~20°`, normal kite pull (`T ≈ 25 kgf` per leg = `50 kgf` total) generates a straightening force of:
$$F_{\text{straighten}} = 4 \cdot T \cdot \sin(20^\circ) \approx 34\text{ kgf}$$
That straightening force would overpower any thumb-releasable flexure (`2–4 kgf`) and straighten the S-bend on its own while riding. Therefore, the release axis **must be decoupled from kite line tension** (ropes run straight through the stopper).

### Candidate 1-Piece PA11-HP Mechanisms (Decoupled from Line Tension)

| Concept | Mechanism | Hold & Release | Creep & QR Slip Behavior |
| :--- | :--- | :--- | :--- |
| **Concept 1 *(Recommended — Refined B)*** | **1-Piece Self-Energizing Compliant Cam with Hard Slip-Limit Stop** | Both `4 mm` ropes run **straight** (`0°` bend) between a fixed smooth wall and a pivoting PA11 cam jaw suspended on a living hinge. Light rest contact (`~3.85 mm` gap) → upward bar push drags the cam slightly tighter (`~25–30°` cam angle) until it hits a **built-in hard stop at `3.3–3.4 mm` gap**. Squeeze/lift the side release tabs (`~2–3 kgf`) to open jaw to `4.6 mm` and slide freely. | **Zero static creep** (near-zero rest strain in storage). **Guaranteed smooth QR slip** because the hard stop prevents infinite wedging/jamming — at `~15–30 kgf` the rounded smooth cam lets the rope slip safely upward. |
| **Concept 2 *(Option A)*** | **1-Piece Compliant Pinch-Jaw ("Squeeze-to-Open")** | Opposing rounded PA11 flexure jaws continuously pinch both `4 mm` lines (`~3.4–3.5 mm` rest gap). Squeeze ergonomic side paddles inward to flex jaws open (`→ 4.6 mm`) and slide. | Simpler geometry, symmetric hold up & down. Watch-out: constant rest compression can cause **PA11 stress relaxation / creep** over months unless interference is kept small (`< 2%` flexure strain). |

---

## 3. Variant 1 Prototype (`bar-stopper_v1_mjf`) — Compact 1-Piece Clothespin Cam

- **Bounding Box:** `24.0 × 22.0 × 32.0 mm` (`X: ±12.0`, `Y: -12.4..+9.6`, `Z: ±16.0`) — matches the `23.7 mm` Ti center hub OD.
- **Volume / Est. Mass:** `11,239.3 mm³` (`11.24 cm³`) → **`~11.6 g`** in MJF PA11-HP (`1.03 g/cm³`).
- **Line Channels:**
  - `2×` `Ø 4.50 mm` sheeting bores at `(±4.00, 0.00)` with `R = 0.80 mm` top/bottom entry fillets + `3.5 mm` internal central divider fin keeping both `4 mm` ropes cleanly parallel at `8.00 mm` pitch (`4.00 mm` clear gap).
  - `1×` `Ø 5.00 mm` free-running safety-line tunnel at `(0.00, +5.10)` with `R = 0.80 mm` top/bottom entry fillets (`2.5 mm` safety line passes 100% freely).
- **1-Piece Clothespin Self-Energizing Cam:**
  - `12.0 mm` wide cam (`0.80 mm` MJF clearance gap per side inside `13.6 mm` window) suspended on two `Ø 1.80 mm` PA11 torsion pivot bars (`2.80 mm` free twisting length per side via `Ø 3.40 × 2.0 mm` buried cheek relief pockets).
  - Smooth `R = 1.0 mm` rounded cam nose at `Y = -1.85 mm` (`3.85 mm` rest gap → near-zero storage creep).
  - Built-in **Hard Slip-Limit Stop** (`0.80 mm` below cam heel) capping minimum pinch at `~3.30 mm` so emergency QR overload slides smoothly to the V-splitter.
- **Files:** [`bar-stopper_v1_mjf.sc`](bar-stopper_v1_mjf.sc) | [`bar-stopper_v1_mjf.step`](bar-stopper_v1_mjf.step) | [`bar-stopper_v1_mjf.stl`](bar-stopper_v1_mjf.stl)
- **Validation:** `1` closed solid (`78` faces), `0` timeline errors, `0` wall-thickness violations `< 1.20 mm` (min `1.315 mm`).
- **QIDI Q2 FDM Test Print Note:** Print lying on its side (`X = ±12 mm` cheek flat on the bed) with `0.12–0.16 mm` layers in PETG or PLA to test the clothespin trigger feel and wet `4 mm` Marlow rope grip before ordering MJF PA11-HP.
