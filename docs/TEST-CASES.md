# Test Case Catalogue

These cases are based on public pages and labels observed during read-only site reconnaissance. Page content and locators can change; revalidate before each test run.

| ID | Scenario | Expected result | Automation class | Verified status |
|---|---|---|---|---|
| ZW-UI-001 | Open the public home page | Page body and non-empty title are visible | HomePageSmokeTest | PASS (CI run 23) |
| ZW-UI-002 | Verify visible labelled navigation | At least one labelled link is visible | NavigationSmokeTest | PASS (CI run 23) |
| ZW-BIKE-001 | Open the public New Bikes listing | URL and title identify the New Bikes listing | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-002 | Verify popular bike content | Popular Bikes heading and a model link are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-003 | Verify browse categories | Budget and displacement sections are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-004 | Verify quick research links | Quick Research, Compare Bikes and EMI Calculator are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-COMP-001 | Open the public Bike Comparison page | URL, title and heading identify Compare Bikes | BikeComparisonPageTest | NOT TESTED |
| ZW-COMP-002 | Verify popular comparison examples | Popular Bikes Comparison and a public example are visible | BikeComparisonPageTest | NOT TESTED |

## Execution record
CI run 23 recorded six tests as passed, with no failures or skips. Bike Comparison scenarios were added after that run and remain NOT TESTED until their first CI report is inspected. See EXECUTION-STATUS.md for evidence links. If the site blocks automation, record BLOCKED with the reason.
