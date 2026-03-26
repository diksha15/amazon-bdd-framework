package stepdefinitions;

import com.amazon.automation.pages.HomePage;
import com.amazon.automation.pages.SearchResultsPage;
import io.cucumber.java.en.*;
import io.qameta.allure.Allure;
import org.testng.Assert;

public class SearchResultsSteps {

    private SearchResultsPage searchResultsPage;
    private HomePage homePage;

    // ✅ Public zero-argument constructor
    public SearchResultsSteps() {
        homePage = new HomePage();
        searchResultsPage= new SearchResultsPage();// Initialize HomePage here
    }

    @When("I search for {string}")
    public void i_search_for(String product) {
        searchResultsPage = homePage.searchProduct(product);
        Allure.step("Searched for product: " + product);
    }

    @Then("I should see search results page UI elements")
    public void i_should_see_search_results_page_UI_elements() {
        boolean isValid = searchResultsPage.validateResultsDisplayed();
        Allure.step("Validating search results page UI: " + isValid);
        Assert.assertTrue(isValid, "Search Results Page UI validation failed!");
    }

    @Then("I should see search results containing {string}")
    public void i_should_see_search_results_containing(String product) {
        boolean productFound = searchResultsPage.isProductPresent(product);
        Allure.step("Verifying search results contain: " + product + " -> " + productFound);
        Assert.assertTrue(productFound, "Product not found in search results!");
    }

    public SearchResultsPage getSearchResultsPage() {
        return searchResultsPage;
    }
}