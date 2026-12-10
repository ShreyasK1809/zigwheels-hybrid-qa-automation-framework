package com.zigwheels.tests;

import com.zigwheels.config.FrameworkConfig;
import com.zigwheels.tests.dataproviders.PublicPageDataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataDrivenPublicPageTest extends BaseTest {
    private static final Logger LOGGER = LogManager.getLogger(DataDrivenPublicPageTest.class);

    @Test(
            dataProvider = "publicPageCases",
            dataProviderClass = PublicPageDataProvider.class,
            description = "Validate multiple public ZigWheels pages using Excel test data"
    )
    public void publicPageShouldMatchExcelExpectations(
            String testId,
            String relativePath,
            String expectedTitle,
            String expectedContent
    ) {
        String baseUrl = FrameworkConfig.baseUrl();
        String normalizedBaseUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
        String normalizedPath = relativePath.startsWith("/")
                ? relativePath.substring(1)
                : relativePath;
        String targetUrl = normalizedBaseUrl + normalizedPath;

        LOGGER.info("Starting data-driven scenario {} for {}", testId, targetUrl);
        driver.get(targetUrl);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FrameworkConfig.timeoutSeconds()));
        wait.until(ExpectedConditions.titleContains(expectedTitle));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), expectedContent));

        Assert.assertTrue(driver.getTitle().contains(expectedTitle),
                "Page title did not contain expected text for " + testId);
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains(expectedContent),
                "Page content did not contain expected text for " + testId);

        LOGGER.info("Completed data-driven scenario {}", testId);
    }
}
