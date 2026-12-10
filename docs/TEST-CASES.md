# Test Case Catalogue

These cases are based on public pages and labels observed during read-only site reconnaissance. Page content and locators can change; revalidate before each test run.

| ID | Scenario | Expected result | Automation class | Verified status |
|---|---|---|---|---|
| ZW-UI-001 | Open the public home page | Page body and non-empty title are visible | HomePageSmokeTest | PASS (CI run 17) |
| ZW-UI-002 | Verify visible labelled navigation | At least one labelled link is visible | NavigationSmokeTest | PASS (CI run 17) |
| ZW-BIKE-001 | Open the public New Bikes listing | URL and title identify the New Bikes listing | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-002 | Verify popular bike content | Popular Bikes heading and a model link are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-003 | Verify browse categories | Budget and displacement sections are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-004 | Verify quick research links | Quick Research, Compare Bikes and EMI Calculator are visible | NewBikesListingTest | PASS (CI run 23) |

## Execution record
CI run 17 recorded the first two home-page smoke cases as passed. CI run 23 recorded all six cases as passed with no failures or skips. See EXECUTION-STATUS.md for links to the run reports. Keep screenshots and reports from CI as the evidence source. If the site blocks automation, record BLOCKED with the reason.
