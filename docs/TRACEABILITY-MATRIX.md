# Requirements Traceability Matrix

| Requirement / public user journey | Test case | Automation layer | Verified status |
|---|---|---|---|
| Public home page is reachable | ZW-UI-001 | HomePageSmokeTest | PASS (CI run 71) |
| Public page exposes labelled navigation | ZW-UI-002 | NavigationSmokeTest | PASS (CI run 71) |
| New Bikes listing page is reachable | ZW-BIKE-001 | NewBikesListingTest | PASS (CI run 71) |
| Popular bike cards/model links are present | ZW-BIKE-002 | NewBikesListingTest | PASS (CI run 71) |
| Browse-by-budget and displacement content is present | ZW-BIKE-003 | NewBikesListingTest | PASS (CI run 71) |
| Quick Research links are visible | ZW-BIKE-004 | NewBikesListingTest | PASS (CI run 71) |
| Bike Comparison page is reachable | ZW-COMP-001 | BikeComparisonPageTest | PASS (CI run 71) |
| Popular bike comparison section and selection controls are visible | ZW-COMP-002 | BikeComparisonPageTest | PASS (CI run 71) |
| Excel-driven New Bikes title/content checks | ZW-DATA-001 | PublicPageDataProvider + ExcelDataReader | PASS (CI run 71) |
| Excel-driven Bike Comparison title/content checks | ZW-DATA-002 | PublicPageDataProvider + ExcelDataReader | PASS (CI run 71) |

All ten scenarios are backed by the TestNG report and screenshot evidence from CI run 71. These are read-only UI checks; they do not validate live price correctness, checkout or transactional business rules.
