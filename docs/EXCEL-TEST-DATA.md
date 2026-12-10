# Excel Test Data Guide

## Workbook location
`src/test/resources/testdata/public-pages.xlsx`

## Worksheet schema
The workbook must contain a worksheet named `PublicPages` with a header row and four columns in this order:

| Column | Description | Example |
|---|---|---|
| testId | Unique scenario ID; used in logs and screenshot filenames | ZW-DATA-001 |
| path | Public path relative to the configured base URL | newbikes |
| expectedTitle | Text expected in the browser title | New Bikes |
| expectedContent | Stable visible text expected in the page body | Popular Bikes in India |

The header row is skipped. Every non-empty data row must contain all four values. Blank rows are ignored.

## Current sample rows
| testId | path | expectedTitle | expectedContent |
|---|---|---|---|
| ZW-DATA-001 | newbikes | New Bikes | Popular Bikes in India |
| ZW-DATA-002 | bikes/comparison | Compare Bikes | Popular Bikes Comparison |

## How execution works
1. TestNG invokes `PublicPageDataProvider`.
2. `ExcelDataReader` uses Apache POI to read the `PublicPages` worksheet.
3. Each workbook row becomes a separate invocation of `DataDrivenPublicPageTest`.
4. Selenium opens the target page and checks the title and stable page text.
5. The test listener records the result in Extent Reports; BaseTest stores a uniquely named screenshot for each data row.

## Run with a different workbook
```bash
mvn clean test -DtestDataFile=path/to/your-workbook.xlsx
```

The alternate workbook must keep the same worksheet name and column order. Use only public, non-sensitive test inputs. Do not put credentials, personal data, customer information, access tokens or private URLs in the workbook.

Avoid dynamic prices, dates, inventory counts and frequently changing model pairs as fixed expected values.
