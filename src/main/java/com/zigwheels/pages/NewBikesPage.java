package com.zigwheels.pages;

import com.zigwheels.config.FrameworkConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NewBikesPage extends BasePage {
    private static final By BODY = By.tagName("body");

    public NewBikesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        String baseUrl = FrameworkConfig.baseUrl();
        driver.get(baseUrl.endsWith("/") ? baseUrl + "newbikes" : baseUrl + "/newbikes");
        wait.until(ExpectedConditions.visibilityOfElementLocated(BODY));
    }

    public String pageTitle() {
        return driver.getTitle();
    }

    public String visiblePageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BODY)).getText();
    }

    public boolean containsVisibleText(String expectedText) {
        return visiblePageText().contains(expectedText);
    }

    public boolean hasVisibleBikeModelLink() {
        return driver.findElements(By.xpath("//a[normalize-space()='Hero Splendor Plus']"))
                .stream()
                .anyMatch(element -> {
                    try {
                        return element.isDisplayed();
                    } catch (RuntimeException ignored) {
                        return false;
                    }
                });
    }
}
