package com.amazon.automation.listeners;

import com.amazon.automation.config.DriverFactory;
import com.amazon.automation.utils.LoggerUtil;
import com.amazon.automation.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private final LoggerUtil log = new LoggerUtil(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("Test Suite started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Test Suite finished: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("Test started: " + getTestMethodName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("Test passed: " + getTestMethodName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("Test failed: " + getTestMethodName(result), result.getThrowable());

        // Capture screenshot on failure
        ScreenshotUtil.captureScreenshot(DriverFactory.getDriver());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("Test skipped: " + getTestMethodName(result));
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.warn("Test failed but within success %: " + getTestMethodName(result));
    }

    private String getTestMethodName(ITestResult result) {
        return result.getMethod().getMethodName();
    }
}