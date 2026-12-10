package com.zigwheels.tests;

import com.zigwheels.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSmokeTest extends BaseTest {

    @Test(description = "Verify the public ZigWheels home page responds with visible page content")
    public void homePageShouldLoadWithTitleAndBody() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.bodyIsVisible(), "Home page body should be visible");
        Assert.assertFalse(homePage.title().isBlank(), "Browser title should not be blank");
        Assert.assertTrue(homePage.currentUrl().startsWith("https://www.zigwheels.com"),
                "Browser should remain on the ZigWheels domain");
    }
}
