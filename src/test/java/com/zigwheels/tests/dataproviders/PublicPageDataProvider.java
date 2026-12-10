package com.zigwheels.tests.dataproviders;

import com.zigwheels.utils.ExcelDataReader;
import org.testng.annotations.DataProvider;

public class PublicPageDataProvider {
    private static final String DEFAULT_FILE = "src/test/resources/testdata/public-pages.xlsx";

    @DataProvider(name = "publicPageCases")
    public Object[][] publicPageCases() {
        String filePath = System.getProperty("testDataFile", DEFAULT_FILE);
        return ExcelDataReader.readRows(filePath, "PublicPages", 4);
    }
}
