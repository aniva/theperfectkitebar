# Variant Naming Migration (`variant_N` → Descriptive Slugs)

> **Date:** `2026-12-27` · **Rollback Tag:** `pre-variant-refactor-2026-12-27`
>
> Per `README.md` (**Variant = design direction**, **Version = Git commit**), opaque numeric folders (`variant_7`, `variant_8`, `variant_3`, etc.) and mixed `kebab-case` parent folders (`v-splitter`, `swivel-cap`) under `hardware/` were refactored to **self-documenting `snake_case` concept slugs**.

---

## Naming Rules Going Forward (For Contributors & AI Agents)
1. **Folders:** Always `snake_case` (e.g., `v_splitter`, `swivel_cap`, `bar_center_piece`, `safety_stopper`).
2. **Variant folders:** Use `variant_<concept_slug>` (e.g., `variant_offcenter_clamp`, `variant_inline_hub`, `variant_insta360_x5`) — never bare numeric `variant_N` for new designs.
3. **Accessories / camera mounts:** Give them their own descriptive slug (`variant_insta360_x5`) instead of bumping a number beside the standard part (`variant_standard`).
4. **Versions / tweaks:** Managed via **Git commits**, not `v2`/`v3` suffixes inside folder names.
5. **Note on `experimental/`:** Untouched in this commit to avoid colliding with parallel active development. Migrate `experimental/` folders using this same convention when graduating parts into `hardware/`.

---

## Complete Old → New Folder Mapping (`hardware/`)

### Parent Folder Normalization (`kebab-case` → `snake_case`)
| Old Path | New Path |
| :--- | :--- |
| `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel-cap` | `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_cap` |
| `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v-splitter` | `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v_splitter` |
| `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v-splitter` | `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v_splitter` |
| `hardware/trim/sheeting_rope_6mm/front_line_2mm/v-splitter` | `hardware/trim/sheeting_rope_6mm/front_line_2mm/v_splitter` |
| `hardware/trim/sheeting_rope_8mm/front_line_2mm/v-splitter` | `hardware/trim/sheeting_rope_8mm/front_line_2mm/v_splitter` |

### Bar Center Piece & Bar Ends
| Old Path | New Path | Concept |
| :--- | :--- | :--- |
| `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_7` | `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_offcenter_clamp` | External SLS PA12 snap-on clamp |
| `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_8` | `hardware/bar/carbon_tube_od22_id20mm/bar_center_piece/variant_inline_hub` | Inline SLM Ti split-tube hub |
| `hardware/bar/carbon_tube_od24_id22mm/bar_center_piece/variant_7` | `hardware/bar/carbon_tube_od24_id22mm/bar_center_piece/variant_offcenter_clamp` | External SLS PA12 snap-on clamp |
| `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_5` | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn` | J-horn bar end (earlier) |
| `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_7` | `hardware/bar/carbon_tube_od22_id20mm/bar_end/leader_line_2.5mm/variant_j_horn_hex_nut` | J-horn bar end with hex nut pocket |
| `hardware/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_5` | `hardware/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn` | J-horn bar end (earlier) |
| `hardware/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_7` | `hardware/bar/carbon_tube_od24_id22mm/bar_end/leader_line_3mm/variant_j_horn_hex_nut` | J-horn bar end with hex nut pocket |

### Quick Release
| Old Path | New Path | Concept |
| :--- | :--- | :--- |
| `hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_5` | `hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_base` | Pin-release QR (M4, base) |
| `hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_6` | `hardware/quick_release/4mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m4_case` | Pin-release QR (M4, updated case) |
| `hardware/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_5` | `hardware/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_base` | Pin-release QR (M6, base) |
| `hardware/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_6` | `hardware/quick_release/6mm_bolt/titanium_gr5_0.125_0.187in/variant_pin_m6_case` | Pin-release QR (M6, updated case) |
| `hardware/quick_release/seatbelt_cl` | *(unchanged)* | Seatbelt-style click-in chicken loop prototype |

### Swivel
| Old Path | New Path | Concept |
| :--- | :--- | :--- |
| `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel-cap/variant_4` | `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_cap/variant_standard` | Swivel cap & retainer |
| `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_4` | `hardware/swivel/sheeting_rope_4mm/bearing_ZR51103/swivel_housing_and_shaft/variant_standard` | Swivel housing (36/42/45mm) & shaft |

### Trim
| Old Path | New Path | Concept |
| :--- | :--- | :--- |
| `hardware/trim/sheeting_rope_4mm/cleat/variant_3` | `hardware/trim/sheeting_rope_4mm/cleat/variant_cl268` | Clamcleat CL268 base & trim stopper |
| `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/safety_stopper/variant_3` | `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/safety_stopper/variant_plug` | Plug-style stopper *(see Errata #4)* |
| `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v-splitter/variant_3` | `hardware/trim/sheeting_rope_4mm/front_line_1.4mm/v_splitter/variant_standard` | Standard 4×1.4mm V-splitter |
| `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/safety_stopper/variant_3` | `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/safety_stopper/variant_plug` | Plug-style stopper |
| `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v-splitter/variant_3` | `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_standard` | Standard 4×1.7mm V-splitter |
| `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v-splitter/variant_4` | `hardware/trim/sheeting_rope_4mm/front_line_1.7mm/v_splitter/variant_insta360_x5` | Integrated Insta360 X5 camera-mount V-splitter |
| `hardware/trim/sheeting_rope_6mm/front_line_2mm/v-splitter/variant_1` | `hardware/trim/sheeting_rope_6mm/front_line_2mm/v_splitter/variant_standard` | Standard 6×2.0mm V-splitter |
| `hardware/trim/sheeting_rope_8mm/front_line_2mm/v-splitter/variant_3` | `hardware/trim/sheeting_rope_8mm/front_line_2mm/v_splitter/variant_standard` | Standard 8×2.0mm V-splitter |

---

## Follow-Up Checklist (For Humans & Future Agents)
- **Filenames inside folders:** Intentionally **not renamed** in this pass to minimize churn — only parent folders were normalized.
- **GCS `.shapr` bucket (`theperfectkitebar-cad-assets`):** `scripts/hooks/update_shapr_tables.py` matches local `.shapr` paths under `hardware/` (without leading `hardware/`) against GCS object keys. Copy/mirror GCS `.shapr` objects to the new folder paths so download tables stay valid.
- **External links:** Update any hardcoded old GitHub `variant_N` URLs in YouTube video descriptions or forum posts using the table above.
- **Any missed internal references:** Search for `variant_[0-9]` or `v-splitter/` or `swivel-cap/` (outside `experimental/` and this doc) and map them using the table above.
