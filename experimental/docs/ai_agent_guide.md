# Guide for AI Agents Working on These Files

> **Prerequisites (for AI agents & parametric edits):** Editing the `.sc` source files requires **SolidCraft** and the **SolidCraft MCP server** connected to your AI agent (headless SMLib B-rep kernel). If you only want to inspect, slice, or manufacture the parts, use the exported **`.step`** files directly in any CAD tool or slicer.

Follow these rules when modifying the `.sc` files with SolidCraft MCP:

1. **Read the shared contracts first:**
   - [`design_contracts.md`](design_contracts.md) — tube fit, 3-hole `120°` pattern, wall thickness & drainage invariants.
   - [`hole_geometry_spec.md`](hole_geometry_spec.md) — unified M2 fastener & drafted hex nut-pocket geometry.
   - [`oring_groove_spec.md`](oring_groove_spec.md) — gold-standard dovetail O-ring groove spec.
2. **Edit `.sc`, not `.step`:**
   - Open the `.sc` parametric source file so you can edit timeline features cleanly (`timeline.edit`, `sketch.move_point`), then export single-body `.step` files with `finalize_part` (`body: "<BodyName>"`) for JLC3DP compatibility and save `.sc` with `file.save`.
   - For the bar end, edit [`bar-end_22-20_3_holes_v3_native.sc`](../bar_end/bar-end_22-20_3_holes_v3_native.sc) (100% native parametric B-rep, zero upstream Shapr3D tolerance quirks) and export `BarEndBody` and `BarEndKnob` as separate single-body `.step` files (`bar-end-body_22-20_3_holes_v3_native.step` and `bar-end-knob_22-20_3_holes_v3_native.step`).
3. **Avoid coincident Boolean seams:**
   - Inset boolean chamfer tools by `~0.05 mm` inward so they cleanly intersect drafted walls (prevents `0.002 mm²` annular sliver faces).
   - Offset curved cutter radii by `~0.05 mm` when cutting into an existing cylinder of the same nominal radius (e.g., `R = 6.95 mm` bore into an existing `R = 7.00 mm` bore).
4. **Zero sharp edges on rope / bungee contact:**
   - Always apply the **maximum practical constant rolling-ball fillet** wherever a rope, Dyneema core, covered line, or bungee touches plastic or metal (entries, exits, throats, and U-shaped tail slots — no sharp `90°` edges or rectangular rope cutouts).
5. **Always align hex-nut pockets deliberately (never random rotation):**
   - Orient every hex-nut pocket so that **one flat side of the hexagon is parallel/tangent to the nearest outer edge**, maximizing wall thickness between the nut pocket and the nearest boundary (or, if another adjacent cavity would become thinner, rotate to maximize the minimum wall thickness across all neighboring walls).
6. **Always test full-assembly scenarios before committing to a design decision:**
   - Assemble and cross-section every new or modified part together with **all mating parts** (e.g., unchanged V4 housing, ceramic bearing, shaft, half-rings, cap, bolts, and rope/tail routing) and run `inspect.interference` (`0` interferences) — if unsure which other parts or fasteners are involved, **ask the user first**.
7. **Always run the validation checklist before committing:**
   - Follow [`cad_validation_checklist.md`](cad_validation_checklist.md): verify `finalize_part` (`ok: true`, `all_closed: true`), `inspect.holes` (`0.000°` deviation), `inspect.interference` (`0` interferences), `inspect.thickness` (`min: 1.0`, then `clear: true`), sliver audit (`< 1.5 mm²`), and `XZ` / `XY` / `YZ` cross-sections for walls and powder drainage.
   - Hide all construction sketches (`browser.visibility {"folder": "sketches", "visible": false}`) before saving `.sc`, and keep each part's `.md` spec in sync with any dimension or volume changes.
