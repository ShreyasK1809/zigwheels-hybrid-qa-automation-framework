# ZigWheels Public Site Reconnaissance

**Reviewed:** 11 December 2026  
**Source:** Public pages on https://www.zigwheels.com/  
**Method:** Read-only inspection of publicly rendered page content. No login, CAPTCHA bypass, private API calls or high-volume requests were performed.

## Confirmed public areas
- Home page includes a car/bike search entry, News & Reviews, New Cars, New Bikes, Scooters and More navigation sections.
- Home page provides car browse-by categories such as budget, brand, fuel type, transmission and seating capacity. Bikes have budget, brand and displacement categories.
- New Bikes page is publicly reachable at /newbikes.
- New Bikes page visibly contains Popular Bikes, Latest Bikes and Upcoming Bikes sections.
- New Bikes page includes Browse Bikes By Budget, Browse Bikes By Displacement and Browse Bikes By Body Style sections.
- Quick Research area on the New Bikes page includes Compare Bikes and EMI Calculator links.
- Bike comparison and used-car pages are publicly linked from the home-page navigation.

## Initial automation priority
1. Home page title/body and navigation smoke checks.
2. New Bikes listing reachability and read-only content checks.
3. Bike comparison landing page presence and read-only checks, after the New Bikes suite stabilizes.
4. Search/filter interactions only after visible control labels and expected behavior are revalidated against the live UI.

## Limitations
This reconnaissance captures publicly rendered page content rather than a guaranteed stable DOM contract. Selectors must be rechecked in a real browser before adding complex interactions. Prices, inventory and editorial content are dynamic and should not be asserted as fixed data.
