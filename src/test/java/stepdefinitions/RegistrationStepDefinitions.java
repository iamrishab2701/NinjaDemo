package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LandingPage;
import pages.RegistrationPage;

import java.util.List;
import java.util.Map;

public class RegistrationStepDefinitions {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationStepDefinitions.class);

    private LandingPage landingPage;
    private RegistrationPage registrationPage;

    @Given("the user is on the landing page")
    public void theUserIsOnTheLandingPage() {
        landingPage = new LandingPage();
        String currentUrl = landingPage.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains("tutorialsninja.com"),
                "User should be on the landing page");
        logger.info("User is on the landing page: {}", currentUrl);
    }

    @When("the user navigates to the registration page")
    public void theUserNavigatesToTheRegistrationPage() {
        landingPage.navigateToRegisterPage();
        logger.info("User navigated to registration page");
    }

    @Then("the user should see the registration page")
    public void theUserShouldSeeTheRegistrationPage() {
        registrationPage = new RegistrationPage();
        String headerText = registrationPage.validateRegisterAccountHeaderText();
        Assertions.assertEquals("Register Account", headerText,
                "Registration page header should be 'Register Account'");
        logger.info("Registration page is displayed with header: {}", headerText);
    }

    @When("the user fills the registration form with following details and submit:")
    public void theUserFillsTheRegistrationFormWithFollowingDetails(DataTable dataTable) {
        Map<String, String> registrationData = dataTable.asMap(String.class, String.class);

        registrationPage.newUserRegistration(
                registrationData.get("firstName"),
                registrationData.get("lastName"),
                registrationData.get("email"),
                registrationData.get("telephone"),
                registrationData.get("password")
        );

        logger.info("User filled registration form with details: First Name: {}, Last Name: {}, Email: {}",
                registrationData.get("firstName"),
                registrationData.get("lastName"),
                registrationData.get("email"));
    }

    @Then("the user should see account created confirmation")
    public void theUserShouldSeeAccountCreatedConfirmation() {
        Assertions.assertEquals("Your Account Has Been Created!", registrationPage.validateAccountCreatedHeaderText());
        logger.info("Account has been created successfully");
    }

    @Then("the user should see field validation error {string}")
    public void theUserShouldSeeFieldValidationError(String expectedError) {
        if (registrationPage == null) {
            registrationPage = new RegistrationPage();
        }

        Assertions.assertTrue(registrationPage.areFieldValidationErrorsDisplayed(),
                "Field validation errors should be displayed");

        Assertions.assertTrue(registrationPage.hasSpecificFieldError(expectedError),
                "Should contain specific error: " + expectedError);

        List<String> errors = registrationPage.getFieldValidationErrors();
        logger.info("Field validation errors displayed: {}", errors);
        logger.info("Expected error '{}' found in validation errors", expectedError);
    }

    @When("the user fills registration form with {string} as {string}")
    public void theUserFillsRegistrationFormWithFieldAsValue(String fieldName, String value) {
        if (registrationPage == null) {
            registrationPage = new RegistrationPage();
        }

        // Fill form based on the field name
        switch (fieldName) {
            case "firstName":
                registrationPage.fillRegistrationFormWithoutSubmit(value, "Doe", "test@example.com", "1234567890", "Password123");
                break;
            case "lastName":
                registrationPage.fillRegistrationFormWithoutSubmit("John", value, "test@example.com", "1234567890", "Password123");
                break;
            case "email":
                registrationPage.fillRegistrationFormWithoutSubmit("John", "Doe", value, "1234567890", "Password123");
                break;
            case "telephone":
                registrationPage.fillRegistrationFormWithoutSubmit("John", "Doe", "test@example.com", value, "Password123");
                break;
            case "password":
                registrationPage.fillRegistrationFormWithoutSubmit("John", "Doe", "test@example.com", "1234567890", value);
                break;
        }
        logger.info("User filled registration form with {} as {}", fieldName, value);
    }

    @And("the user clicks the privacy policy checkbox")
    public void theUserClicksThePrivacyPolicyCheckbox() {
        if (registrationPage == null) {
            registrationPage = new RegistrationPage();
        }
        registrationPage.clickPrivacyPolicyCheckbox();
    }

    @And("the user clicks the continue button")
    public void theUserClicksTheContinueButton() {
        if (registrationPage == null) {
            registrationPage = new RegistrationPage();
        }
        registrationPage.clickContinueButton();
    }



}
