# Test Case Catalogue

These cases are based on public pages and labels observed during read-only site reconnaissance. Page content and locators can change; revalidate before each test run.

| ID | Scenario | Expected result | Automation class | Current status |
|---|---|---|---|---|
| ZW-UI-001 | Open the public home page | Page body and non-empty title are visible | HomePageSmokeTest | PASS (CI run 23) |
| ZW-UI-002 | Verify visible labelled navigation | At least one labelled link is visible | NavigationSmokeTest | PASS (CI run 23) |
| ZW-BIKE-001 | Open the public New Bikes listing | URL and title identify the New Bikes listing | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-002 | Verify popular bike content | Popular Bikes heading and a model link are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-003 | Verify browse categories | Budget and displacement sections are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-BIKE-004 | Verify quick research links | Quick Research, Compare Bikes and EMI Calculator are visible | NewBikesListingTest | PASS (CI run 23) |
| ZW-COMP-001 | Open the public Bike Comparison page | URL, title and heading identify Compare Bikes | BikeComparisonPageTest | PASS (CI run 35) |
| ZW-COMP-002 | Verify popular comparison section and bike selectors | Section title and first/second bike controls are visible | BikeComparisonPageTest | FIXED; awaiting rerun |

## Execution record
CI run 23 recorded six tests as passed, with no failures or skips. CI run 35 executed the first eight-test suite: seven passed and one failed because the assertion depended on a specific comparison model name that changes with live content. The test has been updated to check stable section and selector labels. That correction has not yet been validated by a completed CI run.
