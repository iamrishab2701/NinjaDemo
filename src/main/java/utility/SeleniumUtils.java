package utility;

import drivermanager.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SeleniumUtils {

    private static final Logger logger = LoggerFactory.getLogger(SeleniumUtils.class);
    private static final int DEFAULT_TIMEOUT = 20;

    // Private constructor to prevent instantiation
    private SeleniumUtils() {}

    /**
     * Click on an element using By locator
     */
    public static void click(By locator) {
        try {
            WebElement element = waitForElementToBeClickable(locator);
            element.click();
            logger.info("Clicked on element: {}", locator);
        } catch (Exception e) {
            logger.error("Failed to click on element: {} - {}", locator, e.getMessage());
            throw new RuntimeException("Click failed for element: " + locator, e);
        }
    }

    /**
     * Click on WebElement
     */
    public static void click(WebElement element) {
        try {
            waitForElementToBeClickable(element);
            element.click();
            logger.info("Clicked on WebElement");
        } catch (Exception e) {
            logger.error("Failed to click on WebElement: {}", e.getMessage());
            throw new RuntimeException("Click failed for WebElement", e);
        }
    }

    /**
     * Send keys to an element using By locator
     */
    public static void sendKeys(By locator, String text) {
        try {
            WebElement element = waitForElementToBeVisible(locator);
            element.clear();
            element.sendKeys(text);
            logger.info("Sent keys '{}' to element: {}", text, locator);
        } catch (Exception e) {
            logger.error("Failed to send keys to element: {} - {}", locator, e.getMessage());
            throw new RuntimeException("SendKeys failed for element: " + locator, e);
        }
    }

    /**
     * Send keys to WebElement
     */
    public static void sendKeys(WebElement element, String text) {
        try {
            waitForElementToBeVisible(element);
            element.clear();
            element.sendKeys(text);
            logger.info("Sent keys '{}' to WebElement", text);
        } catch (Exception e) {
            logger.error("Failed to send keys to WebElement: {}", e.getMessage());
            throw new RuntimeException("SendKeys failed for WebElement", e);
        }
    }

    /**
     * Get text from an element using By locator
     */
    public static String getText(By locator) {
        try {
            WebElement element = waitForElementToBeVisible(locator);
            String text = element.getText();
            logger.info("Got text '{}' from element: {}", text, locator);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: {} - {}", locator, e.getMessage());
            throw new RuntimeException("GetText failed for element: " + locator, e);
        }
    }

    /**
     * Get text from WebElement
     */
    public static String getText(WebElement element) {
        try {
            waitForElementToBeVisible(element);
            String text = element.getText();
            logger.info("Got text '{}' from WebElement", text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from WebElement: {}", e.getMessage());
            throw new RuntimeException("GetText failed for WebElement", e);
        }
    }

    /**
     * Check if an element is displayed using By locator
     */
    public static boolean isElementDisplayed(By locator) {
        try {
            WebElement element = WebDriverManager.getDriver().findElement(locator);
            boolean isDisplayed = element.isDisplayed();
            logger.info("Element {} is displayed: {}", locator, isDisplayed);
            return isDisplayed;
        } catch (NoSuchElementException e) {
            logger.info("Element {} is not displayed (not found)", locator);
            return false;
        } catch (Exception e) {
            logger.error("Error checking if element is displayed: {} - {}", locator, e.getMessage());
            return false;
        }
    }

    /**
     * Check if WebElement is displayed
     */
    public static boolean isElementDisplayed(WebElement element) {
        try {
            boolean isDisplayed = element.isDisplayed();
            logger.info("WebElement is displayed: {}", isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            logger.error("Error checking if WebElement is displayed: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Wait for an element to be visible using By locator
     */
    public static WebElement waitForElementToBeVisible(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDriverManager.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not visible within {} seconds: {}", DEFAULT_TIMEOUT, locator);
            throw new RuntimeException("Element not visible: " + locator, e);
        }
    }

    /**
     * Wait for WebElement to be visible
     */
    public static WebElement waitForElementToBeVisible(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDriverManager.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            logger.error("WebElement not visible within {} seconds", DEFAULT_TIMEOUT);
            throw new RuntimeException("WebElement not visible", e);
        }
    }

    /**
     * Wait for an element to be clickable using By locator
     */
    public static WebElement waitForElementToBeClickable(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDriverManager.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.error("Element not clickable within {} seconds: {}", DEFAULT_TIMEOUT, locator);
            throw new RuntimeException("Element not clickable: " + locator, e);
        }
    }

    /**
     * Wait for WebElement to be clickable
     */
    public static WebElement waitForElementToBeClickable(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(WebDriverManager.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            logger.error("WebElement not clickable within {} seconds", DEFAULT_TIMEOUT);
            throw new RuntimeException("WebElement not clickable", e);
        }
    }

    /**
     * Get element text by locator
     */
    public static String getElementText(By locator) {
        try {
            WebElement element = waitForElementToBeVisible(locator);
            String text = element.getText();
            logger.info("Got text '{}' from element: {}", text, locator);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: {} - {}", locator, e.getMessage());
            throw new RuntimeException("GetElementText failed for element: " + locator, e);
        }
    }

    /**
     * Get element text from WebElement
     */
    public static String getElementText(WebElement element) {
        try {
            waitForElementToBeVisible(element);
            String text = element.getText();
            logger.info("Got text '{}' from WebElement", text);
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from WebElement: {}", e.getMessage());
            throw new RuntimeException("GetElementText failed for WebElement", e);
        }
    }

}
