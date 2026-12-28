# Guide for AI Agents Working on These Files

> **Prerequisites (for AI agents & parametric edits):** Editing the `.sc` source files requires **SolidCraft** and the **SolidCraft MCP server** connected to your AI agent (headless SMLib B-rep kernel). If you only want to inspect, slice, or manufacture the parts, use the exported **`.step`** files directly in any CAD tool or slicer.

Follow these rules when modifying the `.sc` files with SolidCraft MCP:

1. **Read the shared contracts first — and update them in the same commit whenever specs change:**
   - [`design_contracts.md`](design_contracts.md) — tube fit, 3-hole `120°` pattern, wall thickness & drainage invariants.
   - [`hole_geometry_spec.md`](hole_geometry_spec.md) — unified `M2 × 20 mm` fastener & drafted hex nut-saddle geometry.
   - [`oring_groove_spec.md`](oring_groove_spec.md) — gold-standard dovetail O-ring groove spec.
   - **Mandatory Doc & Downstream Sync Rule:** Whenever an approved CAD change alters a shared interface, dimension, mass, or folder slug (e.g., hub length, funnel profile, bolt length, O-ring gland, or variant name), update **in the same commit**:
     1. The part's companion `.md` spec,
     2. Any affected shared contracts (`design_contracts.md`, `hole_geometry_spec.md`, `oring_groove_spec.md`, `cad_validation_checklist.md`), and
     3. Downstream consumers ([`../README.md`](../README.md), [`../builder/manifest.json`](../builder/manifest.json), assembly constants like `HUB_LEN` in [`../builder/builder.html`](../builder/builder.html), and [`../site/catalog.json`](../site/catalog.json)).

2. **Edit `.sc`, not `.step`, and keep multi-body interfaces coupled:**
   - Open the `.sc` parametric source file so you can edit timeline features cleanly (`timeline.edit`, `sketch.move_point`), then export single-body `.step` files with `finalize_part` (`body: "<BodyName>"`) for JLC3DP compatibility and save `.sc` with `file.save` / `file.save_as`.
   - Keep mated multi-part assemblies (such as `BarEndBody` + `BarEndKnob` in [`bar-end_22-20_3_holes_v3_native.sc`](../bar_end/bar-end_22-20_3_holes_v3_native.sc)) inside **one master `.sc`** so shared channel tangent sketches stay coupled across seams, then export separate single-body `.step` files (`bar-end-body_22-20_3_holes_v3_native.step` and `bar-end-knob_22-20_3_holes_v3_native.step`).
   - **Backup file hygiene:** `file.save` / `file.save_as` writes `*.sc.bak` backup files alongside `.sc` sources — always delete `*.sc.bak` files before running `git status` / `git commit`.

3. **Fast editing on heavy timelines (`80+` features) without rebuild timeouts:**
   - Never issue repeated `sketch.move_point` or `timeline.edit` calls while the timeline marker sits at `"end"` on a complex `80+`-feature design (each move triggers a full B-rep tree rebuild and can hit MCP timeouts).
   - Instead, roll the timeline marker back (`timeline.rollback`) to just after the target sketch before making edits and roll forward to `"end"` **once** (or batch coordinate updates into a temporary `.sc` ZIP `document.json` without stale `cache/`, verify `errors: 0` on `open`, and write back via `file.save_as` so native caches and thumbnails are regenerated cleanly).

4. **Avoid coincident Boolean seams:**
   - Inset boolean chamfer tools by `~0.05 mm` inward so they cleanly intersect drafted walls (prevents `0.002 mm²` annular sliver faces).
   - Offset curved cutter radii by `~0.05 mm` when cutting into an existing cylinder of the same nominal radius (e.g., `R = 6.95 mm` bore into an existing `R = 7.00 mm` bore).

5. **Zero sharp edges & proven rope / bungee routing patterns:**
   - **Rolling-ball fillets everywhere rope touches metal/plastic:** Apply the maximum practical constant rolling-ball fillet on all entries, exits, throats, and U-shaped tail slots (no sharp `90°` edges or rectangular rope cutouts).
   - **Center-piece trumpet bell-mouth (not boxy wide slots):** For `45°` hard-steering clearance, never widen the `Z = 0` center waist with shallow `~15°` walls (causes neutral bar wander and kinks the line `~30°` over the outer `R = 1.80 mm` lip). Keep the `Z = 0` waist compact around the neutral line bundle and flare progressively along a **`~23° → 47°` trumpet curve** out to a `~1.6 mm` hub-shoulder land, backed by a **straight `R = 8.725 mm` internal sleeve bore**.
   - **Shock-cord / bungee return channels (`< 180°` tangent horseshoe):** Pushing `2.5–3.0 mm` bungee around a tight `180°` turn or socket kink causes the tip to mushroom and jam. Use a `< 180°` tangent-flared horseshoe (`154°`, `R = 4.20 mm`, `13°` tangent exit across the knob/barrel seam with `0°` kink, `Ø 4.20 mm` bore).
   - **Open-bore tubular U-turn arches (never solid end plugs):** When routing a `180°` internal return inside a hollow sleeve (e.g., `RearUTurnArch` + `RearUTurnCut`), span a coaxial outer `join` pipe (`Ø 7.4 mm`) + inner `cut` pipe (`Ø 4.5 mm`) across the open bore rather than plugging the cylinder end — preserves `1` closed shell and leaves `±Y` crescent windows open for SLS/SLM powder drainage.

6. **Always align hex-nut pockets deliberately (never random rotation):**
   - Orient every hex-nut pocket so that **one flat side of the hexagon is parallel/tangent to the nearest outer edge** (2 flats parallel to bar `X` axis on sleeves), maximizing wall thickness between the nut pocket and adjacent boundaries.

7. **True 1:1 scale visual comparisons & full-assembly checks:**
   - Assemble and cross-section every new or modified part together with **all mating parts** and run `inspect.interference` (`0` interferences).
   - When rendering side-by-side visual diffs of parts with different overall lengths (e.g., `150 mm` vs `155 mm` vs `160 mm`), do **not** rely on auto-framed `view: "top"` or `cross_section` (auto-fit rescales each part differently). Use `screenshot` with `source: "model"`, **`fov: 0` (orthographic)**, and an identical fixed `camera.eye` distance across every model, and always clear `inspect.section` / `inspect.thickness` (`{clear: true}`) overlays afterward.

8. **Always run the validation checklist & follow slug naming:**
   - Follow [`cad_validation_checklist.md`](cad_validation_checklist.md): verify `finalize_part` (`ok: true`, `all_closed: true`), `inspect.holes` (`0.000°` deviation), `inspect.interference` (`0` interferences), `inspect.thickness` (`min: 1.0–1.2`, then `clear: true`), sliver audit (`< 1.5 mm²`), and `XZ` / `XY` / `YZ` cross-sections.
   - Hide construction sketches (`browser.visibility {"folder": "sketches", "visible": false}`) before saving `.sc`.
   - When promoting parts into `hardware/`, use descriptive `snake_case` `variant_<concept_slug>` folder names (never numeric `variant_N`), per [`../../docs/naming_migration.md`](../../docs/naming_migration.md).
