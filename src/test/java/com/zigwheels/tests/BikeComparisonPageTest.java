package com.zigwheels.tests;

import com.zigwheels.pages.BikeComparisonPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BikeComparisonPageTest extends BaseTest {
    private BikeComparisonPage comparisonPage;

    @BeforeMethod
    public void openComparisonPage() {
        comparisonPage = new BikeComparisonPage(driver);
        comparisonPage.open();
    }

    @Test(description = "Verify the public Bike Comparison page is reachable")
    public void comparisonPageShouldLoad() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/bikes/comparison"),
                "Expected the public bike comparison URL");
        Assert.assertTrue(comparisonPage.pageTitle().contains("Compare Bikes"),
                "Page title should identify the Bike Comparison page");
        Assert.assertTrue(comparisonPage.containsVisibleText("Compare Bikes"),
                "Compare Bikes heading should be visible");
    }

    @Test(description = "Verify popular comparison content and bike selection controls")
    public void popularComparisonsShouldBeDisplayed() {
        Assert.assertTrue(comparisonPage.containsVisibleText("Popular Bikes Comparison"),
                "Popular Bikes Comparison section should be visible");
        Assert.assertTrue(comparisonPage.containsVisibleText("Add Bike 1"),
                "First bike selection control should be visible");
        Assert.assertTrue(comparisonPage.containsVisibleText("Add Bike 2"),
                "Second bike selection control should be visible");
    }
}
