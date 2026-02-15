import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
        strict = true,
        features = {"C:/Users/Admin/eclipse-workspace/ParabankCucumber/src/test/resources/features/Signup.feature:3"},
        plugin = {"json:C:/Users/Admin/eclipse-workspace/ParabankCucumber/target/cucumber-reports/2.json"},
        monochrome = false,
        glue = {"Parabank"})
public class Parallel04IT {
}
