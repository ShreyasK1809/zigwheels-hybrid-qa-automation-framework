# Test Case Catalogue

These cases are based on public pages and labels observed during read-only site reconnaissance. Page content and locators can change; revalidate before each test run.

| ID | Scenario | Expected result | Automation class | Status |
|---|---|---|---|---|
| ZW-UI-001 | Open the public home page | Page body and non-empty title are visible | HomePageSmokeTest | PASS (CI run 17) |
| ZW-UI-002 | Verify visible labelled navigation | At least one labelled link is visible | NavigationSmokeTest | PASS (CI run 17) |
| ZW-BIKE-001 | Open the public New Bikes listing | URL and title identify the New Bikes listing | NewBikesListingTest | NOT TESTED |
| ZW-BIKE-002 | Verify popular bike content | Popular Bikes heading and a model link are visible | NewBikesListingTest | NOT TESTED |
| ZW-BIKE-003 | Verify browse categories | Budget and displacement sections are visible | NewBikesListingTest | NOT TESTED |
| ZW-BIKE-004 | Verify quick research links | Quick Research, Compare Bikes and EMI Calculator are visible | NewBikesListingTest | NOT TESTED |

## Execution record
Only the two home-page smoke cases have been executed in the archived TestNG report so far. Do not mark new cases PASS until their CI run completes and the TestNG report is inspected. If the site blocks automation, record BLOCKED with the reason. If content changes, revise the case to match the current live UI instead of inventing behavior.
