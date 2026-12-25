# `swivel-shaft_v5_17x3x9_slm.step` (Auto-Untwist V5 — Dual `Ø 5.20 mm` Opposing Exit Holes, SLM Ti-6Al-4V)

100% native SolidCraft B-rep redesign of the Variant 4 `swivel-shaft_17x3x9_slm` for **Auto-Untwist V5**, replacing the single lark's-head side slot with **two symmetric opposing `Ø 5.20 mm` radial exit holes (`±X`)** for two separate knotted `4 mm` sheeting legs while keeping the full **`ID 12.50 mm` central bore unobstructed** for a straight `2.5 mm` non-bungee safety line.

## Compatibility (Drop-In with Unchanged V4 Hardware)
- **Ceramic Thrust Bearing:** `51103CE` (`ID 17.00 mm / OD 30.00 mm / H 9.00 mm`) — unchanged.
- **Swivel Housing:** Unchanged V4 SLM Titanium housings (`swivel-housing_4.5x36x17x3x9_slm`, `4.5×42`, `5×45`).
- **Assembly Direction:** Inserts from below (`-Z`) through the `Ø 17.00 mm` bearing ID; all upper geometry stays within `OD 16.80 mm`.

## Key Dimensions & Mass
- **Bounding box:** `24.60 × 24.60 × 28.50 mm` (`X/Y: ±12.30 mm`, `Z: -7.00 to +21.50 mm`)
- **Bottom bearing flange:** `OD 24.60 mm` (`R = 12.30 mm`), `Z = -7.00 to -4.30 mm` (`2.70 mm` thick), `R = 0.60 mm` outer rim fillets, **`R = 0.50 mm`** neck stress-relief fillet (clears `51103CE` `0.6 mm` inner chamfer).
- **Main shaft barrel:** `OD 16.80 mm` (`R = 8.40 mm`, `0.20 mm` diametral slip fit inside `51103CE` `17.0 mm` ID), `Z = -4.30 to +21.50 mm`.
- **Central hollow safety bore:** `ID 12.50 mm` (`R = 6.25 mm`), **`2.15 mm` constant wall thickness** (`> 1.20 mm` SLM Ti minimum), `R = 0.80 mm` smooth entry/exit fillets at `Z = -7.00 mm` and `Z = +21.50 mm`.
- **Dual opposing sheeting-line exit holes (`±X`):**
  - Diameter: **`Ø 5.20 mm`** (`R = 2.60 mm`) centered at **`Z = +14.50 mm`** (`7.50 mm` above the V4 housing top face at `Z = +7.00 mm`).
  - Solid Ti top ring above holes: **`4.40 mm`** (`Z = +17.10 to +21.50 mm`).
  - Rope-friendly fillets: **`R = 0.80 mm`** constant rolling-ball fillets on all 4 hole edges (both inner bore and outer cylinder intersections).
  - **Line routing:** Both `4 mm` Marlow Excel Racing sheeting legs enter the top bore, exit outward through the `+X` and `-X` holes, and terminate in external figure-8 stopper knots seated against the Ti outer wall (tucked inside the V5 MJF PA11-HP swivel cap). Zero plastic in the primary load path.
- **Volume:** `3,373.93 mm³` (`3.37 cm³`)
- **Estimated mass (Ti-6Al-4V, `4.43 g/cm³`):** **`~14.9 g`** *(vs. `~13.9 g` for V4)*

## Verification & Files
- **Editable SolidCraft source:** `swivel-shaft_v5_17x3x9_slm.sc`
- **Manufacturing export:** `swivel-shaft_v5_17x3x9_slm.step`
- **Kernel validation:** Passed strict SMLib validation (`1` closed solid, `18` faces, `35` edges, `0` warnings, `0` errors) and fresh-session STEP round-trip (`0.0000004%` volume delta).
