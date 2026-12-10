package com.zigwheels.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private static final By BODY = By.tagName("body");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return driver.getTitle();
    }

    public boolean bodyIsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BODY)).isDisplayed();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
