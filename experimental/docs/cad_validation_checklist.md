# CAD Model Validation Checklist (SLM Ti / SLS PA12 / FDM Parts)

Use this checklist before exporting final `.step` files for manufacturing (JLC3DP SLM 316L/Ti-6Al-4V, SLS PA12, or FDM).

---

## 1. Solid Integrity & STEP Round-Trip
- [ ] **Single closed solid:** Confirm `body_count == 1` (or expected assembly count) and `closed == true`, `0` open shells, `0` faces missing outer bounds.
- [ ] **Zero timeline errors/warnings:** Every feature in the timeline rebuilds cleanly with `error: null` and `warning: null`.
- [ ] **Fresh-session STEP round-trip (`finalize_part`):** Re-open the exported `.step` in a fresh session and confirm exact volume agreement (`< 0.5%`), bounding-box agreement (`< 0.1 mm`), and identical closed-solid count.

## 2. Topology Cleanliness (Slivers, Micro-Edges & Seams)
- [ ] **Sliver face audit:** Inspect all faces with `area < 1.5 mm²` — flag any unintended planar steps or annular strips (e.g., `0.002 mm²` caps from a boolean chamfer tool starting flush with an existing wall instead of extending `0.05 mm` inward).
- [ ] **Micro-edge audit:** Inspect all edges with `length < 0.5 mm` — distinguish harmless `0.1 µm` 4-plane coaxial vertex splits (e.g., hex frustum + hex chamfer) from real broken geometry or leftover edges from deleted features.
- [ ] **G1 tangency & zero step faces at seams:** Where rebuilt sections join imported/existing geometry (e.g., swept channels meeting straight channels), verify `0` step faces (`normal = ±X` flats) and smooth `G1` tangent entry/exit.
- [ ] **Viewport hygiene (`.sc`):** Hide construction/reference sketches before saving so the model opens cleanly.

## 3. Wall Thickness & Manufacturing Rules
- [ ] **SLM Titanium (Ti-6Al-4V):** Minimum wall thickness **`> 1.20 mm` everywhere** (sleeves, O-ring groove floors, funnel throats, rim fillets to interior bores/cheeks, internal bolt pillars).
- [ ] **SLM 316L Stainless (jigs/tooling):** Minimum wall thickness **`≥ 0.80 mm`** (JLC3DP SLM limit).
- [ ] **SLS PA12 (bar ends):** Minimum wall thickness **`≥ 1.00–1.20 mm`**, with **`≥ 2.0 mm`** clearance between line channels and bolt/nut pockets.
- [ ] **FDM (Bambu X1C ASA/PETG):** Design for **zero-support** print orientation, `≥ 1.6–2.0 mm` walls (`4+` perimeters), and overhang angles `≤ 45°`.
- [ ] **Powder drainage (SLM / SLS):** Cross-section every hollow pocket (`XY`, `XZ`, `YZ`) to confirm **zero sealed internal cavities** — every hollow volume must have an open drain path.

## 4. Fillets, Chamfers & Stress Relief
- [ ] **Line-contact openings (sheeting/depower holes & channels):** Use **constant rolling-ball fillets** (e.g., `R = 1.80 mm` on center hole rim, `R = 0.50 mm` on bar-end channel rims) for uniform curvature and minimum line wear.
- [ ] **Interior stress-relief fillets:** Cross-section internal junctions (e.g., funnel-to-hub-bore cheeks) and add `R = 0.50 mm` fillets on sharp internal corners where load paths concentrate.
- [ ] **Exterior touch edges:** Add small `R = 0.3–0.5 mm` fillets or chamfers on exposed `90°` outer steps (e.g., hub outer shoulder), while keeping mating tube-seating roots crisp (`90°`).

## 5. Dimensional Fit, Symmetry & Hardware Matching
- [ ] **Carbon tube slip fit:** Verify sleeve OD vs tube ID clearance (`0.07–0.10 mm` diametral for `OD 22 / ID 20 mm` carbon tubes) and hub shoulder seating step.
- [ ] **Hole pattern & single-jig handedness (`inspect.holes`):**
  - Confirm `0.000°` normal deviation on every hole.
  - Verify exact axial pitch from the carbon tube cut end (`d = 14 / 28 / 42 mm`), `120°` angular spacing, and identical handedness across both center-piece sleeves (`180°` Z-rotational symmetry), bar ends, and drill jigs.
- [ ] **Unified fastener anatomy:** Confirm bore `Ø 2.20 mm`, CSK `Ø 3.80 mm × 90°`, nut seat depth (`r = +2.035 mm`), `3.70 mm` AF hex (2 flats parallel to `X`), `2.5°` outward draft, and `45°` outer hex chamfer match across all mating parts.

## 6. Visual Cross-Section Sign-Off
- [ ] Inspect **`YZ`** slices through the hub center (`X = 0`) and through each bolt-hole plane.
- [ ] Inspect **`XZ`** (`Y = 0`) and **`XY`** (`Z = 0`) full-length slices for hidden cavities, wall pinch points, and internal steps.
- [ ] Inspect close-up 3D renders of all filleted openings, channel seams, and hex pockets with sketches hidden.
