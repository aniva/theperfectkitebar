# Core Design Contracts (Do Not Break)

These invariants apply across all experimental `3-hole 120°` bar hardware components so every sleeve, tube, jig, and fastener mates identically without rework.

---

## 1. Target Carbon Tube & Sleeve Fit
- **Target Carbon Tube:** `OD 22.00 mm / ID 20.00 mm` (`1.00 mm` wall).
- **Center piece sleeve:** `OD 19.93 mm` (`0.07 mm` diametral slip fit).
- **Bar end sleeve:** `OD 19.90 mm` (`0.10 mm` diametral slip fit).
- **O-Ring Seal:** Both center piece and bar end sleeves use the gold-standard dovetail groove specified in [`oring_groove_spec.md`](oring_groove_spec.md).

## 2. Single-Jig 3-Hole `120°` Pattern (All 4 Tube Ends)
- **Axial spacing from the carbon-tube cut end:** **`14.0 / 28.0 / 42.0 mm`** (`14.0 mm` pitch).
- Hole 1 (`d = 14.0 mm`) always enters from **`0°` (`+Z`, straight UP)**; Holes 2 & 3 follow at `120°` increments with **`180°` Z-rotational symmetry** on the center piece so one triangular jig drills all 4 tube ends identically.
- Moving along `-X` from the tube cut end (`X = 0` on bar end, `X = -20` on center piece):
  - `d = 14 mm`: bolt entry `+Z` (`0°`)
  - `d = 28 mm`: bolt entry `(+0.866 Y, -0.5 Z)` (`+120°` / `240°`)
  - `d = 42 mm`: bolt entry `(-0.866 Y, -0.5 Z)` (`-120°` / `120°`)

## 3. Unified M2 Fastener Anatomy (Center Piece & Bar End)
Full dimensions and CAD construction details live in [`hole_geometry_spec.md`](hole_geometry_spec.md):
- `Ø 2.20 mm` clearance bore, `Ø 3.80 mm × 90°` (`0.80 mm` deep) countersink.
- Internal nut seat at **`r = +2.035 mm`** past centerline (`7.93 mm` bolt grip on center piece, `7.915 mm` on bar end).
- `3.70 mm` AF regular hex (2 flats parallel to `X`), drafted outward at **`2.50°`** per wall, with a **`45°` outer hex chamfer**.

## 4. Minimum Wall Thickness & Powder Drainage
- **Center piece & V-splitter (SLM Ti-6Al-4V):** **`> 1.20 mm` everywhere** (`≥ 1.24 mm` sleeve, `≥ 1.80 mm` center funnel).
- **Bar end (SLS PA12):** `≥ 1.30 mm` internal bolt pillars, `≥ 1.45 mm` curved channel casings, continuous hollow central bore from `X = -5 mm` dome out `X = -94 mm` rear (**zero trapped powder**).
- **Drill jigs:** `≥ 0.80 mm` for JLC3DP SLM 316L; zero-support upright print (`Z = 0`) for Bambu X1C FDM (ASA/PETG).
