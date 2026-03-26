package stepdefinitions;

import com.amazon.automation.pages.HomePage;
import io.cucumber.java.en.*;
import io.qameta.allure.Allure;
import org.testng.Assert;

public class HomePageSteps {

    private HomePage homePage;

    @Given("I am on the Amazon homepage")
    public void i_am_on_the_amazon_homepage() {
        homePage = new HomePage();
        homePage.openHomePage();
        Allure.step("Navigated to Amazon homepage");
    }

    @Then("I should see all homepage UI elements are displayed")
    public void i_should_see_all_homepage_UI_elements_are_displayed() {
        boolean isValid = homePage.validateHomePageElements();
        Allure.step("Validating homepage UI: " + isValid);
        Assert.assertTrue(isValid, "Homepage validation failed: Some elements are missing!");
    }

    public HomePage getHomePage() {
        return homePage;
    }
}