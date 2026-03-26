package com.amazon.automation.pages;

import com.amazon.automation.utils.WaitUtil;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final WaitUtil waitUtil;

    // Locators
    private final By logo = By.id("nav-logo-sprites");
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By searchButton = By.id("nav-search-submit-button");
    private final By cartIcon = By.id("nav-cart");
    private final By accountMenu = By.id("nav-link-accountList");
    private final By dealsMenu = By.linkText("Today's Deals");

    public HomePage() {
        super();
        waitUtil = new WaitUtil();
    }

    // Open Amazon home page
    public HomePage openHomePage() {
        navigateTo(config.getBaseUrl());
        log.info("Opened Amazon home page");
        return this;
    }

    // Validate all main homepage elements
    public boolean validateHomePageElements() {
        boolean logoVisible = isDisplayed(logo);
        boolean searchVisible = isDisplayed(searchBox) && isDisplayed(searchButton);
        boolean cartVisible = isDisplayed(cartIcon);
        boolean accountVisible = isDisplayed(accountMenu);
        boolean dealsVisible = isDisplayed(dealsMenu);

        log.info("Homepage validation -> Logo: " + logoVisible +
                ", SearchBox: " + searchVisible +
                ", Cart: " + cartVisible +
                ", AccountMenu: " + accountVisible +
                ", Deals: " + dealsVisible);

        return logoVisible && searchVisible && cartVisible && accountVisible && dealsVisible;
    }

    // Search for a product
    public SearchResultsPage searchProduct(String product) {
        type(searchBox, product);
        click(searchButton);
        return new SearchResultsPage();
    }
}