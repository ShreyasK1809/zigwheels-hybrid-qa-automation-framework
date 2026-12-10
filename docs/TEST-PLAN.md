# ZigWheels UI Automation Test Plan

## 1. Objective
Validate selected publicly accessible ZigWheels website journeys using low-volume Selenium UI checks. This is an independent portfolio exercise, not an authorized production assessment.

## 2. In-scope candidate areas
The following are candidates only and must be rechecked against the live site before automation:
- Home page availability and page title.
- Primary navigation visibility and navigation destinations.
- Public vehicle listing pages.
- Search/filter interactions only where controls are visible and usable without login.

## 3. Out of scope
- CAPTCHA, login-protected or personal account journeys.
- Bypassing bot detection, rate limits, access controls or consent choices.
- Production API probing, database access, destructive actions and load/stress testing.
- Any feature not confirmed on the live website.

## 4. Test approach
- Java 21, Selenium WebDriver, TestNG and Maven.
- Page Object Model for locators and interactions.
- Explicit waits; avoid fixed sleeps where possible.
- Tests should be independent and use read-only public journeys.
- Capture browser screenshots on failures where the environment permits.

## 5. Entry criteria
- Java 21 and Maven available.
- Browser and compatible driver available.
- Website reachable and no access restriction blocks the test.
- Current locators reviewed against the live UI.

## 6. Exit criteria
- All selected scenarios have a recorded status.
- Failures include reproducible evidence where possible.
- Blocked and untested cases are not reported as passed.

## 7. Status definitions
| Status | Meaning |
|---|---|
| PASS | Executed and assertions passed |
| FAIL | Executed and assertion failed |
| BLOCKED | External or environment restriction prevented execution |
| NOT TESTED | Not executed |

## 8. Risks
Website markup, content, consent banners and anti-automation controls may change. Revalidate locators before each run and stop if the site presents a challenge or restriction.
