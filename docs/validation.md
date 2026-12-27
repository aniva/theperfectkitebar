# Validation Status

This register distinguishes reported field experience from recorded test evidence. It does not certify a component or establish a safe operating load.

| Scope | Recorded status | Evidence and remaining work |
| --- | --- | --- |
| First functional bar | Field testing reported in spring 2024 | Root README; multi-season field use across water and snow conditions. |
| Bar center piece `variant_offcenter_clamp` (22mm and 24mm OD) | Field-tested and in active use | Off-center SLS PA12 Nylon clamp; see [Bar README](../hardware/bar/README.md#variant-7-off-center-sls-nylon-clamp). |
| Bar center piece `variant_inline_hub` (22mm OD, SLM Titanium) | Fully validated | Field-tested and in active use; inline SLM Titanium center-hole hub for split 22mm OD / 20mm ID carbon tubes. See [22mm Center Piece](../hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/README.md#variant-8-inline-slm-titanium-center-hole-hub). |
| Printed materials | Multi-season use reported | Root README describes conditions (`3201PA-F` tested from -20°C to +30°C in freshwater, seawater, and snow); newer catalog materials (`3301PA`, `PA11-HP`, `PA12S-HP`) await component-specific field logs. |
| Quick release variants 1–4 | Did not proceed to field testing | Quick-release README; omitted from published variants. |
| Quick release `variant_pin_*_base` (M4 and M6) | Field-tested and validated | In active field use; see [Quick Release](../hardware/quick_release/README.md#variant-5-m4). |
| Quick release `variant_pin_*_case` (M4 and M6) | Fully validated | Pin release fully validated in active field use across both M4 and M6 versions; no accidental pin release or pin-retention issues observed. See [Quick Release](../hardware/quick_release/README.md#variant-6). |
| Safety stopper plug (`variant_plug`, 1.4mm front line) | Field testing unsuccessful — avoid building | Failed in field testing; do not build until next version is available (contributors welcome to iterate). See [Safety Stopper — Plug (`variant_plug`)](../hardware/trim/sheeting_rope_4mm/front_line_1.4mm/safety_stopper/variant_plug/README.md) and [Errata](errata.md#4-safety-stopper-plug-failure). |
| V-Splitter `variant_insta360_x5` (Insta360 X5, 4mm / 1.7mm) | Field-tested | Integrated no-tangle Insta360 X5 line-mount V-splitter (bolt-clamped, MJF). Field-tested and works normally with or without the camera installed; see [Trim README](../hardware/trim/README.md) and [Test Flight Video](https://youtu.be/Sfsh_cYUHtU). |
| Release & inventory traceability | Completed | Releases are associated with their component inventory and applicable validation records. |

## Outstanding work

- [ ] Record exact component variants and Git commits for previously reported field tests.
- [ ] Record formal load measurements for quick-release variants alongside existing field validation.

## Recording a result

For each test, add a dated entry with the tester, component and variant, Git commit, CAD source hash, materials, manufacturing method, assembly configuration, test method, measured loads or conditions, outcome, and links to photos or measurements. Record failures and limitations. Change a status only when supporting evidence is available.
