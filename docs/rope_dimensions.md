# Rope Splicing & Cutting Dimensions Companion Guide

This document serves as the companion guide to the unified [Interactive Rope Splicing & Sizing Calculator](https://raw.githack.com/aniva/theperfectkitebar/main/docs/rope_calculator.html). It explains the routing physics, splicing guidelines, and mathematical models for building a premium, custom kiteboarding control bar.

The system parameters are classified into three main groups to match the labeling on the interactive routing schematic:
- **Group A (Sheeting Rope & Throw)**: Main sheeting line specs, throw length, loop ends, and tail lengths.
- **Group B (Hardware & Trim Geometry)**: Control bar, cleat, block dimensions, and system adjustment travel distances.
- **Group C (Rigging & Splicing)**: Splicing shrinkage factors, leader line adjustments, and pigtail sizing targets.

---

## 1. System Components & Routing

### Desired Throw `(A1)`
The **Throw** is the single line running from the control bar center up to the cleat. It defines the physical range of depower available by sliding the bar.
* **Range**: 40 cm to 70 cm (default is 65 cm).
* **Formula Impact**: A longer throw increases the raw sheeting line length by twice the throw length (due to the 2:1 loop design above the cleat) and increases the length of the chafe sleeve.

### Sheeting Line Diam. `(A2)`
The diameter of the primary sheeting line (4.0mm Dyneema). Fixed at `0.4 cm`.

### Splice Loop Length `(A3)`
The finished splice loop length stitched at the bottom of the sheeting line to anchor it to the quick release. Fixed at `4 cm`.

### Depower Line Tail `(A4)`
The tail of the sheeting line exiting the left side of the cleat, ending with a cylindrical blue pull handle. Fixed at `9 cm` for grip and leverage.

---

### Bar Diameter `(B1)`
The outer diameter of the hollow carbon control bar (21 mm, 22 mm, 23 mm, or 24 mm). It guides the leader lines inside the bar ends.

### Cleat & V-Splitter Trim `(B2, B3, B4)`
The **Cleat Base** secures the sheeting line at the top of the throw, while the **V-Splitter** redirects the sheeting line back down to the cleat (2:1 pulley-free trim loop) and exits through the **Trim Stopper** knob.
* **Cleat Length (B2)**: Fixed at `6 cm`.
* **Cleat Width (B3)**: Fixed at `1 cm`.
* **Cleat Holes (B4)**: Fixed at `4` routing holes.

### Depower Move [Cleat to V-Splitter] `(B7)`
The **Depower Move** represents the physical distance between the Cleat Base (B2) and the V-Splitter when fully extended. It determines the maximum adjustment travel of the trim system.
* **Range**: 10 cm to 50 cm (default is 25 cm).

### Depower Ratio `(B8)`
The **Depower Ratio** is the 2:1 mechanical advantage of the trim adjustment loop between the Cleat and the V-Splitter. Fixed at `1/2`.

---

#### Splicing Specs & Adjustable Parameters `(Group C)`
These parameters are adjustable via left-right sliders in the main calculator:
* **Splicing Shrinkage**: General shrinkage rate applied to any splice. Range `10%` to `30%` (default `20%`).
* **Bury Ratio**: General bury length multiplier. Range `40x` to `60x` rope diameter (default `50x`).
* **Leader Adjustment (C2)**: Adjustment span for leader lines. Range `20` to `50` cm (default `30` cm).
* **Power Pigtail Adjustment**: Front line trim adjuster span. Range `10` to `30` cm (default `20` cm). Pigtail Finished Length (C4) must always be at least 20cm longer than this.
* **Pigtail Finished Length (C4)**: Raw base finished target length. Range `30` to `50` cm (default `40` cm). Must always be at least 20cm longer than the Power Pigtail Adjustment.

---

## 2. Splicing Formulas Reference

These formulas are implemented dynamically in the [Interactive Calculator](https://raw.githack.com/aniva/theperfectkitebar/main/docs/rope_calculator.html):

### Sheeting Line Sizing
* **Required Rope Length**:
  $$\text{Required Length} = (\text{Throw} \times 2) + \frac{\text{Depower Move}}{\text{Depower Ratio}} + \text{Line Tail} + \text{Splice Loop} - 7.5\text{ cm}$$
  * *Example (65cm Throw, 25cm Move)*: $(65 \times 2) + (25 / 0.5) + 9 + 4 - 7.5 = 185.5\text{ cm}$

### Steering Leader & Safety Line Sizing
* **Leader Line Required Rope Length**:
  $$\text{Leader Required} = (\text{Throw} + \text{Depower Move} + \text{Leader Adjustment}) \times (1 + \text{Splicing Shrinkage}) + \text{Leader Adjustment}$$
  * *Example (65cm Throw, 25cm Move, 30cm Leader Adjustment, 20% Splicing Shrinkage)*: $(65 + 25 + 30) \times (1 + 0.20) + 30 = 174.0\text{ cm}$
* **Safety Line Required Rope Length**:
  $$\text{Safety Required} = \text{Sheeting Required} - \text{Depower Move}$$
  * *Example (185.5cm Sheeting, 25cm Move)*: $185.5 - 25 = 160.5\text{ cm}$

### Steering & Power Pigtails
* **Splicing Bury**: $\text{Bury} = \text{Rope Diameter} \times \text{Bury Ratio}$
  * *Example (0.30 cm Rope Diameter for 24mm Bar OD, 50x Bury Ratio)*: $0.30 \times 50 = 15.0\text{ cm}$
  * *Example (0.25 cm Rope Diameter for 22mm Bar OD, 50x Bury Ratio)*: $0.25 \times 50 = 12.5\text{ cm}$
* **Steering Pigtail (Loop-to-Loop)**:
  $$\text{Steering Pigtail} = \text{Finished Length} + 2 \times \text{Bury} \times (1 + \text{Splicing Shrinkage}) + \text{Loop Knot Length} + \text{Pigtail Loop Length}$$
  * *Example (40cm Finished Length, 15cm Bury, 20% Splicing Shrinkage, 4cm Knot, 3.5cm Loop)*: $40 + 2 \times 15 \times 1.20 + 4 + 3.5 = 83.5\text{ cm}$
* **Power Pigtail (Adjustable Loop-to-Knot)**:
  $$\text{Power Pigtail (Adjustable)} = \text{Finished Length} + 2 \times \text{Bury} \times (1 + \text{Splicing Shrinkage}) + \text{Power Adjustment} + \text{Pigtail Loop Length}$$
  * *Example (40cm Finished Length, 15cm Bury, 20% Splicing Shrinkage, 20cm Power Adjustment, 3.5cm Loop)*: $40 + 2 \times 15 \times 1.20 + 20 + 3.5 = 99.5\text{ cm}$

### Chafe Sleeve & Safety Line
* **Chafe Sleeve Required Length**:
  $$\text{Chafe Sleeve} = \text{Throw} + \text{Depower Move} + \text{Splice Loop} + 3\text{ cm}$$
  * *Example (65cm Throw, 25cm Move)*: $65 + 25 + 4 + 3 = 97.0\text{ cm}$
* **Safety Line**: Straight 2.5mm or 3.0mm Dyneema line with a welded stainless steel ring for the safety leash, passing directly through the swivel and bar center (no bungee).

---

## 3. Recommended Build Procedure

1. **Calculate & Cut**: Enter your desired throw and depower move in the [Interactive Calculator](https://raw.githack.com/aniva/theperfectkitebar/main/docs/rope_calculator.html) to obtain your custom target lengths.
2. **Sheeting Line & Chafe Sleeve**:
   * Splice the loop at the swivel end of the 4.0mm sheeting line and cover the working section with the ID 4–6mm chafe sleeve.
   * Feed the line through the swivel, bar center, cleat base, V-splitter, and back down through the cleat with the trim stopper knob.
   * Cut the excess line once the finished length is reached, leaving a 9 cm tail.
3. **Safety Line & Leaders**:
   * Splice the straight safety line with the metal safety-leash ring and route it through the swivel cap and bar center up to the V-splitter.
   * Splice the adjustable steering leader loops at the target finished dimensions.
4. **Pigtail Rigging**:
   * Splice loops at both ends of the steering pigtails (loop-to-loop connection).
   * Splice the power pigtails with adjustable loops on one end and stopper knots on the other.
