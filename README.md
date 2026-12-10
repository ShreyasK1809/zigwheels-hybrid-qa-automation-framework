# ZigWheels Hybrid QA Automation Framework

[![Java UI Automation CI](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml)

A Java 21 UI automation portfolio project for selected public workflows on [ZigWheels](https://www.zigwheels.com/), built with Selenium WebDriver, TestNG, Maven and Page Object Model (POM).

> **Verified evidence:** The six-test home/New Bikes suite passed in CI run 23. CI run 28 also passed all six tests and archived six genuine browser screenshots. A later Bike Comparison expansion exposed one brittle assertion against a dynamic model name; that test has been corrected and the full eight-test rerun is pending. See [execution status](docs/EXECUTION-STATUS.md).

## Technology stack
- Java 21
- Selenium WebDriver 4.54.0
- TestNG 7.12.0
- Maven
- Page Object Model
- GitHub Actions
- VS Code Java extension recommendations

## Project structure
```text
src/
  main/java/com/zigwheels/
    config/       Framework configuration
    driver/       Thread-local WebDriver factory
    pages/        Home, New Bikes and Bike Comparison page objects
  test/java/com/zigwheels/tests/
    BaseTest.java
    HomePageSmokeTest.java
    NavigationSmokeTest.java
    NewBikesListingTest.java
    BikeComparisonPageTest.java
docs/
  RECONNAISSANCE.md
  TEST-PLAN.md
  TEST-CASES.md
  TRACEABILITY-MATRIX.md
  EXECUTION-STATUS.md
test-data/
.github/workflows/ci.yml
.vscode/
pom.xml
testng.xml
```

## Current test coverage
- Home page availability, title and visible body.
- Presence of at least one labelled navigation link.
- New Bikes listing page reachability.
- Popular bikes content and model link presence.
- Browse-by-budget and browse-by-displacement sections.
- Quick Research, Compare Bikes and EMI Calculator content.
- Bike Comparison page reachability and visible selector controls.

## Prerequisites
- JDK 21
- Apache Maven 3.9+
- Google Chrome or Chromium
- Internet access for Maven dependency resolution and the public site

Selenium Manager attempts to resolve a compatible browser driver automatically. In restricted environments, install a compatible driver and configure it in PATH.

## Run locally
```bash
mvn clean test
```

Run with a visible browser:
```bash
mvn clean test -Dheadless=false
```

Override the site URL or wait timeout:
```bash
mvn clean test -DbaseUrl=https://www.zigwheels.com/ -Dtimeout=20
```

TestNG/Surefire reports are generated under target/surefire-reports/. Test screenshots are written to target/screenshots/ after every test method. GitHub Actions publishes both folders in a test-evidence artifact.

## VS Code
1. Install JDK 21 and Maven.
2. Open this repository folder in VS Code.
3. Install the recommended extensions when prompted.
4. Use Terminal → Run Task → Maven: clean test, or run mvn clean test in the integrated terminal.

## Test scope and responsible use
The tests are deliberately limited to low-volume, read-only public website checks. Do not bypass CAPTCHA, authentication, anti-bot controls, consent choices or rate limits. Do not run performance tests, access production databases, or probe private APIs without explicit authorization. If the site blocks automation, stop and record the case as BLOCKED.

Only automate features confirmed to exist on the live site. Locators may require maintenance as the site changes. Dynamic prices, availability and editorial content should not be asserted as fixed values.

## Test result definitions
| Status | Meaning |
|---|---|
| PASS | Executed and assertions passed |
| FAIL | Executed and an assertion failed |
| FIXED; awaiting rerun | Code was changed after a recorded failure; not yet validated |
| BLOCKED | An external or environment restriction prevented execution |
| NOT TESTED | Not executed |

See [Reconnaissance](docs/RECONNAISSANCE.md), [Test Plan](docs/TEST-PLAN.md), [Test Cases](docs/TEST-CASES.md) and [Traceability Matrix](docs/TRACEABILITY-MATRIX.md).

## Roadmap
- [x] Java 21 Maven project and TestNG suite
- [x] WebDriver factory, configuration and Page Object Model foundation
- [x] Home page and New Bikes listing smoke checks (6/6 pass)
- [x] Screenshot capture and CI evidence artifacts (6 images verified)
- [x] Public site reconnaissance and test documentation
- [x] Bike Comparison page object and tests added
- [ ] Verify corrected eight-test suite in CI
- [ ] Add Excel-driven test data, logging and HTML reporting
- [ ] Expand coverage to stable search/filter interactions

## Disclaimer
Independent learning and portfolio project. Not affiliated with, sponsored by, or endorsed by ZigWheels. Website content and behavior may change.
