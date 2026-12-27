# Seatbelt-Style Click-In Chicken Loop QR (Experimental Prototype)

> **Status:** Concept / Pre-CAD prototype — **not yet load-tested or field-validated**. Do not ride until hanging-bodyweight release and sand/water flush tests pass.

A compact **click-in chicken loop quick release** with an integrated `51103CE` swivel (unspin), designed for riders who prefer attaching directly to a **standard harness spreader-bar metal hook** instead of a sliding rope.

## Interactive Prototype Schematic
- **[Open Interactive Prototype Diagram (`docs/seatbelt_cl_prototype.html`)](https://aniva.github.io/theperfectkitebar/docs/seatbelt_cl_prototype.html)** — toggle between **Locked / Riding** and **Push-Away Released** states to inspect the load path and latch kinematics.

## Design Choices
- **Release motion:** Standard **push-away cuff** (push up / away from body) for ISO kite muscle memory.
- **Hook interface:** Short stiffened **PU-tube chicken loop** (`4mm SK78` Dyneema core inside `8–10mm` OD PU tube) to absorb side-loads when slack and protect the harness hook. Add a flexible chicken stick finger if desired.
- **Load path (100% metal):** Harness hook → Ti Gr5 tongue → Ti Gr5 pivoting latch & frame → existing Ti swivel (`51103CE` ceramic bearing) → sheeting line.
- **Housing / cuff:** **MJF PA11-HP Nylon** (preferred over PA12 for cold-water ductility) — strictly non-structural, with `1.0–1.5 mm` radial sand clearances and open drain/flush ports.
- **Return spring:** Replaceable `2.5mm` elastic shock cord (Paracord Planet) or `316 SS` coil spring.

## Manufacturing Split (Cost & Friction Optimization)
| Part | Material & Process | Why |
| :--- | :--- | :--- |
| **Tongue / Insert** *(new)* | **Grade 5 Titanium** (`.125"` or `.187"`, SendCutSend laser cut) | Smoother sliding faces, wrought strength, and lower cost than SLM Ti for flat plates |
| **Pivoting Latch / Sear + Inner Frame** *(new)* | **Grade 5 Titanium** (`.187"`, SendCutSend laser cut) | Low release angle for low-force release under full load (`< 10 daN` target) |
| **Push-Away Cuff** *(new)* | **MJF PA11-HP Nylon** (JLC3DP, Dyed Black) | Ergonomic, impact-resistant in cold water, generous flush ports |
| **Swivel Housing, Shaft & Cap** *(reused)* | Existing [Standard Swivel (`variant_standard`)](../../swivel/README.md) (`51103CE` + Ti TC4/316L + MJF cap) | Zero duplicated CAD; integrates unspin directly on top of the buckle |
| **Safety Leash Ring** *(reused)* | `leash_ring_scs_v1` (Grade 5 Ti `.125"`) | Mounted below swivel shaft / above cuff |
| **Pivot Bolts & Nuts** *(reused)* | `M4` / `M2.5` `316 SS` | Standard McMaster-Carr fasteners |
| **Chicken Loop** *(new)* | `4mm SK78` Dyneema core + stiff PU tube (`~55–65 mm` inside span) | Field-replaceable in 2 minutes; absorbs side-loads |

## Target Stack Dimensions
- **Swivel top → hook seat:** `~110–130 mm` overall
- **Click-in QR body:** `~45–55 mm`
- **PU-tube chicken loop inner span:** `~55–65 mm`
- **Sand clearance inside MJF cuff:** `1.0–1.5 mm` radial + open bottom/side drain slots

## Prototype & Validation Roadmap
1. **Phase 1 — SLA/SLS Mockup (`~$15–$20 USD`):** Print full assembly including tongue & latch in resin/PA12 to verify gloved push-away feel, click-in snap, and flush paths.
2. **Phase 2 — Bench Load & Release Test (`~$30–$45 USD`):** Order laser-cut Ti Gr5 tongue/latch (SendCutSend) + MJF PA11 cuff (JLC3DP). Test clean one-handed push-away release while **hanging full bodyweight (`~80–100 kg`)**, then repeat after wet sand pour + rinse.
3. **Phase 3 — Field Validation:** Document in `docs/validation.md` only after bench tests pass and multiple water sessions complete cleanly.
