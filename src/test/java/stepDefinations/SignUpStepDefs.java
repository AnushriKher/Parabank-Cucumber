package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SignupPage;
import utils.DriverFactory;

public class SignUpStepDefs  {
	private WebDriver driver = DriverFactory.getDriver();
    private SignupPage signupPage = new SignupPage(driver);

    @Given("I navigate to the ParaBank signup page")
    public void navigateToSignupPage() {
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
    }

    @When("I enter first name {string}")
    public void enterFirstName(String firstName) {
        signupPage.enterFirstName(firstName);
    }

    @When("I enter last name {string}")
    public void enterLastName(String lastName) {
        signupPage.enterLastName(lastName);
    }

    @When("I enter address {string}")
    public void enterAddress(String address) {
        signupPage.enterAddress(address);
    }

    @When("I enter city {string}")
    public void enterCity(String city) {
        signupPage.enterCity(city);
    }

    @When("I enter state {string}")
    public void enterState(String state) {
        signupPage.enterState(state);
    }

    @When("I enter zip code {string}")
    public void enterZipCode(String zipCode) {
        signupPage.enterZipCode(zipCode);
    }

    @When("I enter phone {string}")
    public void enterPhone(String phone) {
        signupPage.enterPhone(phone);
    }

    @When("I enter SSN {string}")
    public void enterSSN(String ssn) {
        signupPage.enterSSN(ssn);
    }

    @When("I enter signup username {string}")
    public void entersignupUsername(String username) {
        signupPage.enterUsername(username);
    }

    @When("I enter signup password {string}")
    public void entersignupPassword(String password) {
        signupPage.enterPassword(password);
    }

    @When("I enter confirm password {string}")
    public void enterConfirmPassword(String confirmPassword) {
        signupPage.enterConfirmPassword(confirmPassword);
    }

    @When("I click on Register")
    public void clickRegister() {
        signupPage.clickRegister();
    }

    @Then("I should see the success message")
    public void verifySuccessMessage() {
        boolean isSuccessMessageDisplayed = driver.findElement(By.xpath("//p[contains(text(), 'Your account was created successfully.')]")).isDisplayed();
        assert isSuccessMessageDisplayed : "Success message not displayed.";
    }

   

}
