package com.amazon.automation.pages;

import com.amazon.automation.config.DriverFactory;
import com.amazon.automation.config.ConfigManager;
import com.amazon.automation.utils.LoggerUtil;
import com.amazon.automation.utils.ScreenshotUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected LoggerUtil log;
    protected ConfigManager config;

    // Constructor
    public BasePage() {
        this.driver = DriverFactory.getDriver();
        this.config = ConfigManager.getInstance();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.getExplicitWait()));
        this.log = new LoggerUtil(getClass());
    }

    // Wait and click
    protected void click(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
            log.info("Clicked on element: " + locator);
        } catch (Exception e) {
            log.error("Failed to click on element: " + locator, e);
            ScreenshotUtil.captureScreenshot(driver);
            throw e;
        }
    }

    // Wait and type
    protected void type(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
            log.info("Typed '" + text + "' into element: " + locator);
        } catch (Exception e) {
            log.error("Failed to type into element: " + locator, e);
            ScreenshotUtil.captureScreenshot(driver);
            throw e;
        }
    }

    // Get text
    protected String getText(By locator) {
        try {
            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
            log.info("Got text '" + text + "' from element: " + locator);
            return text;
        } catch (Exception e) {
            log.error("Failed to get text from element: " + locator, e);
            ScreenshotUtil.captureScreenshot(driver);
            throw e;
        }
    }

    // Check if element is displayed
    protected boolean isDisplayed(By locator) {
        try {
            boolean displayed = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
            log.info("Element displayed: " + locator + " = " + displayed);
            return displayed;
        } catch (TimeoutException e) {
            log.warn("Element not visible: " + locator);
            return false;
        } catch (Exception e) {
            log.error("Error checking display status for element: " + locator, e);
            ScreenshotUtil.captureScreenshot(driver);
            throw e;
        }
    }

    // Check if multiple elements are visible
    protected boolean areAllElementsVisible(By locator) {
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
            boolean allVisible = elements.stream().allMatch(WebElement::isDisplayed);
            log.info("All elements visible for locator " + locator + ": " + allVisible);
            return allVisible;
        } catch (Exception e) {
            log.warn("Some elements not visible: " + locator);
            return false;
        }
    }

    // Navigate to URL
    public void navigateTo(String url) {
        driver.get(url);
        log.info("Navigated to URL: " + url);
    }

    // Navigate to base URL
    public void navigateToBaseUrl() {
        driver.get(config.getBaseUrl());
        log.info("Navigated to base URL: " + config.getBaseUrl());
    }

    // Get page title
    public String getPageTitle() {
        String title = driver.getTitle();
        log.info("Page title: " + title);
        return title;
    }

    protected void switchToNewTab(String parentWindow) {
        try {
            // Wait until new tab is opened
            wait.until(driver -> driver.getWindowHandles().size() > 1);

            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(parentWindow)) {
                    driver.switchTo().window(windowHandle);
                    log.info("Switched to new tab: " + windowHandle);
                    return;
                }
            }

            throw new RuntimeException("No new tab found after click!");

        } catch (Exception e) {
            log.error("Failed to switch to new tab", e);
            throw e;
        }
    }
}