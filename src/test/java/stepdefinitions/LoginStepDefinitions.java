package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LandingPage;
import pages.LoginPage;

public class LoginStepDefinitions {

    private static final Logger logger = LoggerFactory.getLogger(LoginStepDefinitions.class);

    private LandingPage landingPage;
    private LoginPage loginPage;

    @When("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        landingPage = new LandingPage();
        loginPage = new LoginPage();
        landingPage.navigateToLoginPage();
        logger.info("User navigated to login page");
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersEmailAndPassword(String email, String password) {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        loginPage.login(email, password);
        logger.info("User entered login credentials - Email: {}", email);
    }

    @And("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        loginPage.clickLoginButton();
        logger.info("Login button clicked");
    }

    @Then("the login result should be {string}")
    public void theLoginResultShouldBe(String expectedResult) {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        if (expectedResult.equals("success")) {
            Assertions.assertTrue(loginPage.isMyAccountHeaderVisible(),
                    "Login should be successful");
            logger.info("Login successful as expected");
        } else if (expectedResult.equals("failure")) {
            Assertions.assertTrue(loginPage.isReturningCustomerHeaderVisible() ||
                            loginPage.isErrorMessageDisplayed(),
                    "Login should fail");
            logger.info("Login failed as expected");
        }
    }

}
