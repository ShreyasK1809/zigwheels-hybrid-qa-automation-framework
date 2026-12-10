# Execution Status

## Latest verified CI run — run 71
[View GitHub Actions run 71](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48635221035) · [Download test evidence](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48635221035/artifacts/16450387922)

The archived Maven Surefire and TestNG reports record:
- Tests run: 10
- Passed: 10
- Failed: 0
- Errors: 0
- Skipped: 0
- Surefire test-suite time: 67.145 seconds
- TestNG suite duration: approximately 65.86 seconds

All ten test methods/data-provider invocations passed. The uploaded artifact contains ten Selenium PNG screenshots, TestNG/Surefire reports, an Extent HTML report and the Log4j execution log.

## Verified test results
| ID | Scenario | Result |
|---|---|---|
| ZW-UI-001 | Home page title and visible body | PASS |
| ZW-UI-002 | At least one visible labelled navigation link | PASS |
| ZW-BIKE-001 | New Bikes listing URL and title | PASS |
| ZW-BIKE-002 | Popular Bikes content and model link | PASS |
| ZW-BIKE-003 | Browse-by-budget and displacement sections | PASS |
| ZW-BIKE-004 | Quick Research, Compare Bikes and EMI Calculator | PASS |
| ZW-COMP-001 | Bike Comparison page URL, title and heading | PASS |
| ZW-COMP-002 | Popular comparison section and Add Bike 1/Add Bike 2 controls | PASS |
| ZW-DATA-001 | Excel-driven New Bikes title/content validation | PASS |
| ZW-DATA-002 | Excel-driven Bike Comparison title/content validation | PASS |

## Reporting and logging checks
- The Extent HTML report was generated at `target/extent-report/ExtentReport.html`.
- The report includes screenshot links for the test invocations.
- Log4j2 wrote the execution trace to `target/logs/automation.log`.
- The CI artifact contains all ten PNG files plus the HTML/XML reports and log.

## Historical defects and fixes
1. Bike Comparison test initially expected a hard-coded comparison model pair. The site served different live content, so the assertion was changed to validate stable section and selector labels. It subsequently passed in CI run 50.
2. An initial Excel workbook blob upload was corrupted. It caused the data-provider setup to fail before test execution. The workbook was replaced with a compact, validated XLSX file, and both data-driven rows passed in run 71.

## Current validation matrix
| Area | Status | Evidence |
|---|---|---|
| Java 21 compilation and Maven build | PASS | CI run 71 |
| Home, New Bikes and Bike Comparison UI suite | PASS (8/8) | TestNG report, CI run 71 |
| Excel workbook reading with Apache POI | PASS (2/2 data rows) | TestNG report, CI run 71 |
| Combined suite | PASS (10/10) | TestNG report, CI run 71 |
| Screenshot capture | PASS (10 images) | Artifact, CI run 71 |
| Extent HTML report | PASS | Artifact, CI run 71 |
| Log4j2 file logging | PASS | Artifact, CI run 71 |
| Local VS Code execution on user's machine | NOT TESTED | No direct access to local desktop |

Use PASS, FAIL, BLOCKED or NOT TESTED consistently with TEST-PLAN.md. Never assert success without inspecting the matching TestNG report.
