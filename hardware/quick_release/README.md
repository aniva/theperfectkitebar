# Quick release

The Quick Release (QR) is a critical safety component of the kite control system. This design focuses on reliability, ease of use (even with gloves in cold water), and field serviceability.

The mechanism consists of 3D-printed parts and flat-cut metal components.

-   **Case**: The main body of the QR is designed for SLS 3D printing in Nylon (e.g., PA12 or Precimid-1172 Pro for a white finish) for durability and impact resistance.
-   **Mechanism**: The internal flat parts are designed to be laser or waterjet cut from Grade 5 Titanium sheets of specific thicknesses (0.125" and 0.187") for maximum strength and corrosion resistance.

This directory contains variants of the QR system that accommodate different bolt sizes (M4 and M6) for attachment.

Below are two images showing the Quick Release in its closed (locked) and open (released) positions. It functions like any standard push-away quick release system used in kitesurfing.

<table>
  <tr>
    <td align="center"><strong>Closed Position</strong></td>
    <td align="center"><strong>Open Position</strong></td>
  </tr>
  <tr>
    <td><img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-mech-assembly_m6_case_closed.png" width="400"></td>
    <td><img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-mech-assembly_m6_case_open.png" width="400"></td>
  </tr>
</table>




## Sizing (M4 vs. M6)

The M4 and M6 versions are functionally identical across all variants, with the only difference being the diameter of the attachment bolt.

-   **M4 Version**: A lighter-weight option suitable for most recreational riders.
-   **M6 Version**: A heavier-duty option suitable for heavier riders or more demanding conditions.

Note that for all variants, the upper nut (M4 or M6) that holds the claws must be installed permanently (e.g., using Loctite Threadlocker Red).

See [Validation Status](../../docs/validation.md) for recorded evidence and outstanding testing work.

## Variants

Variants 1 through 4 have been omitted, as they represent early design iterations that did not proceed to field testing.

### Pin-Release Base — M4 (`variant_pin_m4_base`)

<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-mech_assembly_m4.png">

This variant uses a permanent M4 bolt and nut to attach to the harness's sliding rope. It is recommended to use a thread-locking fluid (e.g., Loctite Threadlocker Red) to secure the nut.

Parts needed to build the **M4** version of this variant.

From any laser/waterjet cutting service (e.g., SendCutSend)

| File Name | Parameters | Quantity | Image
|---|---|---|---|
| [`qr-shackle_m4.dx`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-shackle_m4.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-shackle_m4_0.125.png" width="200">|
| [`qr-claw_m6_for_shackle_m4.dxf`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4_0.125.png" width="200">|
| [`qr-claw_m6_for_shackle_m4.dxf`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4.dxf) | Material: Grade 5 Titanium, Thickness: 0.187" | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4_0.187.png" width="200">|

From a print shop with SLS 3D printing technology (e.g., jlc3dp.com)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-case_m4_sls.stl`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.png" width="200">| 
| [`slider-rope-wheel_7x12.5.stl`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.png" width="200">|

Additional parts can be procured from hardware suppliers such as aliexpress.com, amazon.com, or McMaster-Carr.

- Marine grade stainless or titanium socket head bolts M4 lengh of 25mm - 2 bolts and 2 nuts
- Titanium tube for two 13mm spacers with an outer diameter (OD) of 6mm and an inner diameter (ID) of 4mm.
- 2.5mm Elastic Nylon Bungee Cord. A length of ~35cm (approx. 1 ft 2 in) is needed per QR. (Example: Paracord Planet Elastic Nylon Bungee and Shock Cord)

### Pin-Release Base — M6 (`variant_pin_m6_base`)

<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-mech-assembly_m6.png">

This variant uses a permanent M6 bolt and nut to attach to the harness's sliding rope. It is recommended to use a thread-locking fluid (e.g., Loctite Threadlocker Red) to secure the nut.

Parts needed to build the **M6** version of this variant.

From any laser/waterjet cutting service (e.g., SendCutSend)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-shackle_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-shackle_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-shackle_m6_0.125.png" width="200">|
| [`qr-claw_m8_for_shackle_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6_0.125.png" width="200">|
| [`qr-claw_m8_for_shackle_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.187" | 1 piece |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6_0.187.png" width="200">|

From a print shop with SLS 3D printing technology (e.g., jlc3dp.com)


| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-case_m6_sls.stl`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-case_m6_sls.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-case_m6_sls.png" width="200">| 
| [`slider-rope-wheel_8.7x12.5.stl`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/slider-rope-wheel_8.7x12.5.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/slider-rope-wheel_8.7x12.5.png" width="200">|

Additional parts procured from hardware suppliers, e.g. aliexpress.com, amazon.com, or [macmastercarr](https://www.mcmaster.com/)

- Marine grade stainless or titanium socket head bolts M6 lengh of 25mm - 2 bolts and 2 nuts
- Titanium tube for two spacers of 13mm with OD 8mm and ID 6mm
- 2.5mm Elastic Nylon Bungee Cord. A length of ~35cm (approx. 1 ft 2 in) is needed per QR. (Example: Paracord Planet Elastic Nylon Bungee and Shock Cord)


### Pin-Release Case (`variant_pin_m4_case` / `variant_pin_m6_case`)

This variant uses a quick release pin, allowing for easy removal of the QR from a harness hook or sliding rope in the field.

To support QR structure an additional spacer with M4 bolt and nut used that must be instaled permanently (e.g.,using Loctite Threadlocker Red).

Note that all the claws are the same as for `variant_pin_*_base` with correspoing M4 or M6 bolt and nut.

QR cases are also the same and rope wheel is of M4 version (because quick release pin diameter is M6, the M4 version of the wheel have hole diameter of 7mmm)

**Field Validation:** Both the M4 and M6 versions of `variant_pin_*_case` have been validated in active field use. No accidental pin release or pin-retention issues occurred during field testing.

### Pin-Release Case — M4 (`variant_pin_m4_case`)

<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-mech_assembly_m4.png">

Parts needed to build **M4** version of this variant.

From any laser/waterjet cutting service (e.g., SendCutSend)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-shackle_m4-clpin_m6.dxf`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-shackle_m4-clpin_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-shackle_m4-clpin_m6_0.125.png" width="200">|
| [`qr-claw_m6_for_shackle_m4.dxf`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4_0.125.png" width="200">|
| [`qr-claw_m6_for_shackle_m4.dxf`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4.dxf) | Material: Grade 5 Titanium, Thickness: 0.187" | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base/qr-claw_m6_for_shackle_m4_0.187.png" width="200">|

From a print shop with SLS 3D printing technology (e.g., jlc3dp.com)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-case_m4_sls.stl`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.png" width="200">| 
| [`slider-rope-wheel_7x12.5.stl`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.png" width="200">|

Additional parts procured from hardware suppliers, e.g. aliexpress.com, amazon.com, or [macmastercarr](https://www.mcmaster.com/)

- Marine grade stainless or titanium socket head bolts M4 lengh of 25mm - 2 bolts and 2 nuts.
- Titanium tube for two spacers of 13mm with OD 6mm and ID 4mm.
- Quick release pin, spring loaded, diameter 1/4" (or 6.35mm), usable length approx 1"
- 2.5mm Elastic Nylon Bungee Cord. A length of ~35cm (approx. 1 ft 2 in) is needed per QR. (Example: Paracord Planet Elastic Nylon Bungee and Shock Cord)

### Pin-Release Case — M6 (`variant_pin_m6_case`)

<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-mech-assembly_m6.png">

Parts needed to build **M6** version of this variant.

From any laser/waterjet cutting service (e.g., SendCutSend)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-shackle_m6-clpin_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-shackle_m6-clpin_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-shackle_m6-clpin_m6_0.125.png" width="200">|
| [`qr-claw_m8_for_shackle_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.125" | 2 pieces |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6_0.125.png" width="200">|
| [`qr-claw_m8_for_shackle_m6.dxf`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6.dxf) | Material: Grade 5 Titanium, Thickness: 0.187" | 1 piece |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base/qr-claw_m8_for_shackle_m6_0.187.png" width="200">|

From a print shop with SLS 3D printing technology (e.g., jlc3dp.com)

| File Name | Parameters | Quantity | Image |
|---|---|---|---|
| [`qr-case_m6_sls.stl`](./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-case_m6_sls.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-case_m6_sls.png" width="200">| 
| [`slider-rope-wheel_7x12.5.stl`](./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.stl) | Material 3201PA-F Nylon or 1172Pro Nylon | 1 piece |<img src="./4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/slider-rope-wheel_7x12.5.png" width="200">|

Additional parts procured from hardware suppliers, e.g. aliexpress.com, amazon.com, or [macmastercarr](https://www.mcmaster.com/)

- Marine grade stainless or titanium socket head bolts M6 lengh of 25mm - 1 bolt and 1 nut
- Titanium tube for one spacer of 13mm with OD 8mm and ID 6mm 
- Marine grade stainless or titanium socket head bolt M4 lengh of 25mm - 1 bolt and 1 nut
- Titanium tube for one spacer of 13mm with OD 6mm and ID 4mm
- Quick release pin, spring loaded, diameter 1/4" (or 6.35mm), usable length approx 1"
- 2.5mm Elastic Nylon Bungee Cord. A length of ~35cm (approx. 1 ft 2 in) is needed per QR. (Example: Paracord Planet Elastic Nylon Bungee and Shock Cord)

## Native Shapr3D Design Files

The following `.shapr` files are the editable source models created in Shapr3D. Each file includes full parametric definitions—sketches, constraints, and feature history—allowing you to open and modify them directly in Shapr3D (iOS/iPadOS/macOS).

<!-- BEGIN_SHAPR_TABLE -->
<!-- Auto-generated Shapr3D download table. Do not edit manually. -->
| File | MD5 | Last Modified | Download URL |
|------|-----|---------------|--------------|
| `qr-case_m4_sls.shapr` | `072ffdc4f512f3917c6d27e4810b86f3` | 2026-12-27 17:10:23 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-case_m4_sls.shapr) |
| `qr-mech_assembly_m4.shapr` | `f76e0f0c3568821b0a0b17119529330c` | 2026-12-27 17:10:26 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case/qr-mech_assembly_m4.shapr) |
| `qr-case_m6_sls.shapr` | `b3d09915740d8e98c3bd033677e449d8` | 2026-12-27 17:10:27 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-case_m6_sls.shapr) |
| `qr-mech_assembly_m6.shapr` | `c5754da631c5f340a9d5b38d51e96aca` | 2026-12-27 17:10:29 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case/qr-mech_assembly_m6.shapr) |
<!-- END_SHAPR_TABLE -->
