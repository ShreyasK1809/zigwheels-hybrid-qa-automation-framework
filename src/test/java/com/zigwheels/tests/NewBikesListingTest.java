package com.zigwheels.tests;

import com.zigwheels.pages.NewBikesPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewBikesListingTest extends BaseTest {
    private NewBikesPage newBikesPage;

    @BeforeMethod
    public void openNewBikesListing() {
        newBikesPage = new NewBikesPage(driver);
        newBikesPage.open();
    }

    @Test(description = "Verify the public New Bikes listing page is reachable")
    public void newBikesPageShouldLoad() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/newbikes"),
                "Expected the New Bikes listing URL");
        Assert.assertTrue(newBikesPage.pageTitle().contains("New Bikes"),
                "Page title should identify the New Bikes listing");
    }

    @Test(description = "Verify popular bike listing content is present")
    public void popularBikeSectionShouldContainBikeInformation() {
        Assert.assertTrue(newBikesPage.containsVisibleText("Popular Bikes in India"),
                "Popular Bikes section should be visible");
        Assert.assertTrue(newBikesPage.hasVisibleBikeModelLink(),
                "A popular bike model should be available as a link");
    }

    @Test(description = "Verify the browse-by-budget and displacement sections are available")
    public void browseCategoriesShouldBeVisible() {
        Assert.assertTrue(newBikesPage.containsVisibleText("Browse Bikes By Budget"),
                "Browse by Budget section should be visible");
        Assert.assertTrue(newBikesPage.containsVisibleText("Browse Bikes By Displacement"),
                "Browse by Displacement section should be visible");
    }

    @Test(description = "Verify quick research links include comparison and EMI calculator")
    public void quickResearchOptionsShouldBeVisible() {
        Assert.assertTrue(newBikesPage.containsVisibleText("Quick Research"),
                "Quick Research section should be visible");
        Assert.assertTrue(newBikesPage.containsVisibleText("Compare Bikes"),
                "Compare Bikes option should be visible");
        Assert.assertTrue(newBikesPage.containsVisibleText("EMI Calculator"),
                "EMI Calculator option should be visible");
    }
}
