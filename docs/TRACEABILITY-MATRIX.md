# Requirements Traceability Matrix

| Requirement / public user journey | Test case | Automation layer | Verified status |
|---|---|---|---|
| Public home page is reachable | ZW-UI-001 | HomePageSmokeTest | PASS (CI run 46) |
| Public page exposes labelled navigation | ZW-UI-002 | NavigationSmokeTest | PASS (CI run 46) |
| New Bikes listing page is reachable | ZW-BIKE-001 | NewBikesListingTest | PASS (CI run 46) |
| Popular bike cards/model links are present | ZW-BIKE-002 | NewBikesListingTest | PASS (CI run 46) |
| Browse-by-budget and displacement content is present | ZW-BIKE-003 | NewBikesListingTest | PASS (CI run 46) |
| Quick Research links are visible | ZW-BIKE-004 | NewBikesListingTest | PASS (CI run 46) |
| Bike Comparison page is reachable | ZW-COMP-001 | BikeComparisonPageTest | PASS (CI run 46) |
| Popular bike comparison section and selection controls are visible | ZW-COMP-002 | BikeComparisonPageTest | PASS (CI run 46) |

All eight scenarios are backed by the TestNG report and eight browser screenshots from CI run 46. These are read-only functional checks; they do not validate pricing accuracy or transactional business rules.
