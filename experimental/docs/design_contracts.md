# Core Design Contracts (Do Not Break)

These invariants apply across all experimental `3-hole 120°` bar hardware components so every sleeve, tube, jig, and fastener mates identically without rework. If an approved design decision updates any invariant below, update this file and all downstream specs in the same commit.

---

## 1. Target Carbon Tube & Sleeve Fit
- **Target Carbon Tube:** `OD 22.00 mm / ID 20.00 mm` (`1.00 mm` wall).
- **Center piece sleeve (SLM Ti):** `OD 19.93 mm` (`R = 9.965 mm`, `0.07 mm` diametral slip fit; straight `ID 17.45 mm` / `R = 8.725 mm` main bore).
- **Bar end sleeve (SLS PA12):** `OD 19.90 mm` (`R = 9.950 mm`, `0.10 mm` diametral slip fit).
- **Unified Outer Shoulder & Flush Heat-Shrink Step (Center Pieces & Bar End):** Both center pieces (`v3`, `v4_split`) and the native bar end (`v3_native`, `hub_r = tube_od / 2 + 0.85`) share an identical **`OD 23.70 mm` (`R = 11.85 mm`)** outer shoulder — giving an exact **`0.85 mm` radial wall step** (`+1.70 mm` on Ø) above the `OD 22.00 mm` carbon tube for flush heat-shrink grip tubing — with a **crisp `90°` outer shoulder edge (no outer shoulder fillet)** so the cut end of the heat-shrink butts cleanly with zero V-groove gap.
- **O-Ring Seal:** Both center piece and bar end sleeves use the gold-standard dovetail groove (`16.0 × 2.0 mm` NBR O-ring) specified in [`oring_groove_spec.md`](oring_groove_spec.md).

## 2. Single-Jig 3-Hole `120°` Pattern (All 4 Tube Ends)
- **Axial spacing from the carbon-tube cut end:** **`14.0 / 28.0 / 42.0 mm`** (`14.0 mm` pitch, `13.0 mm` from Hole 3 to sleeve tip on `55.0 mm` center-piece sleeves).
- Hole 1 (`d = 14.0 mm`) always enters from **`0°` (`+Z`, straight UP)**; Holes 2 & 3 follow at `120°` increments with **`180°` Z-rotational symmetry** on the center piece so one triangular jig drills all 4 tube ends identically.
- Moving outboard from the tube cut end (`X = 0` on bar end, `X = ±20.0 mm` on `40 mm` `v3` center piece, `X = ±22.5 mm` on `45 mm` `v4_split` center piece — shown below along `-X`):
  - `d = 14 mm`: bolt entry `+Z` (`0°`)
  - `d = 28 mm`: bolt entry `(+0.866 Y, -0.5 Z)` (`240°` on `-X` center sleeve / `+120°` on bar end & `+X` center sleeve)
  - `d = 42 mm`: bolt entry `(-0.866 Y, -0.5 Z)` (`120°` on `-X` center sleeve / `+240°` on bar end & `+X` center sleeve)

## 3. Unified `M2 × 20 mm` Fastener & Short Nut-Saddle Anatomy (Center Pieces & Bar End)
Full dimensions and CAD construction details live in [`hole_geometry_spec.md`](hole_geometry_spec.md) Section 5 — unified across `v3`, `v4_split`, and the Native `v3` Bar End so **one single bolt SKU (`12× M2 × 20 mm` DIN 965 + `12× M2` DIN 934 hex nuts)** builds the entire bar:
- `Ø 2.20 mm` clearance bore, `Ø 3.80 mm × 90°` (`0.80 mm` deep) countersink.
- Internal nut seat at **`r = -4.40 mm`** on the nut-pocket side of centerline (`14.365 mm` bolt grip from OD on center pieces, `14.350 mm` on bar end → **exact `3.00 mm` exposed thread past a `1.60 mm` M2 nut** with bolt tip safely inside sleeve OD).
- **`3.95 mm` AF** regular hex at seat (2 flats parallel to `X`, `-0.05 mm` light-tap press fit), drafted outward at **`1.8°` per wall** (`→ 4.25 mm` AF at mouth) with a **`0.80 mm × 45°` outer hex chamfer**.

- **Unified Internal Bolt-Boss Architecture (SLM Ti vs. SLS/MJF PA12):** Both center pieces and the native bar end use the same **streamlined drafted-hex nut saddle + slim cylindrical bolt column** (`0.85 mm` shelf step between hex inradius and cylinder radius), scaled to each material's wall floor:
  - **SLM Titanium (`v3` / `v4_split`, `≥ 1.20 mm` floor):** `Ø 4.70 mm` bolt column (`1.25 mm` wall) + `6.40 mm` AF `1.8°`-drafted hex boss from `r = -3.15 mm` (`1.25 mm` backing roof, `1.26 mm` hex wall). Internal boss root fillets are **not required** on Ti-6Al-4V (`~900 MPa` yield leaves huge static margin).
  - **SLS / MJF PA12 (Bar End `v3_native`, `≥ 1.50 mm` floor):** **`Ø 5.30 mm`** bolt column (`boss_cyl_dia = 5.3`, `1.55 mm` wall) + **`7.00 mm` AF** `1.8°`-drafted hex boss from `r = -2.85 mm` (`boss_hex_af = 7.0`, `1.55 mm` backing roof, `1.57 mm` uniform hex wall), **plus mandatory structural root fillets on all 3 slim bolt columns:** **`R = 1.0 mm`** at the cylinder-to-inner-bore anchor (`BossCylBoreRootFillet`) and **`R = 0.80 mm`** at the cylinder-to-hex step (`BossCylHexStepFillet`). Hex-to-bore base fillets are intentionally omitted (stubby hex sits directly against the `3.00 mm` outer sleeve wall).

## 4. Minimum Wall Thickness & Powder Drainage
- **Center pieces & V-splitter (SLM Ti-6Al-4V):** **`> 1.20 mm` everywhere** (`≥ 1.24 mm` sleeve, `≥ 1.265 mm` under O-ring groove, `≥ 1.80 mm` center funnel).
- **Bar end (SLS / MJF PA12):** **`≥ 1.50 mm` minimum wall floor** (`inspect.thickness(min=1.50)` → `below_min: 0`): `≥ 1.55 mm` internal bolt bosses, `1.55 mm` rear sleeve (`bore_rear_r = sleeve_r - 1.55`), `1.55 mm` curved channel casings (`channel_dia + 3.1`), `1.55 mm` radial / `1.60 mm` axial rear knot pocket walls, `1.55 mm` rear `180°` U-turn arch (`Ø 7.30 / Ø 4.20 mm`), `1.50 mm` wall under O-ring groove, and continuous hollow central bore from `X = -5 mm` dome out through the open `±Y` crescent windows around the rear U-turn arch (**zero trapped powder**).
- **Drill jigs:** `≥ 0.80 mm` for JLC3DP SLM 316L; zero-support upright print (`Z = 0`) for home FDM (ASA/PETG).
- **SLS / MJF PA11 & PA12 line-bearing & structural parts (e.g., bar stopper, swivel cap):** **`≥ 1.50 mm` minimum wall floor everywhere** (`inspect.thickness(min=1.50)` → `below_min: 0`), and **`≥ 3.00 mm`** for thin loops/straps exposed to high-speed sliding Dyneema lines so rope friction cannot wear through the wall.

## 5. Edge Finishing, Fillets & Pre-Handover Sharp-Corner Audit (Mandatory)
Every CAD part **must** pass a sharp-corner inspection before handover or commit — never ship a part with accidental sharp edges introduced by boolean cuts or feature reordering:
- **SLS/MJF Internal Junction Fillets (Mandatory for Strength):** Every internal junction (roof-to-skirt walls, standoff/boss/chute/rib roots, internal cavities) must be filleted with the maximum radius that does not impede assembly: **`R = 1.0 mm`** ideal for `90°` internal angles, **`R = 2.0 mm`** ideal for obtuse (`> 90°`) angles, and max fitting (e.g. **`R = 0.20–0.50 mm`**) for acute (`< 90°`) narrow angles.
- **Generous fillets for strength & aesthetics:** Apply root fillets (`R ≥ 1.0 mm`) at every protruding feature junction (loops, bosses, knobs, ribs, arches) to eliminate stress risers and blend parts seamlessly.
- **Line-contact fillets everywhere rope touches plastic or metal:** Every bore exit, port, loop rim, channel lip, and saddle edge touched by Dyneema sheeting, center, or safety lines must be generously filleted (`R ≥ 0.70 mm` on bores, `R ≥ 1.0–1.25 mm` on strap/loop rims) with smooth C1/C2 transitions and zero kinks.
- **Knurls & surface features match body geometry:** All knurling flutes/grips must extend proportionally to match the full straight surface span of the body whenever height or shape changes.
- **Fastener-entry lead-in chamfers (Mandatory):** Every round bolt-head counterbore AND every hex-nut pocket mouth must carry a **`0.30 mm × 45°` entry chamfer** (or larger where specified, e.g. `0.80 mm` on SLM Ti M2 hex saddles) for clean fastener insertion and zero sharp rim burrs.
- **Pre-handover sharp-edge audit:** Before delivering any revised STEP/STL, explicitly inspect all views (top, front, back, cutaway) and topology for unfilleted sharp corners — especially around boolean cutouts and transitions — and apply a fillet or chamfer to every non-functional sharp edge (only intentional mating edges such as the `90°` heat-shrink shoulder step in Section 1 remain crisp).
