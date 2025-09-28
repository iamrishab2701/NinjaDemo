package stepdefinitions;

import drivermanager.WebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        logger.info("=== Starting Scenario: {} ===", scenario.getName());

        // Get browser and headless mode from system properties
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        try {
            // Initialize WebDriver
            WebDriverManager.initializeDriver(browser, headless);
            logger.info("WebDriver initialized successfully - Browser: {}, Headless: {}", browser, headless);

            // Navigate to application URL
            String appUrl = System.getProperty("app.url", "https://tutorialsninja.com/demo/index.php");
            WebDriverManager.navigateTo(appUrl);
            logger.info("Navigated to application URL: {}", appUrl);

        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver for scenario: {}", scenario.getName(), e);
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }

    @After
    public void tearDown(Scenario scenario) throws InterruptedException {
        logger.info("=== Finishing Scenario: {} ===", scenario.getName());

        try {
            // Handle scenario results
            if (scenario.isFailed()) {
                logger.error("Scenario FAILED: {}", scenario.getName());

                // Take a screenshot for failed scenarios
                takeScreenshot(scenario);

            } else {
                logger.info("Scenario PASSED: {}", scenario.getName());
            }

        } catch (Exception e) {
            logger.error("Error during scenario cleanup: {}", e.getMessage());
        } finally {
            // Always quit WebDriver
            if (WebDriverManager.isDriverInitialized()) {
                Thread.sleep(2000);
                WebDriverManager.quitDriver();
                logger.info("WebDriver closed successfully for scenario: {}", scenario.getName());
            }
        }

        logger.info("=== Scenario Completed: {} ===", scenario.getName());
    }

    /**
     * Take a screenshot and attach to a scenario
     */
    private void takeScreenshot(Scenario scenario) {
        try {
            if (WebDriverManager.isDriverInitialized()) {
                TakesScreenshot takesScreenshot = (TakesScreenshot) WebDriverManager.getDriver();
                byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);

                // Attach a screenshot to a Cucumber report
                scenario.attach(screenshot, "image/png", "Screenshot - " + scenario.getName());
                logger.info("Screenshot captured and attached for failed scenario: {}", scenario.getName());
            }
        } catch (Exception e) {
            logger.error("Failed to take screenshot for scenario: {}", scenario.getName(), e);
        }
    }

    /**
     * Hook that runs before scenarios with @login tag
     */
    @Before("@login")
    public void setUpForLoginTests(Scenario scenario) {
        logger.info("Additional setup for login test: {}", scenario.getName());
        // Add any login-specific setup here
    }

    /**
     * Hook that runs after scenarios with @login tag
     */
    @After("@login")
    public void tearDownForLoginTests(Scenario scenario) {
        logger.info("Additional cleanup for login test: {}", scenario.getName());
        // Add any login-specific cleanup here
    }

    /**
     * Hook that runs before scenarios with @registration tag
     */
    @Before("@registration")
    public void setUpForRegistrationTests(Scenario scenario) {
        logger.info("Additional setup for registration test: {}", scenario.getName());
        // Add any registration-specific setup here
    }

    /**
     * Hook that runs after scenarios with @registration tag
     */
    @After("@registration")
    public void tearDownForRegistrationTests(Scenario scenario) {
        logger.info("Additional cleanup for registration test: {}", scenario.getName());
        // Add any registration-specific cleanup here
    }

}
