# ZigWheels Hybrid QA Automation Framework

[![Java UI Automation CI](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml)

A Java 21 UI automation portfolio project for selected public workflows on [ZigWheels](https://www.zigwheels.com/). It combines Selenium WebDriver, TestNG, Maven, Page Object Model, Excel-driven test data, Extent Reports and Log4j2.

> **Latest verified run:** 10 tests passed, 0 failed, 0 errors and 0 skipped in [GitHub Actions run 71](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/runs/48635221035). The evidence artifact contains ten real browser screenshots, TestNG/Surefire reports, an Extent HTML report and Log4j logs.

## Technology stack
| Component | Technology |
|---|---|
| Language / runtime | Java 21 |
| UI automation | Selenium WebDriver 4.54.0 |
| Test runner | TestNG 7.12.0 |
| Build | Maven |
| Design | Page Object Model + data-driven testing |
| Excel data | Apache POI 6.0.0 |
| HTML reporting | ExtentReports 5.1.2 |
| Logging | Log4j2 2.26.1 |
| CI | GitHub Actions |
| IDE setup | VS Code Java extension recommendations |

## Architecture
See [Architecture](docs/ARCHITECTURE.md) for the responsibilities and execution flow of the framework layers.

## Project structure
```text
src/
  main/java/com/zigwheels/
    config/       Framework configuration
    driver/       Thread-local WebDriver factory and timeouts
    pages/        Home, New Bikes and Bike Comparison page objects
  test/java/com/zigwheels/
    reporting/    Extent TestNG listener
    tests/        Test classes and data providers
    utils/        Apache POI Excel reader
  test/resources/
    log4j2.xml
    testdata/public-pages.xlsx
docs/
  ARCHITECTURE.md
  RECONNAISSANCE.md
  TEST-PLAN.md
  TEST-CASES.md
  TRACEABILITY-MATRIX.md
  EXECUTION-STATUS.md
  EXCEL-TEST-DATA.md
.github/workflows/ci.yml
.vscode/
pom.xml
testng.xml
```

## Current test coverage
- Home page availability, title and visible body.
- Visible labelled navigation link.
- New Bikes listing reachability, popular bikes and browse sections.
- Quick Research, Compare Bikes and EMI Calculator content.
- Bike Comparison page reachability, popular comparison section and bike selectors.
- Excel-driven page title/content checks for the New Bikes and Bike Comparison pages.

## Prerequisites
- JDK 21
- Apache Maven 3.9+
- Google Chrome or Chromium
- Internet access for Maven dependency resolution and the public site

Selenium Manager attempts to resolve a compatible browser driver automatically. In restricted environments, install a compatible driver and configure it in PATH.

## Run locally
Run the full suite:
```bash
mvn clean test
```

Run with a visible browser:
```bash
mvn clean test -Dheadless=false
```

Override the base URL or timeout:
```bash
mvn clean test -DbaseUrl=https://www.zigwheels.com/ -Dtimeout=20
```

Use a different Excel workbook (it must contain the `PublicPages` worksheet with the documented columns):
```bash
mvn clean test -DtestDataFile=src/test/resources/testdata/public-pages.xlsx
```

## Generated evidence
| Output | Location |
|---|---|
| Surefire / TestNG reports | `target/surefire-reports/` |
| Extent HTML report | `target/extent-report/ExtentReport.html` |
| Selenium screenshots | `target/screenshots/` |
| Log4j execution log | `target/logs/automation.log` |

GitHub Actions uploads these outputs in the `test-evidence` artifact after each run, including failed runs.

## VS Code
1. Install JDK 21 and Maven.
2. Open this repository folder in VS Code.
3. Install the recommended extensions when prompted.
4. Use Terminal → Run Task → **Maven: clean test**, or run `mvn clean test` in the integrated terminal.

The repository is prepared for VS Code. Execution on the user's own desktop remains unverified because this chat does not have direct access to that desktop.

## Test scope and responsible use
The tests are deliberately limited to low-volume, read-only public website checks. Do not bypass CAPTCHA, authentication, anti-bot controls, consent choices or rate limits. Do not run performance tests, access production databases, or probe private APIs without explicit authorization. If the site blocks automation, stop and record the case as BLOCKED.

Only automate features confirmed to exist on the live site. Locators may require maintenance as the site changes. Dynamic prices, availability and editorial content should not be asserted as fixed values.

## Test result definitions
| Status | Meaning |
|---|---|
| PASS | Executed and assertions passed |
| FAIL | Executed and an assertion failed |
| BLOCKED | An external or environment restriction prevented execution |
| NOT TESTED | Not executed |

See [Test Plan](docs/TEST-PLAN.md), [Test Cases](docs/TEST-CASES.md), [Traceability Matrix](docs/TRACEABILITY-MATRIX.md) and [Execution Status](docs/EXECUTION-STATUS.md).

## Roadmap
- [x] Java 21 Maven framework and Page Object Model
- [x] Eight UI smoke checks across home, New Bikes and Bike Comparison
- [x] Excel-driven TestNG DataProvider with Apache POI
- [x] Extent HTML report and Log4j2 logging
- [x] Ten passing tests and ten browser screenshots in CI run 71
- [x] GitHub Actions evidence artifact and VS Code task setup
- [ ] Expand coverage to additional stable search/filter workflows
- [ ] Add more negative, boundary and accessibility checks where publicly testable
- [ ] Verify local VS Code execution on the target desktop

## Disclaimer
Independent learning and portfolio project. Not affiliated with, sponsored by, or endorsed by ZigWheels. Website content and behavior may change.
