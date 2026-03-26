package com.amazon.automation.pages;

import com.amazon.automation.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultsPage extends BasePage {

    private final WaitUtil waitUtil;

    // Locators
    private final By searchResultsList = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
    private final By productTitleInResults = By.cssSelector("h2 > span.a-color-state.a-text-bold");
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By searchButton = By.id("nav-search-submit-button");
    private final By logo = By.id("nav-logo-sprites");
    private final By cartIcon = By.id("nav-cart");
    private final By filtersPanel = By.id("s-refinements");
    private final By sortByDropdown = By.id("s-result-sort-select");

    // Constructor
    public SearchResultsPage() {
        super();
        this.waitUtil = new WaitUtil();
    }

    // Validate full Search Results Page UI
    public boolean validateResultsDisplayed() {
        boolean logoVisible = isDisplayed(logo);
        boolean searchBoxVisible = isDisplayed(searchBox);
        boolean searchButtonVisible = isDisplayed(searchButton);
        boolean resultsVisible = isDisplayed(searchResultsList);
        boolean filtersVisible = isDisplayed(filtersPanel);
        boolean sortByVisible = isDisplayed(sortByDropdown);
        boolean cartVisible = isDisplayed(cartIcon);

        log.info("Search Results Page UI validation -> Logo: " + logoVisible +
                ", SearchBox: " + searchBoxVisible +
                ", SearchButton: " + searchButtonVisible +
                ", Results: " + resultsVisible +
                ", Filters: " + filtersVisible +
                ", SortBy: " + sortByVisible +
                ", CartIcon: " + cartVisible);

        return logoVisible && searchBoxVisible && searchButtonVisible &&
                resultsVisible && filtersVisible && sortByVisible && cartVisible;
    }

    // Check if at least one product contains the search keyword
    public boolean isProductPresent(String product) {
        List<WebElement> results = driver.findElements(productTitleInResults);
        for (WebElement element : results) {
            if (element.getText().toLowerCase().contains(product.toLowerCase())) {
                log.info("Product found in search results: " + element.getText());
                return true;
            }
        }
        log.warn("Product not found in search results: " + product);
        return false;
    }

    // Check if search results are visible
    public boolean isSearchResultsVisible() {
        List<WebElement> results = driver.findElements(searchResultsList);
        boolean visible = results.size() > 0;
        log.info("Search results visible: " + visible + " (Total results: " + results.size() + ")");
        return visible;
    }

    // Select the first product from the search results
    public ProductPage selectFirstProduct() {
        waitUtil.waitForVisibility(searchResultsList, config.getExplicitWait());
        List<WebElement> results = driver.findElements(searchResultsList);

        if (results.isEmpty()) {
            throw new AssertionError("No products found in search results!");
        }

        WebElement firstProduct = results.get(0);

        // Store current window
        String parentWindow = driver.getWindowHandle();

        try {
            // ✅ Scroll to element (center of screen for stability)
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", firstProduct);

            // Small wait (important for Amazon lazy loading)
            Thread.sleep(1000);

            // ✅ Try normal click
            wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
            log.info("Clicked first product using normal click");

        } catch (Exception e) {
            log.warn("Normal click failed, using JavaScript click");

            // ✅ JS fallback click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);
        }

        // ✅ Handle new tab
        switchToNewTab(parentWindow);

        return new ProductPage();
    }
}