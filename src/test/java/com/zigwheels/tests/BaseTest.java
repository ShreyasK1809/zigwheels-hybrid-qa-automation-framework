package com.zigwheels.tests;

import com.zigwheels.config.FrameworkConfig;
import com.zigwheels.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.get(FrameworkConfig.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            captureScreenshot(result);
        } finally {
            DriverFactory.quitDriver();
        }
    }

    private void captureScreenshot(ITestResult result) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return;
        }

        String methodName = result.getMethod().getMethodName()
                .replaceAll("[^a-zA-Z0-9._-]", "_");
        String testId = result.getParameters().length > 0
                ? String.valueOf(result.getParameters()[0]).replaceAll("[^a-zA-Z0-9._-]", "_")
                : "";
        String suffix = testId.isBlank() ? "" : "-" + testId;
        String status = switch (result.getStatus()) {
            case ITestResult.SUCCESS -> "passed";
            case ITestResult.FAILURE -> "failed";
            case ITestResult.SKIP -> "skipped";
            default -> "unknown";
        };

        Path screenshotDirectory = Path.of("target", "screenshots");
        Path screenshotFile = screenshotDirectory.resolve(methodName + suffix + "-" + status + ".png");

        try {
            Files.createDirectories(screenshotDirectory);
            Files.write(screenshotFile, screenshotDriver.getScreenshotAs(OutputType.BYTES));
            System.out.println("Screenshot saved: " + screenshotFile);
        } catch (IOException | RuntimeException exception) {
            System.err.println("Could not capture screenshot for " + methodName
                    + ": " + exception.getMessage());
        }
    }
}
