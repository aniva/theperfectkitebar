# ThePerfectKiteBar — Complete Bar Assembly Instructions (22mm OD / 1.4mm Front Lines)

> **Source Document:** Synced from the [TPKB Assembly Instructions Google Doc](https://docs.google.com/document/d/1mFv-3MVZ9bfA_YNBnJhy6OIoATGm-fL1KS-PPIM8Wjk/edit) using `scripts/sync_assembly_doc.py`.
> For dynamic rope cutting & splicing calculations, see the [Rope Splicing & Cutting Dimensions Guide](rope_dimensions.md) and the [Interactive Splicing & Sizing Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html).

---

**ThePerfecKiteBar**

GitHub: [https://github.com/aniva/theperfectkitebar](https://github.com/aniva/theperfectkitebar)

Last Updated: Nov 19, 2025

# Overview

Instructions on how to build a complete ThePerfectKiteBar (TPKB) with a carbon tube of **22mm outer diameter and 20mm inner diameter.**

## Build Process Overview

```mermaid
flowchart TD
    subgraph P1["1. Plan & Order"]
        A["Choose Variant & Specs<br/>(22/24mm tube, V7 vs V8, width, line sizes)"] --> B["Calculate Rope Lengths<br/>(Rope Calculator)"]
        B --> C1["Order 3D Prints (JLC3DP)<br/>SLS + MJF + SLM + 2mm Drilling Jig"]
        B --> C2["Order Hardware (AliExpress / Amazon)<br/>Carbon tube, bolts/nuts, O-rings, bearing, QR pin, grip, bungee"]
        B --> C3["Order Laser-Cut Titanium (SendCutSend.com)<br/>QR shackle & claw (e.g. m4_for_m6 QR)"]
        B --> C4["Order Ropes & Rigging (Fogh Marine)<br/>4mm & 2.5mm SK78, 2.5mm Braid, chafe sleeve, cleat, twine, flying lines"]
        B --> C5["Gather Tools<br/>2mm drill, splicing fid/wire, sewing kit, heat gun, polishing tools"]
    end

    subgraph P2["2. Receive & Prep"]
        C1 & C2 & C3 & C4 & C5 --> D["Receive & Inspect Parts<br/>Test-fit bearing, tube, print materials"]
        D --> E{"`variant_inline_hub` SLM<br/>Titanium Hub?"}
        E -- Yes --> F["Cut Tube in 2 Halves (Ends +5cm, V8 +40mm)<br/>Polish Inside Center Hole (Mandatory)<br/>Drill inner & outer ends w/ 2mm jig"]
        E -- No (`variant_offcenter_clamp`) --> G["Cut Single Tube (Ends +5cm)<br/>Drill outer ends w/ 2mm jig"]
    end

    subgraph P3["3. Build & Rigging"]
        F & G --> H["Splice & Stitch Leader Lines<br/>Seat in bar ends + add adjustment rings"]
        H --> I["Assemble Bar, Center Piece & Grips<br/>Bolt bar ends, slide & heat-shrink grips"]
        I --> J["Splice Power Line & Chafe Sleeve<br/>Assemble Ceramic Swivel & Cap"]
        J --> K["Splice Safety Line + Ring<br/>Thread both through bar center hole"]
        K --> L["Install Trim System (~60cm throw)<br/>Cleat base, stopper, micro cleat, V-splitter"]
        L --> M["Assemble Quick Release (QR)<br/>Case, wheel, bungee, release pin, Ti shackle & claw"]
        M --> N["Make & Attach Flying Lines + Pigtails<br/>Connect to leaders & V-splitter"]
    end

    subgraph P4["4. Trim & Test"]
        N --> O["Land Line Check & Trim<br/>Anchor 4 lines, full power, equalize lengths"]
        O --> P["Dry-Test QR Release Under Tension"]
        P --> Q["Fly!"]
    end
```

| Phase | Step | Reference |
| :--- | :--- | :--- |
| **1. Plan & Order** | Choose variant & inspect builds | [Community Builds](community_builds.md) · [Hardware Overview](../README.md#project-structure--navigation) |
| **1. Plan & Order** | Review full BOM & indicative pricing | [Bill of Materials (BOM)](bom.md) |
| **1. Plan & Order** | Calculate exact rope cut lengths | [Interactive Rope Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html) · [Rope Dimensions](rope_dimensions.md) |
| **1. Plan & Order** | Order 3D prints + drilling jig | [3D Print Material Guide](materials.md) · [JLC3DP Annex](#annex---jlc3dp) · [Tools](../hardware/tools/README.md) |
| **1. Plan & Order** | Order SendCutSend Ti parts | [SendCutSend Annex](#annex---sendcutsend) |
| **1. Plan & Order** | Order AliExpress / Amazon & Fogh Marine | [AliExpress Annex](#annex---aliexpress) · [Fogh Marine Annex](#annex---fogmarine) |
| **2. Prep** | Cut tubes & polish `variant_inline_hub` SLM hub | [Inline Titanium Hub Section](#inline-slm-titanium-central-piece) · [Inline Titanium Hub Hardware Page](../hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md#installed-on-assembled-bar-titanium-slm) |
| **3. Build** | Bar, leaders, swivel, QR & trim | [Bar & Grip](#final-assembly-with-grip) · [QR](#qr-assembly-instructions) · [Swivel & Lines](#assembly) · [Trim](#trim-assembly-instructions) |
| **4. Trim & Test** | Final 4-line equalization & field check | [Final Line Check & Trimming](#final-line-check--trimming) |

## Bar assembly instructions

### Tube OD22mm — Off-Center Clamp (`variant_offcenter_clamp`)

![Assembly step 1](../images/assembly/step_01.jpg)

## Parts

List of parts to 3D print, we recommend using [https://jlc3dp.com](https://jlc3dp.com/), see [here](#annex---jlc3dp) for more details.

#### 3D Prints

#### Bar Parts

| Item | Quantity | Details | Link |
| --- | --- | --- | --- |
| Bar End | 2 | 1x [SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) (black) AND then duplicate and choose: 1x [SLS 1172Pro Nylon](https://jlc3dp.com/help/article/Precimid-1172-Pro) (white) so you have two different colours for the bar ends | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end_22-20_sls.stl) |
| Bar End Knob | 2 | 1x [3SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) (black) AND then duplicate and choose: 1x [SLS 1172Pro Nylon](https://jlc3dp.com/help/article/Precimid-1172-Pro) (white) so you have two different colours for the bar ends | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut/bar-end-knob_22-20_sls.stl) |
| Centre Piece (m2.5x12) | 1 | [SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp/bar-center-piece_22_m2.5x12_sls.stl) |

#### Tools

| Item | Quantity | Details | Link |
| --- | --- | --- | --- |
| Drill guide | 1 | [316L-Stainless-Steel](https://jlc3dp.com/help/article/316L-Stainless-Steel) | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/tools/drilling/2mm_bolt/drill-guide_od22-od24_slm.stl) |
| Drill guide adapter | 2 | [CBY Photosensitive Resin](https://jlc3dp.com/help/article/CBY-Photosensitive-Resin) | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/tools/drilling/2mm_bolt/drill-guide-adapter_od22_sla.stl) |
| Alignment Jig | 2 | [CBY Photosensitive Resin](https://jlc3dp.com/help/article/CBY-Photosensitive-Resin) | [STL](https://github.com/aniva/theperfectkitebar/blob/main/hardware/tools/drilling/2mm_bolt/alignment_jig_od22_sla.stl) |

#### Other parts

For carbon tube, heat-shrink grip, O-rings, bolts, nuts, leader lines, bridle rings, and whipping twine, see **[Bill of Materials — Bar, Trim, Ropes & Flying Lines](bom.md#1-bar-trim-ropes--flying-lines)** (and use the [Interactive Rope Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html) for exact cut lengths).

## Assembly

### Cleaning 3D parts

Before assembling the 3D parts, you must clean them thoroughly. The prints have a considerable amount of residue buildup in the holes and channels that must be cleared out. You can use small brushes or wires to remove the debris. Please note that this process will create a significant amount of plastic dust, so make sure to do it in an appropriate location.

### Installing bar end bungees

1 - Insert the bungee on the bar end. 

![Assembly step 2](../images/assembly/step_02.jpg)

2- Make a figure 8 knots on one side and leave a long enough tail.

![Assembly step 3](../images/assembly/step_03.jpg)

3 - Make a second knot on the opposite side, make sure there is enough tension for the cap but enough to place the cap on the bar end.

![Assembly step 4](../images/assembly/step_04.jpg)

4 - Once you are happy with the knot placement, cut the bungee tails while leaving around 1cm which you will place inside the bar channel. Add the O-Ring.  Repeat the process for the other bar end.

![Assembly step 5](../images/assembly/step_05.jpg)

### Cutting carbon tube & drilling holes

### Making, installing adjustable leaders

We will follow the process for both 6ft leader lines. First we mark the end of the leader with a 12cm (part that will be buried) and 17cm (length of 5cm for the loop).

![Assembly step 6](../images/assembly/step_06.jpg)

Then, loosen the lines from that last point and do the same 15cm further.

![Assembly step 7](../images/assembly/step_07.jpg)

Then, insert a looped wire inside those two points.

![Assembly step 8](../images/assembly/step_08.jpg)

Use the loop to pull the end of the line back inside itself. It should look like this.

![Assembly step 9](../images/assembly/step_09.jpg)

To taper the end, remove and cut two or three braids at 2cm and at 1cm.

![Assembly step 10](../images/assembly/step_10.jpg)

After that, gently pull the sleeve over the lines, make sure the loop starts and ends at the mark we set earlier.

![Assembly step 11](../images/assembly/step_11.jpg)

When done, insert the line into the bar end, and secure the loop like so, the line must sit tight and deep in the insert.

![Assembly step 12](../images/assembly/step_12.jpg)

![Assembly step 13](../images/assembly/step_13.jpg)

Once this is done, do not forget to insert the ring, we will use this to adjust the length of the leader lines.

![Assembly step 14](../images/assembly/step_14.jpg)

Now proceed by making a loop at the other side of the line. Follow the extract same steps mentioned before.

![Assembly step 15](../images/assembly/step_15.jpg)

The new loops need to be secured. For that we will use the Robline Whipping Twine stitched a few cm of the ends. For a clean cut, we suggest burning the end with a lighter.

![Assembly step 16](../images/assembly/step_16.jpg)

![Assembly step 17](../images/assembly/step_17.jpg)

#### Machine Stitching Settings (Optional — SINGER 44xx Heavy Duty)

For spliced leaders, pigtails, and flying lines (`1.1–3.0 mm`), you can lock the bury using a **SINGER 44xx Heavy Duty** sewing machine and the custom [3D-printed presser feet](../hardware/tools/README.md#2-sewing-presser-feet):

- **Stitch Pattern:** Zig-Zag
- **Stitch Width:** `4`
- **Stitch Length:** `3`
- **Video Demo (YouTube Short):** [Watch TPKB line stitching with the 3D-printed presser foot](https://youtube.com/shorts/27Kx3h99Nlk)

| 3D-Printed 3mm Presser Foot in Use | Stitch Width: `4` | Stitch Length: `3` + Zig-Zag |
| :---: | :---: | :---: |
| <img src="../images/assembly/singer_44xx_presser-foot_3mm_01.jpg" width="260" alt="3D-printed 3mm presser foot mounted on SINGER 44xx sewing machine with red braided line"> | <img src="../images/assembly/singer_44xx_stitch-width_4.jpg" width="260" alt="SINGER Heavy Duty stitch width dial set to 4"> | <img src="../images/assembly/singer_44xx_stitch-length_3_zigzag.jpg" width="260" alt="SINGER Heavy Duty stitch length dial set to 3 and pattern dial set to zig-zag"> |

### Final assembly with grip

For both bar ends, make sure to place the O-Ring and secure the nuts tightly. To secure them in place, screw them with the bolt which you then remove. Then install one bar end only, in our case the red leader will be used for the left side.

![Assembly step 18](../images/assembly/step_18.jpg)

![Assembly step 19](../images/assembly/step_19.jpg)

The grip should start from the end of the bar (left-side), to approximately 4m inside the middle part. In our case that’s about **TODO** cm. Use a heat gun to secure the grip in place, note that the bar end is plastic, so don’t over heat that side. After installing, insert the middle hole, the other grip and finally the other bar end like so.

![Assembly step 20](../images/assembly/step_20.jpg)

Then proceed to secure the other grip with a heat gun.

![Assembly step 21](../images/assembly/step_21.jpg)

Et voila

![Assembly step 22](../images/assembly/step_22.jpg)

### Off-Center Clamp (`variant_offcenter_clamp`) — Replacing / Installing

Thanks to the elasticity of SLS PA12 Nylon, the **`variant_offcenter_clamp`** plastic center piece can be snapped over a single continuous carbon tube without disassembling the bar ends or removing grips:

- **Tools Required:** Hex Allen key (M2.5 or M3), awl or small hook (to undo trim knots), long-nose pliers.
- **Steps:**
  1. Wind your control lines neatly up to the V-splitter.
  2. Remove the trim system, then unthread the sheeting and safety lines.
  3. Unbolt and remove the old/broken `variant_offcenter_clamp` clamp.
  4. Gently expand the new `variant_offcenter_clamp` clamp and snap it directly over the middle of the carbon tube.
  5. Align it, insert and tighten the securing bolt (do not overtighten).
  6. Re-thread the sheeting/safety lines and reinstall the trim system.

### Inline SLM Titanium Central Piece (`variant_inline_hub`)

If you are building with the [`variant_inline_hub` Inline SLM Titanium Center-Hole Hub](../hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md#inline-slm-titanium-center-hole-hub) (split 22mm OD / 20mm ID carbon tubes) instead of the `variant_offcenter_clamp` snap-on clamp:

- **Carbon Tube Length Calculation:** Cut the carbon tube into **two equal halves**. Remember that both bar ends combined add **~5 cm** to the total bar length, and the `variant_inline_hub` central piece adds **~40 mm (4 cm)** — so for a target bar width $W$, cut two halves totaling $W - 9\text{ cm}$ (e.g., for a 50 cm bar, cut two ~20.5 cm tube halves).
- Drill both inner ends of the two carbon tube halves using the same 2mm bolt drilling jig used for the bar ends, and bolt them onto the titanium hub sleeves.
- **Polishing (Important):** Straight out of the SLM printer, the titanium part has a rough, matte finish and does **not** look polished—the photos in the `variant_inline_hub` hardware page show user-polished parts. Polishing the outside is optional for visual appeal, **but polishing the inside of the center hole is mandatory** to reduce friction and wear on the sheeting line (inside its chafe sleeve).
  1. **Use a rotary tool (~30 min)** — much easier than hand-sanding inside the slot, e.g. [Rotary Tool Polishing Kit](https://www.amazon.ca/dp/B0C1B6P63X).
  2. **Progressive abrasive heads:** Step through **`80 → 200 → 600 → 1000` grit** rotary heads.
  3. **Diamond lapping paste:** Finish with **`12 → 7 → 3` micron** diamond compound, e.g. [Diamond Lapping Compound Kit](https://www.amazon.ca/CHENTEC-Diamond-Lapping-Polishing-Compound/dp/B0948BCXHG) (or similar).
  4. **Don't over-thin:** The titanium wall isn't overly thick—stop as soon as the inside bore and radii feel completely smooth to the touch without removing excess material.

## QR assembly instructions

### 4mm bolt — Pin-Release Case (`variant_pin_m4_case`)

## Parts

List of parts to 3D print, we recommend using [https://jlc3dp.com](https://jlc3dp.com/), see [here](#annex---jlc3dp) for more details.

#### 3D Prints

#### QR Parts

| Item | Quantity | Details | Link |
| --- | --- | --- | --- |
| QR Case | 1 | [SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) (black) | [STL](https://github.com/aniva/theperfectkitebar/blob/749f86c8f5551f4d8672b70101d38b576acc4239/hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.stl) |
| Wheel | 1 | [MJF PA12-HP-Nylon](https://jlc3dp.com/help/article/PA12-HP-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/749f86c8f5551f4d8672b70101d38b576acc4239/hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.stl) |

#### Other parts

For QR titanium spacer tubes, bolts/nuts, bungee, release pin, and SendCutSend laser-cut titanium parts, see **[Bill of Materials — Quick Release (QR) & Swivel](bom.md#2-quick-release-qr--swivel)**.

## Swivel assembly instructions

## Parts

List of parts to 3D print, we recommend using [https://jlc3dp.com](https://jlc3dp.com/), see [here](#annex---jlc3dp) for more details.

#### 3D Prints

#### Swivel Parts

| Item | Quantity | Details | Link |
| --- | --- | --- | --- |
| Swivel Cap | 1 | [SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/c854ea01d97799a941306836fb42b6cf8d601892/hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_cap/variant_standard/swivel-cap_sls.stl) |
| Swivel Cap retainer | 1 | [SLS 3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/c854ea01d97799a941306836fb42b6cf8d601892/hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_cap/variant_standard/swivel-cap-retainer_sls.stl) |
| Swivel Housing | 1 | SLM [316L Stainless Steel](https://jlc3dp.com/help/article/316L-Stainless-Steel) | [STL](https://github.com/aniva/theperfectkitebar/blob/c854ea01d97799a941306836fb42b6cf8d601892/hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_standard/swivel-housing_4.5x42x17x3x9_slm.stl) |
| Swivel Shaft | 1 | SLM [316L Stainless Steel](https://jlc3dp.com/help/article/316L-Stainless-Steel) | [STL](https://github.com/aniva/theperfectkitebar/blob/c854ea01d97799a941306836fb42b6cf8d601892/hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_standard/swivel-shaft_17x3x9_slm.stl) |

#### Other parts

For the `51103` ceramic bearing, welded safety ring, and 2.5mm SK78 safety line, see **[Bill of Materials — Quick Release (QR) & Swivel](bom.md#2-quick-release-qr--swivel)**.

## Assembly

### Splicing power line and shaft cover.

1. Start by making a loop. Splice 20cm and leave 5cm for the loop. Do not stitch the loop.

![Assembly step 23](../images/assembly/step_23.jpg)

2. Keep 97cm of shaft length. Create a hole in the shaft. The tail length should be roughly ¾ the length of the loop. Insert the power line through that hole tail first. For easy insertion, slide the shaft on the tail, the process should be easy. Make sure to exit the shaft on the other side in a similar fashion. The “tail” will be spliced into the power line.

![Assembly step 24](../images/assembly/step_24.jpg)

3. You should have something like this. 

![Assembly step 25](../images/assembly/step_25.jpg)

4. From here, stitch the shaft and the power line up to the base of the loop. Splice the tail into the loop like so. Don’t splice the end of the rope just yet. 

![Assembly step 26](../images/assembly/step_26.jpg)

### Assembly of the Swivel and power line.

1. Assemble the swivel like so. Make sure everything is aligned  perfectly 

![Assembly step 27](../images/assembly/step_27.jpg)

2. Pass the loop into the swivel like so (use a wire to facilitate the process). 

![Assembly step 28](../images/assembly/step_28.jpg)

3. Stop when the loop is passed like so. 

![Assembly step 29](../images/assembly/step_29.jpg)

4. Pass the end of the rope, make sure the knot is tight. 

![Assembly step 30](../images/assembly/step_30.jpg)

5. Insert the cap. Make sure the hole for the safety line is aligned with the hole behind the knot.                                        

![Assembly step 31](../images/assembly/step_31.jpg)

6. Splice the end of the sleeve into the rope. Make sure the sleeve is stretched fully before doing so. You don’t need to stitch the sleeve here. (It will be secured by the trim. 

![Assembly step 32](../images/assembly/step_32.jpg)

### Assembly of the safety line

Splice one end of the 6t safety line. Follow the same process as the one done earlier for the 2.5mm leader lines. Then install the ring or the swivel.

![Assembly step 33](../images/assembly/step_33.jpg)

Insert the safety line and the power line in the bar like so.

![Assembly step 34](../images/assembly/step_34.jpg)

Then insert the trim bits like so, the distance from the end of the rope to the bottom of the plastic part should be around 60cm (throw).

![Assembly step 35](../images/assembly/step_35.jpg)

![Assembly step 36](../images/assembly/step_36.jpg)

## Trim assembly instructions

**Sheeting Rope 4mm — Front line 1.4 (`variant_standard` / `variant_cl268`)**

## Parts

List of parts to 3D print, we recommend using [https://jlc3dp.com](https://jlc3dp.com/), see [here](#annex---jlc3dp) for more details.

#### 3D Prints

#### Trim Parts

| Item | Quantity | Details | Link |
| --- | --- | --- | --- |
| Cleat Base | 1 | [MJF PA12-HP-Nylon](https://jlc3dp.com/help/article/PA12-HP-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/749f86c8f5551f4d8672b70101d38b576acc4239/hardware/trim/sheeting_rope_4mm/cleat/variant_cl268/cleat-base_4_mjf.stl) |
| Trim Stopper | 1 | [3201PA-F Nylon](https://jlc3dp.com/help/article/3201PA-F-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/749f86c8f5551f4d8672b70101d38b576acc4239/hardware/trim/sheeting_rope_4mm/cleat/variant_cl268/trim_stopper_4_mjf.stl) |
| V-Spliter 1.4mm | 1 | [MJF PA12-HP-Nylon](https://jlc3dp.com/help/article/PA12-HP-Nylon) | [STL](https://github.com/aniva/theperfectkitebar/blob/749f86c8f5551f4d8672b70101d38b576acc4239/hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.step) |

## Final Line Check & Trimming

Once assembly is complete, anchor all four lines (e.g., to a tree or fixed point), pull the bar to full power (sheeted all the way in with the trim fully released), and verify that all four lines are equal in length. Adjust the steering-line knots or front-line pigtails as needed so the bar is properly trimmed before your first session.

<img src="../images/assembly/bar_22-20_v7_rigged-field-check_01.jpg" alt="Rigged bar line check and trimming in the field" width="520">

## Annex - JLC3DP

To begin, create an account and click [here](https://jlc3dp.com/3d-printing-quote) to start a new order. Upload the STL models referenced in the document. Once each part is uploaded, select the appropriate material and provide a detailed description to confirm they are not firearm components. We recommend selecting "Toy -> Other" and including "kite bar" in the description. Save each item to your cart to ensure your work is not lost. Please be aware that you may receive [an email with a warning](https://github.com/aniva/theperfectkitebar/blob/main/images/jlc3dp_warning.jpeg) about your order; you can simply reply to authorize the company to proceed.

## Annex - AliExpress

Aliexpress links sometimes just take you to the product - make sure you select the right item! Note that the QR release pin can be ordered from either **Amazon** or **AliExpress**.

## Annex - SendCutSend

Metal QR parts (shackle and claw) are laser-cut in Grade 5 Titanium via [SendCutSend.com](https://sendcutsend.com/). Below is a sample order for the `m4_for_m6` QR setup (`qr_shackle_m4_for_m6_v5_scs.step` and `qr_claw_m6_v5_scs.step`):

<img src="../images/assembly/sendcutsend_sample_order.png" alt="Sample SendCutSend order for m4_for_m6 QR titanium shackle and claw" width="680">

## Annex - FogMarine

All ropes, chafe sleeve, and the Racing Micro Cleat can be sourced together from [Fogh Marine](https://shop.foghmarine.com/). See **[Bill of Materials — Bar, Trim, Ropes & Flying Lines](bom.md#1-bar-trim-ropes--flying-lines)** for exact SKUs, indicative CAD pricing, and product links (and use the [Interactive Rope Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html) to confirm cut lengths before ordering).
