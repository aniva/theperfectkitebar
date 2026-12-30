# Mandatory Adversarial CAD Verification Gate & Live Viewer Sync

Before presenting a finished or modified CAD part (`.sc`, `.step`, `.stl`) to the user or committing it to Git:
1. Spawn an independent `cad-adversary` subagent (via `define_subagent` + `invoke_subagent`) following `.agents/skills/cad-adversary/SKILL.md`.
2. Wait for its independent `PASS` / `FAIL` report based on fresh inspection of the saved files on disk (solid integrity, JLC3DP material minimum wall floor, through-hole daylight on all bolt/nut/rope bores, SLS internal junction fillets, `0.30 mm` bolt-head & hex-nut entry chamfers, sharp-corner & fillet audit across all views, knurl/surface-feature matching, orientation, and assembly interference).
3. If `cad-adversary` returns `FAIL`, fix every reported defect and re-verify until it returns `PASS`. Never hand over or commit an unverified CAD part.
4. **Immediate Live Viewer Push (`ai-box:8770`):** Immediately after committing & pushing verified `.step` files to `origin/main` (always `git pull --rebase origin main` before pushing so rules stay synced across agents):
   - Trigger `POST http://ai-box:8770/api/sync` on `ai-box`.
   - Pre-warm each modified `.step` file via `GET http://ai-box:8770/repo/<rel-path>`.
   - Include direct clickable `http://ai-box:8770/repo/<rel-path>` viewer links at the top of your handover response so the user can inspect and annotate the parts immediately.
