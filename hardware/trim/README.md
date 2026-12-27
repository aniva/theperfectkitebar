# Trim Components

The **Trim** system allows the rider to adjust the power of the kite on the fly by changing the relative length of the front flying lines. It consists of the **V-Splitter** (which connects the depower line to the front lines) and the **Cleat Base** (which locks the trim adjuster line).

---

## 1. V-Splitters

The V-Splitter connects the single **sheeting (depower) line** to the two **front flying lines** (low V-split configuration). 

### Trim Symmetrical Guide
The top bar of the V-Splitter is designed to sit **perfectly horizontal** when the kite is at 12 o'clock. If the V-Splitter is tilted sideways, it visually signals to the rider that the lines are out of trim, indicating it's time to adjust.

### Sizing and Variant Breakdown
Different variants are optimized for specific sheeting rope and front flying line diameters:

| Sheeting Rope | Front Line | Variant | Description | CAD/3D Files | Preview Image |
|---------------|------------|---------|-------------|--------------|---------------|
| **4mm** | 1.4mm | **`variant_standard`** | **TPKB Standard.** Features smooth-radius safety line routing and reinforced structure. | [STEP](sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.step) \| [STL](sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.stl) | <img src="sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.png" width="80px"> |
| **4mm** | 1.7mm | **`variant_standard`** | **TPKB Heavy Duty.** Similar to the 1.4mm variant but optimized for thicker 1.7mm front lines. | [STEP](sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_standard/v-splitter_4x17_mjf.step) \| [STL](sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_standard/v-splitter_4x17_mjf.stl) | <img src="sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_standard/v-splitter_4x17_mjf.png" width="80px"> |
| **4mm** | 1.7mm | **`variant_insta360_x5`** | **Integrated 360 Camera Mount.** Minimalistic, no-tangle Insta360 X5 mount built directly into the V-splitter (bolt-clamped, MJF). Still works as a normal bar without the camera installed. ([Test Flight Video](https://youtu.be/Sfsh_cYUHtU)) | [STEP](sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5/v-splitter_I360X5_4x17_bolt_mjf.step) \| [STL](sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5/v-splitter_I360X5_4x17_bolt_mjf.stl) | <img src="sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5/v-splitter_I360X5_4x17_bolt_mjf.png" width="80px"> |
| **6mm** | 2.0mm | **`variant_standard`** | Standard geometry designed for heavier 6mm depower lines and 2.0mm front lines. | [STEP](sheeting_rope_6mm/front_line_2mm/v_splitter/variant_standard/v-splitter_6x20_mjf.step) \| [STL](sheeting_rope_6mm/front_line_2mm/v_splitter/variant_standard/v-splitter_6x20_mjf.stl) | <img src="sheeting_rope_6mm/front_line_2mm/v_splitter/variant_standard/v-splitter_6x20_mjf.png" width="80px"> |
| **8mm (Legacy)** | 2.0mm | **`variant_standard` / `variant_cl268` / `variant_plug`** | Legacy compatibility part for thick 8mm depower lines on standard off-the-shelf bars. *Not used in standard TPKB.* | [STEP](sheeting_rope_8mm/front_line_2mm/v_splitter/variant_standard/v-splitter_8x2_mjf.step) \| [STL](sheeting_rope_8mm/front_line_2mm/v_splitter/variant_standard/v-splitter_8x2_mjf.stl) | <img src="sheeting_rope_8mm/front_line_2mm/v_splitter/variant_standard/v-splitter_8x2_mjf.png" width="80px"> |

### Insta360 X5 Line-Mount V-Splitter (In Action)

Minimalistic, no-tangle **Insta360 X5** mount built directly into the V-splitter so lines have less chance of catching without needing a separate bulky mount. Works normally as a standard bar even when the camera is not installed ([Test Flight Video](https://youtu.be/Sfsh_cYUHtU)).

**Failsafe Camera Tether:** A dedicated tether line connects the camera's 1/4"-20 D-ring bolt directly to the 4 mm Dyneema depower/trim loop. Even if the V-splitter were somehow destroyed or the rider forgot to tighten the clamping bolt, the camera remains tethered to the load-bearing Dyneema line with zero chance of dropping and sinking.

<img src="sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5/v-splitter_I360X5_in-action.png" alt="`variant_insta360_x5` V-Splitter with Insta360 X5 rigged in action" width="320">
<img src="../../images/tpkb_part3_explosion_kiteloop.webp" alt="TPKB Part 3: `variant_insta360_x5` V-splitter with Insta360 X5 mount 3D exploded assembly and kiteloop animation" width="440">

---

## 2. Cleat Base & Stopper

The **Cleat Base** mounts on the sheeting line directly below the V-Splitter. It houses the mechanical clam cleat to lock the trim adjustment rope securely in place under load. The matching **Trim Stopper** acts as a physical block to prevent the control bar from sliding too high.

### Sizing and Variant Breakdown
Designed specifically for the standard **4mm sheeting rope** track (`variant_standard` / `variant_cl268` / `variant_plug`):

* **Cleat Base**: The main structural body housing the cleat.
  * **Files**: [STEP (Parametric)](sheeting_rope_4mm/cleat/variant_cl268/cleat-base_stopper_4_mjf.step) \| [STL (Print-Ready)](sheeting_rope_4mm/cleat/variant_cl268/cleat-base_4_mjf.stl)
* **Trim Stopper**: Installed on the sheeting line as a limit stop.
  * **Files**: [STL (Print-Ready)](sheeting_rope_4mm/cleat/variant_cl268/trim_stopper_4_mjf.stl)

<img src="sheeting_rope_4mm/cleat/variant_cl268/cleat-base_stopper_4_mjf.png" width="220px">



## Manufacturing & Materials

* **Technology**: **Multi Jet Fusion (MJF)** is highly recommended. These are structural, high-stress parts that require isotropic strength and high dimensional accuracy.
* **Material**: **PA12 HP Nylon** (black or dark grey, unpolished or polished). Excellent UV and saltwater resistance.

---

## Native Shapr3D Design Files

The following `.shapr` files are the editable source models created in Shapr3D. Each file includes full parametric definitions—sketches, constraints, and feature history—so you can open and modify them directly in Shapr3D (iOS/iPadOS/macOS).

<!-- BEGIN_SHAPR_TABLE -->
<!-- Auto-generated Shapr3D download table. Do not edit manually. -->
| File | MD5 | Last Modified | Download URL |
|------|-----|---------------|--------------|
| `cleat-base_stopper_4_mjf.shapr` | `8448103e08f951ae36154b575d59a5ce` | 2026-12-27 17:10:36 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/cleat/variant_cl268/cleat-base_stopper_4_mjf.shapr) |
| `line_stopper_14_mjf.shapr` | `4c48d73286f5f85ffe034c65127c51ed` | 2026-12-27 17:10:38 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/front_line_1.4mm/safety_stopper/variant_plug/line_stopper_14_mjf.shapr) |
| `v-splitter_4x14_mjf.shapr` | `20e751af154d15448be2f30b121adeea` | 2026-12-27 17:10:40 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard/v-splitter_4x14_mjf.shapr) |
| `line_stopper_17_mjf.shapr` | `b019222a8a04ae55bade8134e7606bce` | 2026-12-27 17:10:41 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/front_line_1.7mm/safety_stopper/variant_plug/line_stopper_17_mjf.shapr) |
| `v-splitter_I360X5_4x17_bolt_mjf.shapr` | `f444147fa9f398d845261a71e5f45052` | 2026-12-27 17:10:43 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5/v-splitter_I360X5_4x17_bolt_mjf.shapr) |
| `v-splitter_4x17_mjf.shapr` | `51b4313488d02281ff436c7bc2362fbe` | 2026-12-27 17:10:45 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_standard/v-splitter_4x17_mjf.shapr) |
| `v-splitter_6x20_mjf.shapr` | `75c6516e03f86d0abf7c153b188e3ead` | 2026-12-27 17:10:47 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_6mm/front_line_2mm/v_splitter/variant_standard/v-splitter_6x20_mjf.shapr) |
| `v-splitter_8x2_mjf.shapr` | `4acd2d9fdaf139598083e8bd3fb39aa2` | 2026-12-27 17:10:48 | [Download](https://storage.googleapis.com/theperfectkitebar-cad-assets/trim/sheeting_rope_8mm/front_line_2mm/v_splitter/variant_standard/v-splitter_8x2_mjf.shapr) |
<!-- END_SHAPR_TABLE -->
