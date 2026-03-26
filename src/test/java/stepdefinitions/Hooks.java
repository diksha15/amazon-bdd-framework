package stepdefinitions;

import com.amazon.automation.config.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void setUp() {
        // Initialize driver before each scenario
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(io.cucumber.java.Scenario scenario) {

        // Capture screenshot on failure
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failure Screenshot", "image/png",
                    new java.io.ByteArrayInputStream(screenshot), ".png");
        }

        // Quit driver after each scenario
        DriverFactory.quitDriver();
    }
}