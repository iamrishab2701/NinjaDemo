package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.SeleniumUtils;
import org.junit.jupiter.api.Assertions;

public class LandingPage extends BasePage{

    @FindBy(xpath = "//span[normalize-space()='My Account']")
    private WebElement myAccountButton;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//a[normalize-space()='Login']")
    private WebElement loginButton;


    public void navigateToRegisterPage() {
        SeleniumUtils.click(myAccountButton);
        SeleniumUtils.click(registerButton);
        RegistrationPage registrationPage = new RegistrationPage();
        Assertions.assertTrue(SeleniumUtils.isElementDisplayed(registrationPage.registerAccountHeader),
                "Should navigate to registration page");
        logger.info("Successfully navigated to registration page");
    }

    public void navigateToLoginPage() {
        SeleniumUtils.click(myAccountButton);
        SeleniumUtils.click(loginButton);
        LoginPage loginPage = new LoginPage();
        Assertions.assertTrue(SeleniumUtils.isElementDisplayed(loginPage.returningCustomerHeader),
                "Should navigate to login page");
        logger.info("Successfully navigated to login page");
    }
}
