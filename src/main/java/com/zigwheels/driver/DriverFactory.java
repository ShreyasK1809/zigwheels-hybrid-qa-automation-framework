package com.zigwheels.driver;

import com.zigwheels.config.FrameworkConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ThreadGuard;

import java.time.Duration;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (FrameworkConfig.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000", "--disable-notifications");

        WebDriver rawDriver = new ChromeDriver(options);
        rawDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
        rawDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        rawDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        WebDriver guardedDriver = ThreadGuard.protect(rawDriver);
        DRIVER.set(guardedDriver);
        return guardedDriver;
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver has not been initialized. Call createDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
