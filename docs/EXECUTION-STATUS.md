# Execution Status

## Verified CI run 23 — core six-test suite
[View GitHub Actions run 23](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632479030)

The archived TestNG report records:
- Tests run: 6
- Passed: 6
- Failed: 0
- Skipped: 0
- Elapsed time: 38.10 seconds

The six home-page and New Bikes checks all passed.

## Verified CI run 28 — screenshot capture
[View GitHub Actions run 28](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632784292) · [Download test-evidence artifact](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632784292/artifacts/16449397123)

The screenshot-enabled run completed successfully with 6 tests passed, 0 failed and 0 skipped. The artifact contains the TestNG reports plus six real browser screenshots (one for each test method). A representative screenshot shows the live New Bikes listing with its title, bike cards and browse-by-budget section.

## CI run 35 — Bike Comparison test diagnosis
[View GitHub Actions run 35](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632980616) · [Download failure evidence](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632980616/artifacts/16449760973)

The eight-test suite produced 7 passes and 1 failure. The failing assertion expected a specific model pair ("iQube S vs Chetak"). The captured screenshot showed that ZigWheels serves dynamic comparison content and displayed other models instead. The page itself loaded and the Popular Bikes Comparison section was visible. The test was corrected to assert stable page controls ("Add Bike 1" and "Add Bike 2") instead of a hard-coded model pair.

## Current validation matrix
| Area | Status | Evidence |
|---|---|---|
| Java 21 Maven build | PASS | CI run 28 |
| Home page and New Bikes tests | PASS (6/6) | CI run 23 and screenshot-enabled run 28 |
| Screenshot generation and artifact upload | PASS (6 screenshots) | CI run 28 |
| Bike Comparison page load | PASS | CI run 35 |
| Bike Comparison selectors assertion | FIXED; NOT YET RE-RUN | Correction committed after run 35 |
| Full eight-test suite after correction | NOT TESTED | Awaiting next CI run |
| Local VS Code execution on user's machine | NOT TESTED | No direct access to local desktop |

Use PASS, FAIL, BLOCKED or NOT TESTED consistently with TEST-PLAN.md. Never assert success without inspecting the matching TestNG report.
