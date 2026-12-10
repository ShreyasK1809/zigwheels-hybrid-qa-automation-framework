# Execution Status

## Verified CI execution — run 23
[View GitHub Actions run 23](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48632479030)

The archived TestNG report records:
- Tests run: 6
- Passed: 6
- Failed: 0
- Skipped: 0
- Reported test-set elapsed time: 38.10 seconds

| Test case | Scenario | Result |
|---|---|---|
| ZW-UI-001 | Home page title and visible body | PASS |
| ZW-UI-002 | At least one visible labelled navigation link | PASS |
| ZW-BIKE-001 | New Bikes listing URL and title | PASS |
| ZW-BIKE-002 | Popular Bikes content and model link | PASS |
| ZW-BIKE-003 | Browse-by-budget and displacement sections | PASS |
| ZW-BIKE-004 | Quick Research, Compare Bikes and EMI Calculator | PASS |

## Browser screenshots
Screenshot capture was added to BaseTest and the CI workflow now uploads reports plus PNG files as a test-evidence artifact. The first completed run using this feature must be inspected before screenshot generation is marked PASS.

## New tests pending validation
Two read-only Bike Comparison checks have been added to the TestNG suite. They remain NOT TESTED until a CI run containing these changes completes and its TestNG report is inspected.

## Current validation matrix
| Area | Status | Evidence |
|---|---|---|
| Java 21 Maven build | PASS | CI run 23 |
| Home page smoke scenarios | PASS (2/2) | TestNG report, CI run 23 |
| New Bikes listing scenarios | PASS (4/4) | TestNG report, CI run 23 |
| Combined verified suite | PASS (6/6) | TestNG report, CI run 23 |
| Screenshot artifact generation | NOT TESTED | Awaiting first completed screenshot-enabled run |
| Bike Comparison scenarios | NOT TESTED | Awaiting next CI report |
| Local VS Code execution on user's machine | NOT TESTED | No direct access to local desktop |

Use PASS, FAIL, BLOCKED or NOT TESTED consistently with TEST-PLAN.md. A successful build alone does not prove uninspected scenarios passed.
