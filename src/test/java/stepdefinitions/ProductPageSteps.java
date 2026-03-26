package stepdefinitions;

import com.amazon.automation.pages.ProductPage;
import com.amazon.automation.pages.SearchResultsPage;
import io.cucumber.java.en.*;
import io.qameta.allure.Allure;
import org.testng.Assert;

public class ProductPageSteps {

    private ProductPage productPage;
    private SearchResultsPage searchResultsPage;


    public ProductPageSteps()
    {

        productPage = new ProductPage();
        searchResultsPage = new SearchResultsPage();
    }

    public ProductPageSteps(SearchResultsSteps searchResultsSteps) {
        this.searchResultsPage = searchResultsSteps.getSearchResultsPage();

    }

    @When("I click on the first product from search results")
    public void i_click_on_the_first_product_from_search_results() {
        productPage =searchResultsPage.selectFirstProduct();
        Allure.step("Clicked on first product in search results");
    }

    @Then("I should see the Product Page UI elements")
    public void i_should_see_the_Product_Page_UI_elements() {
        boolean isValid = productPage.validateProductPageUI();
        Allure.step("Validating product page UI: " + isValid);
        Assert.assertTrue(isValid, "Product Page UI validation failed!");
    }
}