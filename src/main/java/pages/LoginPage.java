package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.SeleniumUtils;
import org.junit.jupiter.api.Assertions;


public class LoginPage extends BasePage{

    @FindBy(xpath = "//h2[normalize-space()='Returning Customer']")
    public WebElement returningCustomerHeader;

    @FindBy(xpath = "//input[@id='input-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='input-password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@value='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//h2[normalize-space()='My Account']")
    private WebElement myAccountHeader;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    private WebElement errorMessage;

    public boolean isReturningCustomerHeaderVisible() {
        return SeleniumUtils.isElementDisplayed(returningCustomerHeader);
    }

    public void login(String email, String password){
        SeleniumUtils.sendKeys(emailInput, email);
        SeleniumUtils.sendKeys(passwordInput, password);
        logger.info("Performed login attempt with email: {}", email);
    }

    public void clickLoginButton(){
        SeleniumUtils.click(loginButton);
        logger.info("Clicked login button");
    }

    public void loginWithExpectedSuccess(String email, String password){
        login(email, password);
        Assertions.assertTrue(SeleniumUtils.isElementDisplayed(myAccountHeader),
                "My Account header should be displayed after successful login");
        logger.info("Login completed successfully with email: {}", email);
    }

    public boolean isMyAccountHeaderVisible() {
        return SeleniumUtils.isElementDisplayed(myAccountHeader);
    }

    public boolean isErrorMessageDisplayed() {
        return SeleniumUtils.isElementDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return SeleniumUtils.getElementText(errorMessage);
    }

}
