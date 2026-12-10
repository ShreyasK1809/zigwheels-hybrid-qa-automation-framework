# ZigWheels Hybrid QA Automation Framework

A Java 21 UI automation portfolio project for selected public workflows on [ZigWheels](https://www.zigwheels.com/), using Selenium WebDriver, TestNG, Maven and the Page Object Model (POM).

> **Status:** Repository bootstrap. No test execution or pass status is claimed in this commit. Test scope and evidence will be added after the live workflows are inspected and tests are executed.

## Stack

- Java 21, Selenium WebDriver, TestNG, Maven
- Page Object Model with reusable driver, wait and configuration utilities
- Planned extensions: Apache POI (test data), Extent Reports, Log4j2 and GitHub Actions

## Scope

The suite will cover only workflows verified as publicly accessible on the live site, such as navigation, vehicle listings, search and filters where available. Page objects will contain UI interactions; TestNG classes will contain scenarios and assertions. Test data, reports and evidence will be kept separate from test logic.

## Responsible testing

This project is for low-volume functional UI testing. It will not bypass CAPTCHA, authentication, anti-bot controls or rate limits, and will not access private systems or production databases. API, database and performance testing will be added only for explicitly authorized systems and environments. If automation is blocked, the affected scenario will be marked **BLOCKED**, not passed.

## Planned structure

```text
src/
  main/java/       config, driver, pages, utils
  test/java/       tests, listeners
test-data/
test-output/
docs/              test plan, cases, traceability matrix
.github/workflows/
.vscode/
pom.xml
testng.xml
README.md
```

## Build and execution

A Java 21 JDK and Maven are required. The exact setup and browser-driver instructions will be documented with the executable project configuration. Intended command:

```bash
mvn clean test
```

## Result conventions

| Status | Meaning |
|---|---|
| PASS | Executed and all assertions passed. |
| FAIL | Executed and one or more assertions failed. |
| BLOCKED | Could not proceed due to an environment or external restriction. |
| NOT TESTED | Not executed. |

## Roadmap

- [ ] Inspect current public site workflows and define verified scope.
- [ ] Add Maven configuration and Java 21 setup.
- [ ] Implement driver factory, configuration and page base.
- [ ] Add verified page objects and TestNG scenarios.
- [ ] Add Excel data support, logging and HTML reporting.
- [ ] Document test plan, test cases, traceability and defects.
- [ ] Add CI workflow and VS Code setup.
- [ ] Execute tests and publish genuine reports and screenshots.

## Disclaimer

Independent learning and portfolio project; not affiliated with or endorsed by ZigWheels. Website behavior may change.
