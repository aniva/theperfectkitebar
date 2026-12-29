# Mandatory Adversarial CAD Verification Gate

Before presenting a finished or modified CAD part (`.sc`, `.step`, `.stl`) to the user or committing it to Git:
1. Spawn an independent `cad-adversary` subagent (via `define_subagent` + `invoke_subagent`) following `.agents/skills/cad-adversary/SKILL.md`.
2. Wait for its independent `PASS` / `FAIL` report based on fresh inspection of the saved files on disk (solid integrity, JLC3DP material minimum wall floor, through-hole daylight on all bolt/nut/rope bores, sharp-corner & fillet audit across all views, orientation, and assembly interference).
3. If `cad-adversary` returns `FAIL`, fix every reported defect and re-verify until it returns `PASS`. Never hand over or commit an unverified CAD part.
