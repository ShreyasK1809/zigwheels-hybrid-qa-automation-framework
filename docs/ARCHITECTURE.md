# Framework Architecture

## Design
The framework combines Page Object Model with data-driven testing. Page-specific operations remain in page objects, while TestNG classes express test scenarios and Apache POI supplies reusable test rows from Excel.

## Component responsibilities

| Layer | Location | Responsibility |
|---|---|---|
| Configuration | `config/FrameworkConfig.java` | Base URL, headless mode and wait timeout from system properties/environment |
| Driver | `driver/DriverFactory.java` | Thread-local Chrome WebDriver creation, browser options and explicit timeout setup |
| Page objects | `pages/` | Page-level navigation and readable page queries |
| Test base | `tests/BaseTest.java` | Browser lifecycle and per-invocation screenshots |
| Test classes | `tests/` | TestNG assertions for observed public page behavior |
| Data provider | `tests/dataproviders/` | Converts Excel test rows into TestNG invocations |
| Excel utility | `utils/ExcelDataReader.java` | Reads and validates XLSX worksheet rows using Apache POI |
| Reporting | `reporting/ExtentTestListener.java` | Creates Extent HTML results, outcome details and screenshot links |
| Logging | `test/resources/log4j2.xml` | Console and rolling-file logging |
| CI | `.github/workflows/ci.yml` | Builds/runs Maven tests and uploads evidence artifacts |

## Execution flow
```text
GitHub Actions / Local Maven
            |
            v
       TestNG Suite
            |
       +----+------------------+
       |                       |
       v                       v
    BaseTest              DataProvider
       |                       |
       v                       v
 DriverFactory           ExcelDataReader
       |                       |
       v                       v
 Chrome WebDriver       XLSX test rows
       |                       |
       +-----------+-----------+
                   |
                   v
             Test classes
                   |
                   v
             Page objects
                   |
                   v
          Public ZigWheels pages
                   |
        +----------+-----------+
        |          |           |
        v          v           v
    Screenshots  Log4j2   Extent Reports
        |          |           |
        +----------+-----------+
                   |
                   v
            CI evidence artifact
```

## Design constraints
- Test coverage targets only public, read-only workflows.
- Locators and expected visible text must be rechecked against the current site.
- No CAPTCHA, login, anti-bot, rate-limit or access-control bypass.
- Test data must not contain secrets or personal information.
- Dynamic prices, availability and model-pair examples are not stable assertions.
- PASS is recorded only for executed assertions that succeeded. BLOCKED and NOT TESTED remain distinct.
