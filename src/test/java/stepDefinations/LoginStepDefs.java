package stepDefinations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginStepDefs {
    private static final Logger logger = LogManager.getLogger(LoginStepDefs.class);
	private WebDriver driver;
    private LoginPage loginPage ;

    @Given("I navigate to the ParaBank login page")
    public void navigateToLoginPage() {
    	 driver = DriverFactory.getDriver();
         loginPage = new LoginPage(driver);
    	
        driver.get("https://parabank.parasoft.com");
        logger.info("Navigated to the ParaBank login page.");

    }

    @When("I enter username {string}")
    public void enterUsername(String username) {
        loginPage.enterUsername(username);
        logger.info("Entered username: {}", username);

    }

    @When("I enter password {string}")
    public void enterPassword(String password) {
        loginPage.enterPassword(password);
        logger.info("Entered password.");

    }

    @When("I click on Login")
    public void clickLogin() {
        loginPage.clickLogin();
        logger.info("Clicked on Login button.");

    }

    @Then("I should see the home page")
    public void verifyHomePage() {
        String expectedTitle = "ParaBank | Accounts Overview";
        String actualTitle = driver.getTitle();
        logger.info("Verifying home page. Expected: {}, Actual: {}", expectedTitle, actualTitle);
        assert actualTitle.equals(expectedTitle) : "Home page title mismatch.";

}
}
