# Test Case Catalogue

These cases are based on public pages and labels observed during read-only site reconnaissance. Page content and locators can change; revalidate before each test run.

| ID | Scenario | Expected result | Automation class | Verified status |
|---|---|---|---|---|
| ZW-UI-001 | Open the public home page | Page body and non-empty title are visible | HomePageSmokeTest | PASS (CI run 71) |
| ZW-UI-002 | Verify visible labelled navigation | At least one labelled link is visible | NavigationSmokeTest | PASS (CI run 71) |
| ZW-BIKE-001 | Open the public New Bikes listing | URL and title identify the New Bikes listing | NewBikesListingTest | PASS (CI run 71) |
| ZW-BIKE-002 | Verify popular bike content | Popular Bikes heading and a model link are visible | NewBikesListingTest | PASS (CI run 71) |
| ZW-BIKE-003 | Verify browse categories | Budget and displacement sections are visible | NewBikesListingTest | PASS (CI run 71) |
| ZW-BIKE-004 | Verify quick research links | Quick Research, Compare Bikes and EMI Calculator are visible | NewBikesListingTest | PASS (CI run 71) |
| ZW-COMP-001 | Open the public Bike Comparison page | URL, title and heading identify Compare Bikes | BikeComparisonPageTest | PASS (CI run 71) |
| ZW-COMP-002 | Verify popular comparison section and bike selectors | Section title and first/second bike controls are visible | BikeComparisonPageTest | PASS (CI run 71) |
| ZW-DATA-001 | Load New Bikes page using Excel row | Page title includes New Bikes and body includes Popular Bikes in India | DataDrivenPublicPageTest | PASS (CI run 71) |
| ZW-DATA-002 | Load Bike Comparison using Excel row | Page title includes Compare Bikes and body includes Popular Bikes Comparison | DataDrivenPublicPageTest | PASS (CI run 71) |

## Execution record
GitHub Actions run 71 recorded ten passed invocations, no failures and no skips. The evidence artifact contains ten screenshots, TestNG/Surefire reports, Extent HTML report and Log4j2 logs. The two data-driven cases are read from `src/test/resources/testdata/public-pages.xlsx`.
