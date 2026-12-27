# Bar Component

The **Bar** is the core structural element of ThePerfectKiteBar system. It consists of a carbon fiber tube, two protective **Bar Ends** (which secure the steering/leader lines), and a **Central Piece** (which routes the sheeting and safety lines).

To accommodate different weight and durability requirements, we support two separate sizing tracks based on the carbon tube dimensions:
1. **OD 22mm / ID 20mm Track**: Optimized for lighter weight, smaller hands, and compact/joystick bars.
2. **OD 24mm / ID 22mm Track**: The standard, highly robust profile suitable for all-round conditions.

---

## 1. Bar Ends

The Bar Ends insert 100mm inside the carbon tube to reinforce it against bending stress, channel the steering lines, and provide a secure winding surface.

| Carbon Tube Size | Leader Line | `variant_j_horn` (Standard Sweep) | `variant_j_horn_hex_nut` (Contoured / Hex Nut) | Subfolder |
|------------------|-------------|----------------------------|----------------------------|-----------|
| **OD 22mm / ID 20mm** | 2.5mm max | <img src="carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn/bar-end_22-20_sls.png" width="80px"> | <img src="carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.png" width="80px"> | [`22mm Bar Ends`](carbon_tube_od22_id20mm/bar_end) |
| **OD 24mm / ID 22mm** | 3.0mm max | <img src="carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn/bar-end_24-22_sls.png" width="80px"> | <img src="carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn_hex_nut/bar-end_24-22_sls.png" width="80px"> | [`24mm Bar Ends`](carbon_tube_od24_id22mm/bar_end) |

---

## 2. Center Pieces

The Central Piece provides the low-friction entry/exit guide for the sheeting and safety lines at the middle of the bar. Two design approaches are available:

### Off-Center SLS Nylon Clamp (`variant_offcenter_clamp`)

**Off-Center SLS Nylon Clamp** (`variant_offcenter_clamp`) is an off-center plastic piece (**SLS PA12 Nylon**) that snaps directly over a single continuous carbon tube. This keeps the tube completely uncut in the middle, resulting in an ultra-lightweight construction and rapid, straightforward assembly. It comes in two versions based on the securing bolt diameter:

* **2.5mm Bolt version**: Offers a smaller center-recess footprint and maximum weight saving.
* **3mm Bolt version**: Provides a larger, heavier-duty connection for maximum strength.

| Carbon Tube Size | 2.5mm Bolt Version (Compact) | 3mm Bolt Version (Robust) | Subfolder |
|------------------|-----------------------------|---------------------------|-----------|
| **OD 22mm / ID 20mm** | <img src="carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m2.5x12_sls.png" width="80px"> | <img src="carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m3x12_sls.png" width="80px"> | [`22mm Center Piece`](carbon_tube_od22_id20mm/bar_center_piece) |
| **OD 24mm / ID 22mm** | <img src="carbon_tube_od24_id22mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_24_m2.5x14_sls.png" width="80px"> | <img src="carbon_tube_od24_id22mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_24_m3x14_sls.png" width="80px"> | [`24mm Center Piece`](carbon_tube_od24_id22mm/bar_center_piece) |

### Inline SLM Titanium Center-Hole Hub (`variant_inline_hub`)

Unlike the off-center plastic clamp of `variant_offcenter_clamp`, **[Inline SLM Titanium Center-Hole Hub](carbon_tube_od22_id20mm/bar_center_piece/README.md#inline-slm-titanium-center-hole-hub)** ([CAD files](carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub)) uses a mainstream inline center-hole kite bar layout. The central hub is 3D printed in **Titanium via SLM** (available through the same JLC3DP print shop) and features a smooth central aperture for the sheeting and safety lines. Two **OD 22mm / ID 20mm** carbon tube segments slide over each end of the titanium insert and bolt in place to achieve the desired overall bar length.

> **Polishing & Hardware Note:** See the **[22mm Center Piece README](carbon_tube_od22_id20mm/bar_center_piece/README.md#installed-on-assembled-bar-titanium-slm)** for installed photos and the mandatory inside-hole polishing guide. The inline hub (`variant_inline_hub`) shares the exact same bolt pattern as the Bar Ends, allowing assembly with the same **2mm countersunk bolts and nuts** and the same **[2mm Bolt Drilling Jig](../tools/README.md)**. Because drilling is required on both carbon tubes where they attach to the center piece (in addition to the bar ends), assembling a bar with the `variant_inline_hub` center piece requires **twice as much drilling** as a `variant_offcenter_clamp` bar (see the [Assembly Guide](../../docs/assembly.md)).

<img src="carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub/bar-center-piece_22-20_slm.png" width="300px">

---

## Materials & Sourcing

1. **Carbon Tube**:
   - Buy a pull-wound or roll-wrapped carbon fiber tube (3K gloss or matte) with your choice of track dimensions:
     - 22mm outer diameter / 20mm inner diameter (wall thickness 1mm)
     - 24mm outer diameter / 22mm inner diameter (wall thickness 1mm)
   - Cut to your preferred bar length (usually between 45cm and 55cm).
2. **3D Printing**:
   - **Technology**: Selective Laser Sintering (**SLS**) is highly recommended.
   - **Material**: **PA12 Nylon** (unpolished or polished). Avoid SLA or standard FDM PLA/PETG as they lack the impact resistance and flexibility needed for high-load kite control systems.
3. **Hardware**:
   - For 22mm Central Piece: M2.5 or M3 socket head bolt (length 12mm)
   - For 24mm Central Piece: M2.5 or M3 socket head bolt (length 14mm)
   - Glue for Bar Ends: Marine grade epoxy (e.g., West System) or flexible polyurethane adhesive (e.g., 3M 5200).

---

## Native Shapr3D Design Files

The following `.shapr` files are the editable source models created in Shapr3D. Each file includes full parametric definitions—sketches, constraints, and feature history—so you can open and modify them directly in Shapr3D (iOS/iPadOS/macOS).

<!-- BEGIN_SHAPR_TABLE -->
<!-- Auto-generated Shapr3D download table. Do not edit manually. -->
| File | MD5 | Last Modified | Download URL |
|------|-----|---------------|--------------|
| `bar-center-piece_22-20_slm.shapr` | `1c611c87ed7504e121b9893638499c22` | 2026-12-27 17:10:06 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub/bar-center-piece_22-20_slm.shapr) |
| `bar-center-piece_22_m2.5x12_sls.shapr` | `dbb2e7d7f3a93d92e606cccd7b349d44` | 2026-12-27 17:10:08 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m2.5x12_sls.shapr) |
| `bar-center-piece_22_m3x12_sls.shapr` | `90e041ad71556d7bbd5cdc6f9af44f42` | 2026-12-27 17:10:10 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m3x12_sls.shapr) |
| `bar-end_22-20_sls.shapr` | `1b0e33c67c1ef51686e6ca508431f07c` | 2026-12-27 17:10:12 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn/bar-end_22-20_sls.shapr) |
| `bar-end_22-20_sls.shapr` | `8385ef305bdfa2b8d48de34e286412dc` | 2026-12-27 17:10:13 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.shapr) |
| `bar-center-piece_24_m2.5x14_sls.shapr` | `3e2a95272948cef865253b36069fbe39` | 2026-12-27 17:10:15 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od24_id22mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_24_m2.5x14_sls.shapr) |
| `bar-center-piece_24_m3x14_sls.shapr` | `8e1177d5e58f46734cf1eaa8ca534c95` | 2026-12-27 17:10:17 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od24_id22mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_24_m3x14_sls.shapr) |
| `bar-end_24-22_sls.shapr` | `fcee6fbcd4184e35ccb0ba590740c003` | 2026-12-27 17:10:19 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn/bar-end_24-22_sls.shapr) |
| `bar-end_24-22_sls.shapr` | `7ca763e76f91d14a8032e5b38f5cebf3` | 2026-12-27 17:10:21 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn_hex_nut/bar-end_24-22_sls.shapr) |
<!-- END_SHAPR_TABLE -->
