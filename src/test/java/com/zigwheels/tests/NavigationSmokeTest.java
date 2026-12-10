package com.zigwheels.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationSmokeTest extends BaseTest {

    @Test(description = "Verify that the page exposes at least one visible navigation link")
    public void pageShouldExposeVisibleNavigation() {
        var navigationLinks = driver.findElements(By.cssSelector("a[href]"));
        long visibleLinks = navigationLinks.stream().filter(element -> {
            try {
                return element.isDisplayed() && !element.getText().isBlank();
            } catch (RuntimeException ignored) {
                return false;
            }
        }).count();

        Assert.assertTrue(visibleLinks > 0,
                "Expected at least one visible, labelled link on the public page");
    }
}
