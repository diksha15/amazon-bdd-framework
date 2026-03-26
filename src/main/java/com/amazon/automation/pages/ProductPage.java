package com.amazon.automation.pages;

import com.amazon.automation.utils.WaitUtil;
import org.openqa.selenium.By;

public class ProductPage extends BasePage {

    private final WaitUtil waitUtil;

    // Locators
    private final By productTitle = By.id("productTitle");
    private final By addToCartButton = By.id("add-to-cart-button");
    private final By cartCount = By.id("nav-cart-count");
    private final By productImage = By.id("imgTagWrapperId");
    private final By productPrice = By.id("div#corePriceDisplay_desktop_feature_div");
    private final By buyNowButton = By.id("buy-now-button");

    // Constructor
    public ProductPage() {
        super();
        this.waitUtil = new WaitUtil();
    }

    // Validate Product Page UI
    public boolean validateProductPageUI() {
        boolean titleVisible = isDisplayed(productTitle);
        boolean imageVisible = isDisplayed(productImage);
        boolean addToCartVisible = isDisplayed(addToCartButton);
        boolean buyNowVisible = isDisplayed(buyNowButton);

        log.info("Product Page UI validation -> Title: " + titleVisible +
                ", Image: " + imageVisible +
                ", AddToCart: " + addToCartVisible +
                ", BuyNow: " + buyNowVisible);

        return titleVisible && imageVisible  && addToCartVisible && buyNowVisible;
    }

    // Get Product Title
    public String getProductTitle() {
        return getText(productTitle);
    }

    // Validate Product Title contains expected text
    public void validateProductTitle(String expectedTitle) {
        String actualTitle = getProductTitle();
        log.info("Validating product title. Expected: " + expectedTitle + ", Actual: " + actualTitle);
        if (!actualTitle.toLowerCase().contains(expectedTitle.toLowerCase())) {
            throw new AssertionError("Product title does not contain expected text: " + expectedTitle);
        }
    }

    // Click Add to Cart
    public void clickAddToCart() {
        click(addToCartButton);
        log.info("Clicked Add to Cart button");
    }

    // Validate Product added to cart
    public void validateAddedToCart() {
        String count = getText(cartCount);
        log.info("Cart count after adding product: " + count);
        if (Integer.parseInt(count) < 1) {
            throw new AssertionError("Product was not added to the cart!");
        }
    }
}