# ThePerfectKiteBar (TPKB)

An open-hardware **DIY kite control bar system** optimized for **kite-foiling**, built for riders who want lightweight performance, parametric customization, and full field serviceability.

<table>
  <tr>
    <td align="center" width="50%">
      <img src="images/gallery/tpkb_two-bars_grass.jpg" alt="Two assembled TPKB bars on grass" width="440"><br>
      <sub>Two assembled TPKB bars (carbon tube, grips, swivels &amp; lines)</sub>
    </td>
    <td align="center" width="50%">
      <img src="images/gallery/tpkb_bar_tile_qr-v6.jpg" alt="Assembled TPKB bar with white QR v6 case and swivel" width="440"><br>
      <sub>Complete bar with Variant 6 Quick Release &amp; ceramic swivel</sub>
    </td>
  </tr>
</table>

<table>
  <tr>
    <td align="center" width="50%">
      <img src="images/tpkb_explosion_kiteloop.webp" alt="TPKB Part 1: Off-center SLS nylon clamp 3D exploded assembly and kiteloop animation" width="440"><br>
      <sub><b>Part 1 — Variant 7 (Off-Center SLS Nylon Clamp):</b> Ultralight continuous carbon tube + ceramic swivel untwist</sub>
    </td>
    <td align="center" width="50%">
      <img src="images/tpkb_part2_explosion_kiteloop.webp" alt="TPKB Part 2: Inline SLM titanium hub 3D exploded assembly and kiteloop animation" width="440"><br>
      <sub><b>Part 2 — Variant 8 (Inline SLM Titanium Hub):</b> Classic center-hole titanium joiner + split tubes &amp; ceramic swivel</sub>
    </td>
  </tr>
  <tr>
    <td align="center" colspan="2">
      <img src="images/tpkb_part3_explosion_kiteloop.webp" alt="TPKB Part 3: Variant 4 V-splitter with Insta360 X5 mount 3D exploded assembly and kiteloop animation" width="460"><br>
      <sub><b>Part 3 — Variant 4 (V-Splitter + Insta360 X5 Mount):</b> Integrated no-tangle MJF camera cage, clean safety routing &amp; ceramic swivel</sub>
    </td>
  </tr>
</table>

Development began in **2023**, driven by the lack of suitable off-the-shelf bars—most commercial options were too expensive, overly complex, unnecessarily heavy, or built around identical generic designs across brands. The first functional version of TPKB was **tested in Spring 2024**, followed by continuous refinements driven by real-world water and snow sessions.

### Design Priorities & Scope
- **Minimal weight** without compromising structural strength
- **Full field-serviceability** and easy spare-part replacement using common hand tools
- **Low-cost, accessible manufacturing** via on-demand 3D printing services (SLS, MJF, SLM) and laser cutting
- **Parametric flexibility** in Shapr3D, allowing adaptation to different carbon tube diameters, rope sizes, bearings, and materials
- **All-climate ergonomics**, featuring glove-friendly operation in freezing conditions (5°C and below) alongside corrosion-resistant reliability in tropical saltwater

### TPKB in Action

<table>
  <tr>
    <td align="center" width="58%">
      <img src="images/gallery/tpkb_jump_blue-kite_trees.jpg" alt="Kite-foiler boosting above shoreline trees with TPKB" width="460"><br>
      <sub>Boosting above the shoreline trees on TPKB</sub>
    </td>
    <td align="center" width="42%">
      <img src="images/gallery/tpkb_surfr_10-2m_boost.jpg" alt="Surfr jump stats 10.2m jump with TPKB" width="260"><br>
      <sub>Surfr log: <b>10.2 m</b> jump / <b>5.5 s</b> airtime</sub>
    </td>
  </tr>
</table>

👉 See more riding, close-up bar control, and winter session photos in **[TPKB in Action — Field Gallery](docs/in_action.md)**, or watch builds, splicing demos, and sessions in the **[YouTube Playlist — ThePerfectKiteBar (TPKB)](https://www.youtube.com/playlist?list=PLNTHopnIpcJU)**.

### Indicative Total Material Pricing

Based on the [Bill of Materials (BOM)](docs/bom.md) *(prices are indicative and fluctuate with supplier quotes, FX rates, and local taxes)*:

| Build Scope | CAD | USD (~0.70) | EUR (~0.64) | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **Bar, Swivel, QR & Control Ropes** *(excl. flying lines)* | **~$274 CAD** | **~$192 USD** | **~$175 EUR** | Materials only (3D prints, Ti laser cuts, carbon tube, hardware, Dyneema control lines & cleat) |
| **With Assumed Shipping** | **~$358 CAD** | **~$251 USD** | **~$229 EUR** | Assumes ~$21 CAD (JLC3DP) + ~$27 CAD (SendCutSend) + ~$35 CAD combined (Fogh Marine / AliExpress / Amazon) |
| **Full Bar + New ~20m 4-Line Set** | **~$443 CAD** | **~$310 USD** | **~$284 EUR** | Adds ~$85 CAD for ~80 m total flying line (2×20m front/center + 2×20m steering), plus ~$22 CAD for 3D-printed drilling jigs on a first build |

### What's New (Hardware Highlights)

- **Experimental — 3-Hole 120° Single-Jig Redesign (22mm OD):** New self-contained **[`experimental/`](experimental/README.md)** redesign unifying the center piece, bar ends, 200mm tubes, and FDM/SLM triangular drill jigs on one 3-hole `120°` M2 pattern — **[Live 3D STEP Assembly Viewer](https://aniva.github.io/theperfectkitebar/experimental/viewer.html)**.
- **V-Splitter Variant 4 (Insta360 X5 Mount):** Integrated, no-tangle **[Insta360 X5 Line-Mount V-Splitter](hardware/trim/README.md#variant-4--integrated-insta360-x5-mount-in-action)** (4mm / 1.7mm, bolt-clamped, MJF) — field-tested ([Test Flight Video](https://youtu.be/Sfsh_cYUHtU)).
- **Bar Center Piece Variant 8 (22mm OD):** New inline **[SLM Titanium Center-Hole Hub](hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md#variant-8-inline-slm-titanium-center-hole-hub)** for split carbon tubes — now field-validated.
- **Quick Release Variant 5 & 6:** **[Pin-release QR mechanism](hardware/quick_release/README.md)** fully validated in multi-season field testing, with `.dxf` laser-cutting exports for all titanium parts.
- **8mm V-Splitter & Material Updates:** Updated **[8mm V-Splitter Variant 3](hardware/trim/README.md)** CAD exports and recommended **3301PA / PA11-HP** print materials ([Materials Guide](docs/materials.md)).
- **36mm Swivel & DIY Tools:** Added compact **[36mm Swivel Housing](hardware/swivel/README.md)** and **[2mm Drilling Jig & Presser Foot](hardware/tools/README.md)**.

👉 See the **[Full Hardware Changelog](docs/changelog.md)** for the complete timeline.

---

## License and Project Management

Design files and documentation are shared under [CC BY-NC 4.0](LICENSE.md), which requires attribution and restricts commercial use.

See [Contributing](CONTRIBUTING.md) for the change workflow and local checks, [Validation Status](docs/validation.md) for recorded testing status, and [Errata & Field Incidents](docs/errata.md) for documented wear/failure cases and maintenance lessons.

---

## Project Structure & Navigation

Hardware components are organized under `/hardware/`, where the folder hierarchy encodes key design constraints (tube diameter, bearing type, rope diameter, and design variant). Each component directory contains its own `README.md` covering part function, bills of materials, 3D printing specifications, assembly notes, and previews:

- **[Bar](hardware/bar/README.md)** (`/hardware/bar/`) — Main carbon tube tracks (OD 22mm and OD 24mm), bar ends, and center pieces (off-center SLS nylon clamp and [inline SLM titanium hub](hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md))
- **[Swivel](hardware/swivel/README.md)** (`/hardware/swivel/`) — Ceramic-bearing below-the-bar swivel for untwisting front lines
- **[Quick Release](hardware/quick_release/README.md)** (`/hardware/quick_release/`) — Compact, glove-friendly safety release mechanism
- **[Trim](hardware/trim/README.md)** (`/hardware/trim/`) — Depower trim cleat base, line stoppers, and V-splitters
- **[Tools](hardware/tools/README.md)** (`/hardware/tools/`) — Custom drilling jigs and sewing machine presser feet for assembly

**Materials, Assembly and Rigging Guides:**
- **[3D Print Material Selection Guide](docs/materials.md)** — SLS, MJF, SLM, and laser-cutting material recommendations, properties, and supplier notes
- **[Bar Assembly Instructions (22mm OD / 1.4mm Front Lines)](docs/assembly.md)** — Step-by-step build guide with process diagram, photos, and splicing walkthrough (synced from [Google Docs](https://docs.google.com/document/d/1mFv-3MVZ9bfA_YNBnJhy6OIoATGm-fL1KS-PPIM8Wjk/edit))
- **[Bill of Materials (BOM) & Indicative Pricing](docs/bom.md)** — Complete parts list, shop links, and indicative CAD cost breakdown (converted from [Google Sheets](https://docs.google.com/spreadsheets/d/15svGl55uW-zn0Cu85LUUS8AEBrIOmSCQ9AK3Igcy-KY/edit?usp=drivesdk))
- **[Rope Splicing & Cutting Dimensions Guide](docs/rope_dimensions.md)** — Line routing physics, splicing formulas, and build procedure
- **[Interactive Splicing & Sizing Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html)** — Unified web calculator for sheeting lines, safety line, leaders, and pigtails
- **[Community & Custom Bars](docs/community_builds.md)** — Showcase of bars built by riders and custom builds for the community
- **[TPKB in Action — Field Gallery](docs/in_action.md)** — On-water, foil-jumping, snowkite, and close-up control photos

### Community & Build Support (WhatsApp Group)

<table>
  <tr>
    <td align="center" width="110">
      <a href="https://chat.whatsapp.com/LBSTs0Ul6fH6nf8pjG5R2o">
        <img src="images/whatsapp_logo.png" alt="WhatsApp Group" width="76">
      </a>
    </td>
    <td>
      <strong>Join the TPKB Builders WhatsApp Group</strong><br>
      Questions about 3D printing, splicing, hardware sourcing, or bar assembly? Join other builders and contributors:<br>
      👉 <a href="https://chat.whatsapp.com/LBSTs0Ul6fH6nf8pjG5R2o"><strong>Join TPKB Builders WhatsApp Group</strong></a>
    </td>
    <td align="center" width="160">
      <a href="https://chat.whatsapp.com/LBSTs0Ul6fH6nf8pjG5R2o">
        <img src="images/whatsapp_group_qr.png" alt="Scan to join WhatsApp group" width="130">
      </a><br>
      <sub>Scan to join</sub>
    </td>
  </tr>
</table>

---

## Design Philosophy: Variant vs Version

| Term    | Meaning                                                             | How it's handled                       |
| ------- | ------------------------------------------------------------------- | -------------------------------------- |
| Variant | Different design direction or conceptual approach                   | Separate folder or filename indication |
| Version | Evolution of the same variant (small changes, tweaks, improvements) | Managed via Git version control        |

**Example Filename Breakdown:**

```text
bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn_hex_nut/bar-end_24-22_sls.*
```

- `bar` folder = part of the bar (vs QR etc.)
- `carbon_tube_od24_id22mm` = must use carbon tube with these OD/ID dimensions
- `leader_line_3mm` = must use 3mm leader (steering) lines
- `variant` = 7
- `version` = _git commit id_

> For the full old → new folder mapping (`variant_N` → descriptive slugs) and agent naming rules, see **[Variant Naming Migration](docs/naming_migration.md)**.
