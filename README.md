# ZigWheels Hybrid QA Automation Framework

[![Java UI Automation CI](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/ShreyasK1809/zigwheels-hybrid-qa-automation-framework/actions/workflows/ci.yml)

A Java 21 UI automation portfolio project for selected public workflows on [ZigWheels](https://www.zigwheels.com/), built with Selenium WebDriver, TestNG, Maven and Page Object Model (POM).

> **Execution status:** Framework structure and initial smoke scenarios are committed. They have not yet been executed in a browser/CI environment, so no PASS result is claimed. See [execution status](docs/EXECUTION-STATUS.md).

## Technology stack
- Java 21
- Selenium WebDriver 4
- TestNG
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
    pages/        Page objects and reusable page behavior
  test/java/com/zigwheels/tests/
    BaseTest.java
    HomePageSmokeTest.java
    NavigationSmokeTest.java
docs/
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

TestNG/Surefire reports are generated under `target/surefire-reports/`.

## VS Code
1. Install JDK 21 and Maven.
2. Open this repository folder in VS Code.
3. Install the recommended extensions when prompted.
4. Use Terminal → Run Task → **Maven: clean test**, or run `mvn clean test` in the integrated terminal.

## Test scope and responsible use
The initial checks are deliberately limited to low-volume, read-only public website smoke tests. Do not bypass CAPTCHA, authentication, anti-bot controls, consent choices or rate limits. Do not run performance tests, access production databases, or probe private APIs without explicit authorization. If the site blocks automation, stop and record the case as BLOCKED.

Only automate features confirmed to exist on the live site. Locators may require maintenance as the site changes.

## Test result definitions
| Status | Meaning |
|---|---|
| PASS | Executed and assertions passed |
| FAIL | Executed and an assertion failed |
| BLOCKED | An external or environment restriction prevented execution |
| NOT TESTED | Not executed |

See [Test Plan](docs/TEST-PLAN.md), [Test Cases](docs/TEST-CASES.md) and [Traceability Matrix](docs/TRACEABILITY-MATRIX.md).

## Roadmap
- [x] Java 21 Maven project and TestNG suite
- [x] WebDriver factory, configuration and initial page objects
- [x] Initial smoke tests
- [x] Test plan, catalogue and traceability matrix
- [x] GitHub Actions workflow and VS Code settings
- [ ] Execute locally and in CI; attach genuine run evidence
- [ ] Add stable live-site page objects and further scenarios after reconnaissance
- [ ] Add Excel-driven data, structured logging and HTML reporting after initial suite validation

## Disclaimer
Independent learning and portfolio project. Not affiliated with, sponsored by, or endorsed by ZigWheels. Website content and behavior may change.
