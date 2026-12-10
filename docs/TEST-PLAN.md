# ZigWheels UI Automation Test Plan

## 1. Objective
Validate selected publicly accessible ZigWheels website journeys using low-volume Selenium UI checks. This is an independent portfolio exercise, not an authorized production assessment.

## 2. In-scope areas
- Public home page availability, title, body and visible navigation.
- New Bikes listing content and visible browse sections.
- Bike Comparison page heading, public comparison section and selection controls.
- Data-driven page title/content checks from an Excel workbook.
- Search/filter interactions only where controls are visible and usable without login, after their behavior is revalidated.

## 3. Out of scope
- CAPTCHA, login-protected or personal account journeys.
- Bypassing bot detection, rate limits, access controls or consent choices.
- Production API probing, database access, destructive actions and load/stress testing.
- Any feature not confirmed on the live website.

## 4. Test approach and framework
- Java 21, Selenium WebDriver, TestNG and Maven.
- Page Object Model separates page locators/interactions from test assertions.
- Apache POI reads public test inputs from XLSX and TestNG DataProvider supplies rows to tests.
- Explicit waits; avoid fixed sleeps where possible.
- ExtentReports listener records pass/fail/skip status and attaches browser screenshots.
- Log4j2 writes execution diagnostics to console and a rolling file.
- GitHub Actions runs the Maven suite and archives Surefire/TestNG reports, Extent HTML, logs and screenshots.
- Tests are independent and use read-only public journeys.

## 5. Entry criteria
- Java 21 and Maven available.
- Browser and compatible driver available.
- Website reachable and no access restriction blocks the test.
- Current locators and Excel test data reviewed against the live UI.

## 6. Exit criteria
- All selected scenarios have a recorded status.
- Failures include reproducible evidence where possible.
- Blocked and untested cases are not reported as passed.
- HTML report, logs and screenshots are attached to the run artifact.

## 7. Status definitions
| Status | Meaning |
|---|---|
| PASS | Executed and assertions passed |
| FAIL | Executed and assertion failed |
| BLOCKED | External or environment restriction prevented execution |
| NOT TESTED | Not executed |

## 8. Risks
Website markup, content, consent banners and anti-automation controls may change. Revalidate locators before each run and stop if the site presents a challenge or restriction. Prices, availability and specific popular comparison models are dynamic and should not be used as fixed assertions.
