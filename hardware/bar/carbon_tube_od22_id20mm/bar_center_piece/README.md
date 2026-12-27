# Central Piece for 22mm Carbon Tube (OD 22mm / ID 20mm)

This directory contains the design files and specifications for the **Central Piece** of ThePerfectKiteBar system, specifically designed to fit a **22mm outer diameter** carbon tube.

---

## Design Overview

The central piece guides the sheeting and safety lines through the center of the control bar. Two distinct design architectures are available depending on your build preference:

1. **Variant 7 (Off-Center Plastic Clamp — Ultralight & Easy Assembly)**: An off-center, snap-on guide 3D printed in **SLS PA12 Nylon**. It clamps directly over a single continuous carbon tube without requiring a central cutout, delivering an ultra-lightweight build and fast, straightforward assembly.
2. **Variant 8 (Inline Titanium Center-Hole Hub — Mainstream Split-Tube Design)**: A classic inline center-hole architecture where the central core is 3D printed in **Titanium via SLM** (available through the same JLC3DP service). Two separate carbon tube segments slide over each end of the titanium hub and bolt into place to form the required bar length.

---

## Variant 7 (Off-Center SLS Nylon Clamp)

**Variant 7** focuses on ultralight minimalism, smooth control line travel, and quick installation over a one-piece carbon bar. It is available in two versions based on the securing bolt size:

| Version | Securing Bolt | Description | Image Preview |
|---------|---------------|-------------|---------------|
| **2.5mm Bolt** | M2.5 x 12mm | Most compact, lightweight profile. Recommended for short or joystick-style bars. | <img src="variant_offcenter_clamp/bar-center-piece_22_m2.5x12_sls.png" width="30%"> |
| **3mm Bolt** | M3 x 12mm | Slightly bulkier but highly robust version for maximum durability under heavy load. | <img src="variant_offcenter_clamp/bar-center-piece_22_m3x12_sls.png" width="30%"> |

Choose the version that fits your priority: **lightweight minimalism (2.5mm)** or **maximum durability (3mm)**.

---

## Variant 8 (Inline SLM Titanium Center-Hole Hub)

Unlike the off-center plastic clamp of Variant 7, [`Variant 8`](variant_inline_hub) follows a mainstream inline center-hole kite bar layout. The central structural joiner is 3D printed in **Titanium (SLM)** (orderable from the same JLC3DP print shop) with a smooth, low-friction center aperture for the sheeting and safety lines.

To build the bar to your target length, two **OD 22mm / ID 20mm** carbon fiber tubes slide onto the opposing sleeve ends of the titanium centerpiece and are bolted securely through the integrated recessed hex-nut pockets.

> **Hardware & Drilling Note:** Variant 8 uses the exact same bolt pattern as the [Bar Ends](../bar_end/README.md), meaning it is assembled using the same **2mm countersunk bolts and nuts** and the same **[2mm Bolt Drilling Jig](../../../tools/README.md)**. Because the two carbon tubes must be drilled at both their inner ends (for the center piece) and outer ends (for the bar ends), assembling a bar with Variant 8 requires **twice as much drilling** as a Variant 7 bar (see the [Assembly Guide](../../../../docs/assembly.md)).

<img src="variant_inline_hub/bar-center-piece_22-20_slm.png" width="55%">

<p>
  <img src="../../../../images/tpkb_part2_explosion_kiteloop.webp" alt="Variant 8 Inline SLM Titanium Hub 3D Exploded Assembly and Kiteloop" width="760"><br>
  <sub><b>3D Assembly &amp; Function Preview (Variant 8):</b> Split carbon tubes, 8x M2 center bolts, inline titanium center-hole routing, and ceramic swivel untwist</sub>
</p>

### Installed on Assembled Bar (Titanium SLM)

> **Polishing Note:** Straight out of the SLM printer, the titanium part has a rough, matte finish and does **not** look this polished—the images below show the result after user polishing. Polishing the exterior is optional for visual appeal, **but polishing the inside of the center hole is mandatory** to reduce friction and wear on the sheeting line (inside its chafe sleeve). See the step-by-step rotary tool & diamond-paste polishing procedure in the **[Assembly Guide](../../../../docs/assembly.md#variant-8--slm-titanium-central-piece)**.

<table>
  <tr>
    <td><img src="variant_inline_hub/bar-center-piece_22-20_slm_installed_01.jpeg" alt="Variant 8 Titanium Hub Installed Side 1" width="320"></td>
    <td><img src="variant_inline_hub/bar-center-piece_22-20_slm_installed_02.jpeg" alt="Variant 8 Titanium Hub Installed Side 2" width="320"></td>
  </tr>
  <tr>
    <td><img src="variant_inline_hub/bar-center-piece_22-20_slm_slot_03.jpeg" alt="Variant 8 Titanium Hub Center Slot" width="320"></td>
    <td><img src="variant_inline_hub/bar_22-20_v8_leaders-assembly_01.jpg" alt="Variant 8 Assembled Bar with Leader Lines" width="320"></td>
  </tr>
  <tr>
    <td colspan="2" align="center"><img src="variant_inline_hub/bar-center-piece_22-20_slm_slot_04.jpg" alt="Variant 8 Polished Titanium Center Slot with Sheeting and Safety Lines" width="480"></td>
  </tr>
</table>

---

## Specifications

| Parameter | Variant 7 (Off-Center Clamp) | Variant 8 (Inline Center-Hole Hub) |
|-----------|------------------------------|------------------------------------|
| **Carbon Tube Compatibility** | Single continuous tube (OD 22mm / ID 20mm) | Two split tube halves (OD 22mm / ID 20mm) |
| **Manufacturing Technology** | **SLS** (Selective Laser Sintering) | **SLM** (Selective Laser Melting) |
| **Material** | **PA12 Nylon** | **Titanium (TC4 / Ti-6Al-4V)** (via JLC3DP) |
| **Mounting Style** | Snap-on clamp with single M2.5 or M3 bolt | Dual internal sleeves bolted to each carbon tube |
| **Model Files** | [`variant_offcenter_clamp`](variant_offcenter_clamp) (`.step`, `.stl`, `.shapr`) | [`variant_inline_hub`](variant_inline_hub) (`.step`, `.stl`, `.3mf`, `.shapr`) |

---

## Assembly & Installation (Summary)

Installation differs completely between the two center piece architectures:

- **Variant 7 (Plastic Snap-On Clamp — Single Continuous Tube):** Snaps directly over an uncut 22mm carbon tube and locks with a single M2.5 or M3 bolt—can be replaced without removing bar ends or grips. See [Assembly Guide — Variant 7 Replacement](../../../../docs/assembly.md#variant-7--replacing--installing-the-snap-on-clamp).
- **Variant 8 (SLM Titanium Hub — Two Split Tubes):** Joins two cut 22mm tube halves (`Target Width − 9 cm` total tube length) using 2mm countersunk bolts and the 2mm drilling jig, after polishing the inside center hole. See [Assembly Guide — Variant 8 & Polishing](../../../../docs/assembly.md#variant-8--slm-titanium-central-piece).
