package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.SeleniumUtils;
import org.junit.jupiter.api.Assertions;

import java.util.List;


public class RegistrationPage extends BasePage{

    @FindBy(xpath = "//h1[normalize-space()='Register Account']")
    public WebElement registerAccountHeader;

    @FindBy(xpath = "//input[@id='input-firstname']")
    private WebElement firstNameInput;

    @FindBy(xpath = "//input[@id='input-lastname']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//input[@id='input-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='input-telephone']")
    private WebElement telephoneInput;

    @FindBy(xpath = "//input[@id='input-password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@id='input-confirm']")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//input[@name='agree']")
    private WebElement privacyPolicyAgreeCheckbox;

    @FindBy(xpath = "//input[@value='Continue']")
    private WebElement continueButton;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    private WebElement accountCreatedHeader;

    @FindBy(xpath = "//div[@class='text-danger']")
    private List<WebElement> fieldValidationErrors;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    private WebElement privacyPolicyError;



    public String validateRegisterAccountHeaderText() {
        return SeleniumUtils.getElementText(registerAccountHeader);
    }

    public void newUserRegistration(String firstName, String lastName, String email, String telephone, String password){
        SeleniumUtils.sendKeys(firstNameInput, firstName);
        SeleniumUtils.sendKeys(lastNameInput, lastName);
        SeleniumUtils.sendKeys(emailInput, email);
        SeleniumUtils.sendKeys(telephoneInput, telephone);
        SeleniumUtils.sendKeys(passwordInput, password);
        SeleniumUtils.sendKeys(confirmPasswordInput, password);
        SeleniumUtils.click(privacyPolicyAgreeCheckbox);
        SeleniumUtils.click(continueButton);
    }

    public String validateAccountCreatedHeaderText() {
        return SeleniumUtils.getElementText(accountCreatedHeader);
    }

    public void fillRegistrationFormWithoutSubmit(String firstName, String lastName, String email, String telephone, String password) {
        if (!firstName.isEmpty()) SeleniumUtils.sendKeys(firstNameInput, firstName);
        if (!lastName.isEmpty()) SeleniumUtils.sendKeys(lastNameInput, lastName);
        if (!email.isEmpty()) SeleniumUtils.sendKeys(emailInput, email);
        if (!telephone.isEmpty()) SeleniumUtils.sendKeys(telephoneInput, telephone);
        if (!password.isEmpty()) {
            SeleniumUtils.sendKeys(passwordInput, password);
            SeleniumUtils.sendKeys(confirmPasswordInput, password);
        }
        logger.info("Filled registration form without submission");
    }

    public void fillRegistrationFormWithMismatchedPasswords(String firstName, String lastName, String email,
                                                            String telephone, String password, String confirmPassword) {
        SeleniumUtils.sendKeys(firstNameInput, firstName);
        SeleniumUtils.sendKeys(lastNameInput, lastName);
        SeleniumUtils.sendKeys(emailInput, email);
        SeleniumUtils.sendKeys(telephoneInput, telephone);
        SeleniumUtils.sendKeys(passwordInput, password);
        SeleniumUtils.sendKeys(confirmPasswordInput, confirmPassword);
        logger.info("Filled registration form with mismatched passwords");
    }

    public boolean areFieldValidationErrorsDisplayed() {
        return !fieldValidationErrors.isEmpty() &&
                fieldValidationErrors.stream().anyMatch(SeleniumUtils::isElementDisplayed);
    }

    public List<String> getFieldValidationErrors() {
        return fieldValidationErrors.stream()
                .filter(SeleniumUtils::isElementDisplayed)
                .map(SeleniumUtils::getElementText)
                .toList();
    }

    public boolean isPrivacyPolicyErrorDisplayed() {
        return SeleniumUtils.isElementDisplayed(privacyPolicyError);
    }

    public String getPrivacyPolicyError() {
        return SeleniumUtils.getElementText(privacyPolicyError);
    }

    public boolean hasSpecificFieldError(String expectedError) {
        List<String> errors = getFieldValidationErrors();
        return errors.stream().anyMatch(error -> error.contains(expectedError));
    }

    public boolean isAccountCreatedHeaderVisible() {
        return SeleniumUtils.isElementDisplayed(accountCreatedHeader);
    }

    public void clickPrivacyPolicyCheckbox() {
        SeleniumUtils.click(privacyPolicyAgreeCheckbox);
        logger.info("Clicked privacy policy checkbox");
    }

    public void clickContinueButton() {
        SeleniumUtils.click(continueButton);
        logger.info("Clicked continue button");
    }


}
