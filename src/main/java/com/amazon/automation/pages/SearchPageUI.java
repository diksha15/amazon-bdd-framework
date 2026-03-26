package com.amazon.automation.pages;

import org.openqa.selenium.By;

public class SearchPageUI {

    public static final By AMAZON_LOGO = By.id("nav-logo-sprites");
    public static final By ACCOUNT_MENU = By.id("nav-link-accountList");
    public static final By CART_ICON = By.id("nav-cart");
    public static final By SEARCH_RESULTS = By.cssSelector("div.s-main-slot > div[data-component-type='s-search-result']");
    public static final By PRODUCT_TITLE = By.cssSelector("h2 a span");
    public static final By FILTER_SECTION = By.id("s-refinements");
    public static final By SORT_BY_DROPDOWN = By.id("a-autoid-0-announce");
    public static final By FIRST_PRODUCT_ADD_TO_CART = By.xpath("(//input[@name='submit.add-to-cart'])[1]");
}