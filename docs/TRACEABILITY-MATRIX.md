# Requirements Traceability Matrix

| Requirement / public user journey | Test case | Automation layer | Verified status |
|---|---|---|---|
| Public home page is reachable | ZW-UI-001 | HomePageSmokeTest | PASS (CI run 23) |
| Public page exposes labelled navigation | ZW-UI-002 | NavigationSmokeTest | PASS (CI run 23) |
| New Bikes listing page is reachable | ZW-BIKE-001 | NewBikesListingTest | PASS (CI run 23) |
| Popular bike cards/model links are present | ZW-BIKE-002 | NewBikesListingTest | PASS (CI run 23) |
| Browse-by-budget and displacement content is present | ZW-BIKE-003 | NewBikesListingTest | PASS (CI run 23) |
| Quick Research links are visible | ZW-BIKE-004 | NewBikesListingTest | PASS (CI run 23) |
| Bike Comparison page is reachable | ZW-COMP-001 | BikeComparisonPageTest | NOT TESTED |
| Popular bike comparison examples are visible | ZW-COMP-002 | BikeComparisonPageTest | NOT TESTED |

The referenced CI executions are linked in EXECUTION-STATUS.md. Newly committed comparison scenarios must remain NOT TESTED until the latest TestNG report is checked.
