import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
        strict = true,
        features = {"C:/Users/Admin/eclipse-workspace/ParabankCucumber/src/test/resources/features/Login.feature:3"},
        plugin = {"json:C:/Users/Admin/eclipse-workspace/ParabankCucumber/target/cucumber-reports/1.json"},
        monochrome = false,
        glue = {"Parabank"})
public class Parallel45IT {
}
