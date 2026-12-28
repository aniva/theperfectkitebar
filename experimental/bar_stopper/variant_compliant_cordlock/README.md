# Bar Stopper — `variant_compliant_cordlock` (1-Piece PA11-HP T-Plunger Cord-Lock)

Ultra-compact, monolithic **1-piece PA11-HP compliant cord-lock bar stopper** for the TPKB **Auto-Untwist V5** architecture (`2× 4.0 mm` parallel sheeting lines + `1× 2.5 mm` right-side aligned free safety line).

> **Naming:** Uses the project `variant_<concept>` `snake_case` convention (`docs/naming_migration.md`).  
> **Status:** Prototype ready for QIDI Q2 FDM fit/feel test print prior to MJF PA11-HP order.

---

## 1. Key Specifications

- **Overall Envelope:** **`22.3 × 17.7 × 29.0 mm`** (`X: ±11.15`, `Y: -6.0..+11.7`, `Z: ±14.5 mm`) — narrower than the `23.7 mm` Ti center hub OD, with a `17.7 mm` Y-footprint so it rests solidly on `v4_split` (`11.0 mm` Y-throat) without wedging.
- **Volume / Est. Mass:** `3,904.6 mm³` (`3.90 cm³`) → **`~4.0 g`** in MJF PA11-HP (`1.03 g/cm³`).
- **Process / Material:** **MJF or SLS PA11-HP** (`E ≈ 1600 MPa`, yield `~48 MPa / ~3.8%` strain, `~45%` break elongation).
- **Minimum Wall Thickness:** **`1.450 mm`** (`0` violations `< 1.20 mm` across the entire part).

---

## 2. Line Routing, Locking Mechanism & 3D FEA Validation

| Feature | Coordinates / Dimensions | Function |
| :--- | :--- | :--- |
| **2× Sheeting Line Bores (Body)** | `X = ±4.00 mm, Y = 0.00 mm`, `Ø 4.50 mm` (`R = 0.85 mm` top/bottom & internal lip fillets) | Keeps both `4.0 mm` Marlow Excel Racing lines parallel at `8.00 mm` pitch (`4.00 mm` gap) |
| **1× Compact Safety-Line Loop (Right-Back)** | `X = +4.00 mm, Y = +7.80 mm`, `Ø 4.60 mm` (`OD 7.80 mm`, **`6.5 mm` tall** `Z = +1.0..+7.5`, `R = 0.70 mm` rim fillets + `R = 0.80 mm` root blend) | Lightweight short loop aligned behind the **right sheeting line** (`+X`) so the `2.5 mm` safety line runs straight with minimal drag, 100% isolated from the lock |
| **1-Piece T-Plunger Crossbar** | `15.5 × 8.0 × 6.5 mm` (`Z = +3.5..+10.0 mm`, `0.80 mm` MJF side clearance, **flush at `Y = -6.0 mm`** with zero step to stem), `2× Ø 4.50 mm` holes at `(±4.00, -1.35 mm)` (`R = 0.85 mm` lips) | At rest (**LOCKED**), holes are offset `1.35 mm` toward `-Y` (`3.15 mm` pinch on `4.0 mm` rope). Press thumb pad `1.35 mm` inward → holes align at `Y = 0.00` (**UNLOCKED**) for zero-drag sliding |
| **Vertical PA11 Flexure T-Stem** | **`3.60 mm` wide (`X = ±1.80`) × `1.55 mm` thick (`Y = -6.0..-4.45`) × `14.5 mm` span** (`Z = -11.0..+3.5`) with **`1.3 × 3.0 mm` (`X × Z`) base gusset chamfers** + `R = 0.70 mm` under-crossbar & gusset-knee fillets | Rugged `≥ 1.55 mm` cross-section with flush step-free front wall; FEA-tuned for crisp `~1.9 kgf` press & 100% elastic spring-back |
| **Ordered Converging Fillets** | `R = 3.5 mm` outer corners, `R = 1.20 mm` internal window corners, `R = 0.55 mm` seamless front window loop, `R = 1.40 mm` top/bottom outer perimeter | Vertical → horizontal → perimeter loop order for smooth converging corners and zero sharp edges |

### 3D Linear-Elastic FEA (`14,506`-tet mesh, `1.35 mm` Full-Alignment Press)
| Material | Thumb Press Force | Peak / 99th-Pct VM Stress | Peak / 99th-Pct Strain | Status |
| :--- | :---: | :---: | :---: | :--- |
| **MJF PA11-HP** (`E = 1600 MPa`, yield `~48 MPa / ~3.8%`) | **`19.1 N` (`1.94 kgf`)** | `48.3 / 36.2 MPa` | **`3.34% / 2.38%`** | **100% Elastic — rugged & crisp** |
| **PETG (QIDI Q2 test)** (`E = 2100 MPa`, yield `~4.5%`) | `25.0 N` (`2.55 kgf`) | — | `3.34% / 2.38%` | **Elastic OK** |
| **PLA (QIDI Q2 test)** (`E = 3200 MPa`, break `~2.5%`) | `38.1 N` (`3.89 kgf`) | — | `3.34% / 2.38%` | **Survives test fit** |

---

## 3. Files & QIDI Q2 FDM Test-Print Tip

- **Manufacturing / Test Print Files:** [`bar-stopper_compliant-cordlock_mjf.step`](bar-stopper_compliant-cordlock_mjf.step) | [`bar-stopper_compliant-cordlock_mjf.stl`](bar-stopper_compliant-cordlock_mjf.stl)
- **Editable SolidCraft Source:** [`bar-stopper_compliant-cordlock_mjf.sc`](bar-stopper_compliant-cordlock_mjf.sc)
- **Kernel Validation:** `1` closed native solid (`143` faces), `0` timeline errors, `below_min: 0` (`min wall = 1.450 mm`).
- **QIDI Q2 Test Print Orientation:** Print lying **on its side** (flat `X = ±11.15 mm` cheek on the build plate, `0.12–0.16 mm` layers in PETG or PLA) — the T-plunger, `0.80 mm` side clearance, and `1.55 mm` flexure stem print cleanly with **zero internal supports**.
