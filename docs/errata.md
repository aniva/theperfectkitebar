# Errata & Documented Field Incidents

Real-world component failures, wear incidents, and lessons learned during multi-season testing of ThePerfectKiteBar system. Documenting these incidents helps builders inspect critical wear points and avoid preventable failures on the water.

---

## 1. Quick Release Pin-Release Case (`variant_pin_*_case`) — Broken Internal Bungee (`2026-07-28`)

- **Component**: [Quick Release — Pin-Release Case](../hardware/quick_release/README.md#pin-release-case-variant_pin_m4_case--variant_pin_m6_case) (`TPKB v6`)
- **What Happened**: The internal 2.5mm elastic bungee cord snapped during a session on the water. Fortunately, the quick release did not accidentally eject mid-session and the broken bungee was discovered once back on shore—otherwise, an unintended release could have occurred.
- **Root Cause**: The QR bungee cord had been **neglected for 2.5 seasons** without inspection or replacement, allowing UV, saltwater, and cyclic friction against the titanium mechanism to degrade the elastic core.
- **Lesson & Maintenance**:
  - **Regular inspection is mandatory**: Check the QR internal bungee cord regularly for fraying, stiffness, or loss of elasticity.
  - **Proactive replacement**: Replace the ~35 cm 2.5mm elastic bungee cord on a preventative schedule (e.g., every season or after heavy saltwater/UV exposure).

<img src="../images/errata/errata_qr-v6_bungee-wear_2026-07-28.jpg" alt="QR Pin-Release Case broken internal bungee after 2.5 seasons without replacement" width="480">

---

## 2. Harness Slider Rope Snap Mid-Jump & Swivel Cap Damage (`2026-09-13`)

- **Affected Parts**: Harness slider rope (Stealth Bar, third-party hardware) → secondary shock damage to [Swivel Cap](../hardware/swivel/README.md) (`swivel-cap_sls`)
- **What Happened**: The harness sliding rope snapped during a jump (not a direct TPKB bar failure). Because the kite released mid-air under jump load, the sudden shock broke the **SLS Swivel Cap**; the cap was easily replaced while the metal swivel housing, shaft, and ceramic bearing remained intact.
- **Lesson & Maintenance**:
  - Regularly inspect harness slider ropes for abrasion—especially before jumping sessions.
  - Keep a spare printed **Swivel Cap** (`swivel-cap_sls`) in your spares kit. Replacing it requires partial disassembly and is best done at home with minimal tools (mainly an awl): undo the trim knob knot, unthread the sheeting line from the cleat base, slide off the bar, and swap the cap. *(If the **Swivel Cap Retainer** is also damaged, you must remove the sheeting line from the swivel itself to install a new retainer.)*

<img src="../images/errata/errata_harness-slider_rope-snap_2026-09-13.jpg" alt="Snapped harness slider rope after mid-jump failure" width="540">

---

## 3. Cleat Base Fracture — Overpowered Surfboard Session (`2026-10-06`)

- **Component**: [Trim — Cleat Base](../hardware/trim/README.md) (`cleat-base_4`)
- **What Happened**: The cleat base fractured during an overpowered kitesurfing session on a surfboard. *(Reminder: **ThePerfectKiteBar is specifically designed and targeted for kite-foiling**, where line and trim loads are typically lower than overpowered surfboard or twintip riding.)*
- **Root Cause**: Material/process choice—this failed part was printed in **SLS** (`3201PA-F`), whereas **MJF (`PA12-HP` or `PA11-HP`)** is the preferred and specified process for the cleat base due to stronger, more uniform mechanical properties.
- **Resolution & Monitoring**: Replacing the cleat base with an **MJF** print and continuing to monitor whether the cleat base geometry needs additional structural reinforcement.

<img src="../images/errata/errata_cleat-base_sls-break_2026-10-06.jpg" alt="Broken SLS cleat base from overpowered surfboard session" width="520">

---

## 4. Safety Stopper (`variant_plug`) Failure

- **Component**: [Trim — Safety Stopper — Plug (`variant_plug`, 1.4mm front line)](../hardware/trim/sheeting_rope_4mm/front_line_1.4mm/safety_stopper/variant_plug/README.md) (`line_stopper_14_mjf`)
- **What Happened**: Field testing of this safety stopper design was **not successful**—the stopper failed on the line during testing.
- **Recommendation & Next Steps**: **Avoid building or using `variant_plug` (1.4mm)** until a revised version is available. Contributors are welcome to iterate on the design.

<img src="../images/errata/errata_safety-stopper_v3_failed.jpg" alt="Failed safety stopper plug on front line" width="460">
