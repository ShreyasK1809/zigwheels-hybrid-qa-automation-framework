# Requirements Traceability Matrix

| Requirement / public user journey | Test case | Automation layer | Status |
|---|---|---|---|
| Public home page is reachable | ZW-UI-001 | HomePageSmokeTest | PASS (CI run 17) |
| Public page exposes labelled navigation | ZW-UI-002 | NavigationSmokeTest | PASS (CI run 17) |
| New Bikes listing page is reachable | ZW-BIKE-001 | NewBikesListingTest | NOT TESTED |
| Popular bike cards/model links are present | ZW-BIKE-002 | NewBikesListingTest | NOT TESTED |
| Browse-by-budget and displacement content is present | ZW-BIKE-003 | NewBikesListingTest | NOT TESTED |
| Quick research links are visible | ZW-BIKE-004 | NewBikesListingTest | NOT TESTED |

The initial two smoke tests are backed by the archived TestNG report from GitHub Actions run 17. All additional cases remain NOT TESTED until validated by CI.
