# CAD Model Validation Checklist (SLM Ti / SLS PA12 / FDM Parts)

Use this checklist before exporting final `.step` files for manufacturing (JLC3DP SLM 316L/Ti-6Al-4V, SLS PA12, or FDM).

---

## 1. Solid Integrity & STEP Round-Trip
- [ ] **Single closed solid:** Confirm `body_count == 1` (or expected assembly count) and `closed == true`, `0` open shells, `0` faces missing outer bounds.
- [ ] **Zero timeline errors/warnings:** Every feature in the timeline rebuilds cleanly with `error: null` and `warning: null`.
- [ ] **Fresh-session STEP round-trip (`finalize_part`):** Re-open the exported `.step` in a fresh session and confirm exact volume agreement (`< 0.5%`), bounding-box agreement (`< 0.1 mm`), and identical closed-solid count.
- [ ] **Clean backups & sync contracts:** Remove any `*.sc.bak` backup files before committing, and update the part `.md`, shared contracts (`docs/*.md`), `experimental/README.md`, `builder/manifest.json` (`+ HUB_LEN`), and `site/catalog.json` if any shared dimension or slug changed.

## 2. Topology Cleanliness, Feature Connections & Order of Operations
- [ ] **Single-surface ownership (no competing overlapping surfaces):** Never let two features (e.g., a lofted horn belly and a revolved hub/nose cone) share the same nominal outer cylinder/cone. Give the primary revolve 100% ownership of the barrel and tuck secondary lofts cleanly inside (`≥ 0.5–1.0 mm`) so they meet along one clean closed intersection curve with zero zig-zag side patches or bottom patches.
- [ ] **Unite BEFORE filleting (no dead-end fillet ledges):** Join primary structural forms (e.g., lofted horn + revolved hub/nose cone) into a single solid *before* applying perimeter or root fillets. Extend trim slopes cleanly past the mating surface (no sharp vertical-to-angled kinks right at the blend zone) so fillets wash cleanly into the barrel with zero flat triangular steps.
- [ ] **Smooth primary revolve transitions & planar boss tops:** Round sharp cylinder-to-cone corners inside the revolve sketch (e.g., `R = 15–25 mm` tangent arc) instead of leaving hard vertical creases. Recess flat bosses/spool posts cleanly inside curved outer walls so their top faces are 100% planar (never half-flat / half-curved).
- [ ] **Smooth tangent-continuous (`G1`) transitions:** Inspect all lofted/swept cheeks and junctions closely — eliminate hard unintended crease lines where curved hubs meet planar webs.
- [ ] **Clean pocket/channel transitions (zero stacked-box slivers):** Never stack a rectangular box cut onto a dipping circular pipe in a way that creates jagged stepped notches or hanging slivers; terminate channels straight and level at pocket walls or use a single tangent-blended transition.
- [ ] **Revolve seam placement:** Orient revolve sketch planes so the `360°` seam edge does not cross channel entries or fillets (e.g., sketch sleeve profiles on `XZ` rather than `XY` when channels enter at `Z = 0, Y = ±sleeve_r`).
- [ ] **Sliver face audit:** Inspect all faces with `area < 1.5 mm²` — flag any unintended planar steps or annular strips (e.g., `0.002 mm²` caps from a boolean chamfer tool starting flush with an existing wall instead of extending `0.05 mm` inward).
- [ ] **Micro-edge audit:** Inspect all edges with `length < 0.5 mm` — distinguish harmless `0.1 µm` 4-plane coaxial vertex splits (e.g., hex frustum + hex chamfer) from real broken geometry or leftover edges from deleted features.
- [ ] **G1 tangency & zero step faces at seams:** Where rebuilt sections join imported/existing geometry (e.g., swept channels meeting straight channels), verify `0` step faces (`normal = ±X` flats) and smooth `G1` tangent entry/exit.
- [ ] **Viewport hygiene (`.sc`):** Hide construction/reference sketches before saving so the model opens cleanly.

## 3. Wall Thickness & Manufacturing Rules (JLC3DP Reference)

| Process | Materials | JLC3DP Min Wall | JLC3DP Recommended Wall | TPKB Target & Key Feature Rules |
| :--- | :--- | :---: | :---: | :--- |
| **SLM Metal** | **Titanium TC4 (`Ti-6Al-4V`)** | `0.8 mm` *(high warning/warp risk)* | **`> 1.5 mm`** | **`> 1.20 mm` everywhere** (`≥ 1.50 mm` preferred on load-bearing/thermal-stress areas); min hole `1.0–2.0 mm` (`≤ 3:1` depth:dia); min column `2.0 mm`; mating clearance `0.2–0.5 mm`. |
| **SLM Metal** | **316L Stainless Steel** | `0.8 mm` | **`> 1.5 mm`** | **`≥ 0.80 mm`** acceptable for compact drill jigs/tooling (`≥ 1.20–1.50 mm` for structural parts). |
| **MJF Nylon** | **PA11-HP**, **PA12-HP** | `0.8–1.0 mm` | **`≥ 1.0 mm`** (`5×5 mm` span)<br>**`≥ 1.2 mm`** (`10×10 mm+` span) | **`≥ 1.20 mm`** on housings/caps/V-splitters to avoid warping & depowdering breakage; min hole `≥ 1.5 mm`; min column `≥ 2.0 mm`; emboss/engrave `≥ 0.8 × 0.8 mm`. |
| **SLS Nylon** | **PA12** (`3201PA-F`, `3301PA`) | `1.0 mm` | **`≥ 1.0 mm`** (`5×5 mm` span)<br>**`≥ 1.2 mm`** (`10×10 mm+` span) | **`≥ 1.00–1.20 mm`** on bar ends, with **`≥ 2.0 mm`** clearance between line channels and bolt/nut pockets; avoid `< 1.0 mm` walls due to shrinkage & depowdering risk. |
| **FDM (Home)** | **ASA / PETG** (Bambu X1C) | `1.2 mm` | **`≥ 1.6–2.0 mm`** (`4+` perimeters) | Design for **zero-support** print orientation (`Z = 0` flat base) and overhang angles `≤ 45°`. |

- [ ] **SLM Titanium (`Ti-6Al-4V` / TC4):** Verify **`> 1.20 mm` everywhere** (sleeves, O-ring groove floors, funnel throats, rim fillets to interior bores/cheeks, internal bolt pillars) and **`≥ 1.50 mm`** wherever geometry allows (JLC3DP recommended threshold).
- [ ] **SLM 316L Stainless (jigs/tooling):** Verify **`≥ 0.80 mm`** minimum wall thickness (JLC3DP SLM floor).
- [ ] **MJF (`PA11-HP` / `PA12-HP`) & SLS (`PA12` / `3301PA`):** Verify **`≥ 1.00 mm`** minimum (`≥ 1.20 mm` on spans `≥ 10 mm`, `≥ 1.5 mm` holes, `≥ 2.0 mm` columns/pins, `≥ 2.0 mm` clearance between bar-end line channels and bolt/nut pockets).
- [ ] **FDM (Bambu X1C ASA/PETG):** Design for **zero-support** print orientation, `≥ 1.6–2.0 mm` walls (`4+` perimeters), and overhang angles `≤ 45°`.
- [ ] **Automated thickness & interference checks:** Run `inspect.thickness` (`min: 1.0–1.2 mm`, `method: "ray"`) on every body (confirm `0` structural thin walls, and clear the overlay with `{clear: true}` before screenshots) and `inspect.interference` (`0` overlaps on multi-body parts).
- [ ] **Parametric resize test (`inspect.parameter_variants`):** For parametric `.sc` parts, verify clean rebuild (`ok: true`, `0` errors/warnings) across target tube sizes (e.g., `tube_od=24, tube_id=22`).
- [ ] **Powder drainage (SLM / SLS / MJF):** Cross-section every hollow pocket (`XY`, `XZ`, `YZ`) to confirm **zero sealed internal cavities** — every hollow volume must have an open drain path.

## 4. Fillets, Chamfers & Stress Relief
- [ ] **Line-contact openings (sheeting/depower holes & channels):** Use **constant rolling-ball fillets** (e.g., `R = 1.80 mm` on center hole rim) for uniform curvature and minimum line wear. Where a pipe breaks through a cylinder at a grazing `0°` teardrop angle or meets a 3-way recess corner (where rolling-ball fillets pinch or fail), use a continuous **`0.35–0.45 mm × 45°` chamfer** (`tangent_chain: true`) to break acute knife-edges cleanly.
- [ ] **Recessed pockets & embossed text:** Keep side pockets fully inside planar cheeks (never breaking into curved barrels), fillet both the inner floor (`R = 1.6 mm`) and outer perimeter rim (`R = 0.5 mm`), and re-verify raised/engraved text centering and fillet clearance after any pocket edit.
- [ ] **Interior stress-relief fillets:** Cross-section internal junctions (e.g., funnel-to-hub-bore cheeks) and add `R = 0.50 mm` fillets on sharp internal corners where load paths concentrate.
- [ ] **Exterior touch edges:** Add small `R = 0.3–0.5 mm` fillets or chamfers on exposed `90°` outer steps (e.g., hub outer shoulder), while keeping mating tube-seating roots crisp (`90°`).

## 5. Dimensional Fit, Symmetry & Hardware Matching
- [ ] **Carbon tube slip fit:** Verify sleeve OD vs tube ID clearance (`0.07–0.10 mm` diametral for `OD 22 / ID 20 mm` carbon tubes) and hub shoulder seating step.
- [ ] **Hole pattern & single-jig handedness (`inspect.holes`):**
  - Confirm `0.000°` normal deviation on every hole.
  - Verify exact axial pitch from the carbon tube cut end (`d = 14 / 28 / 42 mm`), `120°` angular spacing, and identical handedness across both center-piece sleeves (`180°` Z-rotational symmetry), bar ends, and drill jigs.
- [ ] **Dovetail O-ring groove (`docs/oring_groove_spec.md`):** Confirm `2.50 mm` mouth / `3.50 mm` floor (`~19°–20°` dovetail), `1.45–1.50 mm` radial depth (`R = 8.465 mm` SLM Ti / `R = 8.500 mm` SLS PA12), `R = 0.32 mm` fillets on all 4 corners, centered `3.20 mm` from sleeve tip with `0.50–0.70 mm × 45°` tip lead-in chamfer and `≥ 1.25 mm` Ti / `≥ 1.50 mm` PA12 wall over internal bore.
- [ ] **Unified `M2 × 20 mm` fastener anatomy (`docs/hole_geometry_spec.md`):** Confirm bore `Ø 2.20 mm` (`13.55–13.565 mm` straight), CSK `Ø 3.80 mm × 90°`, internal nut seat at **`r = -4.40 mm`** (`exact 3.00 mm` thread past nut), **`3.95 mm` AF hex at seat** (2 flats parallel to `X`) drafted outward at **`1.8°` per wall** (`→ 4.25 mm` AF at mouth), and **`0.80 mm × 45°` outer hex chamfer** match across center pieces and bar ends.

## 6. Visual Cross-Section Sign-Off
- [ ] Inspect **`YZ`** slices through the hub center (`X = 0`) and through each bolt-hole plane.
- [ ] Inspect **`XZ`** (`Y = 0`) and **`XY`** (`Z = 0`) full-length slices for hidden cavities, wall pinch points, and internal steps.
- [ ] Inspect close-up 3D renders (and **B-Rep Face Edges** in `CAD Inspect` mode) of all filleted openings, horn-to-hub/cone junctions, knot-pocket transitions, channel seams, bottom spool/recesses, side pockets/text, and hex pockets with sketches hidden — B-rep face edges expose grazing patches and zig-zag seams that smooth PBR shading hides.
