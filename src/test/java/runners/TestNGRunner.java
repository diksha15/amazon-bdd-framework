package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",   // Path to feature files
        glue = {"stepdefinitions"},                 // Step definitions package
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json",
        },
        monochrome = true,                          // Clean console output
        publish = false                             // Disable cucumber publish
)
public class TestNGRunner extends AbstractTestNGCucumberTests {

    // ✅ Enable Parallel Execution (Optional but recommended)
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}