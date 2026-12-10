package com.zigwheels.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ExtentTestListener implements ITestListener {
    private static final Logger LOGGER = LogManager.getLogger(ExtentTestListener.class);
    private static final Map<String, ExtentTest> TESTS = new ConcurrentHashMap<>();
    private static ExtentReports extent;

    private static synchronized ExtentReports report() {
        if (extent == null) {
            try {
                Path reportDirectory = Path.of("target", "extent-report");
                Files.createDirectories(reportDirectory);
                ExtentSparkReporter spark = new ExtentSparkReporter(
                        reportDirectory.resolve("ExtentReport.html").toString());
                spark.config().setDocumentTitle("ZigWheels QA Automation Results");
                spark.config().setReportName("ZigWheels UI Regression Report");
                spark.config().setTheme(Theme.STANDARD);

                extent = new ExtentReports();
                extent.attachReporter(spark);
                extent.setSystemInfo("Language", "Java 21");
                extent.setSystemInfo("Automation", "Selenium WebDriver + TestNG");
                extent.setSystemInfo("Build OS", System.getProperty("os.name"));
            } catch (Exception exception) {
                throw new IllegalStateException("Unable to initialize Extent Reports", exception);
            }
        }
        return extent;
    }

    private String testKey(ITestResult result) {
        return result.getMethod().getQualifiedName() + Arrays.deepToString(result.getParameters());
    }

    private ExtentTest test(ITestResult result) {
        String testId = result.getParameters().length > 0
                ? String.valueOf(result.getParameters()[0])
                : "";
        String displayName = result.getMethod().getMethodName()
                + (testId.isBlank() ? "" : " [" + testId + "]");
        return TESTS.computeIfAbsent(testKey(result),
                key -> report().createTest(displayName, result.getMethod().getDescription()));
    }

    @Override
    public void onStart(ITestContext context) {
        report();
        LOGGER.info("Starting TestNG suite: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        test(result).info("Test started");
        LOGGER.info("START: {}", testKey(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test(result).pass("Assertions passed");
        LOGGER.info("PASS: {}", testKey(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test(result).fail(result.getThrowable());
        LOGGER.error("FAIL: {}", testKey(result), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (result.getThrowable() == null) {
            test(result).skip("Skipped by TestNG");
        } else {
            test(result).skip(result.getThrowable());
        }
        LOGGER.warn("SKIP: {}", testKey(result));
    }

    @Override
    public void onFinish(ITestContext context) {
        attachScreenshots(context.getPassedTests().getAllResults());
        attachScreenshots(context.getFailedTests().getAllResults());
        attachScreenshots(context.getSkippedTests().getAllResults());
        report().flush();
        LOGGER.info("Finished TestNG suite: {}", context.getName());
    }

    private void attachScreenshots(Iterable<ITestResult> results) {
        for (ITestResult result : results) {
            String status = switch (result.getStatus()) {
                case ITestResult.SUCCESS -> "passed";
                case ITestResult.FAILURE -> "failed";
                case ITestResult.SKIP -> "skipped";
                default -> "unknown";
            };
            Path screenshot = screenshotFile(result, status);
            if (Files.isRegularFile(screenshot)) {
                try {
                    String reportRelativePath = "../screenshots/" + screenshot.getFileName();
                    test(result).addScreenCaptureFromPath(reportRelativePath);
                } catch (Exception exception) {
                    LOGGER.warn("Could not attach screenshot {}", screenshot, exception);
                }
            }
        }
    }

    private Path screenshotFile(ITestResult result, String status) {
        String methodName = result.getMethod().getMethodName()
                .replaceAll("[^a-zA-Z0-9._-]", "_");
        String testId = result.getParameters().length > 0
                ? String.valueOf(result.getParameters()[0]).replaceAll("[^a-zA-Z0-9._-]", "_")
                : "";
        String suffix = testId.isBlank() ? "" : "-" + testId;
        return Path.of("target", "screenshots", methodName + suffix + "-" + status + ".png");
    }
}
