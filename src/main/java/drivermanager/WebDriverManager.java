package drivermanager;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class WebDriverManager {

    private static final Logger logger = LoggerFactory.getLogger(WebDriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<WebDriverWait> waitThreadLocal = new ThreadLocal<>();

    // Browser types enum
    public enum BrowserType {
        CHROME, FIREFOX, EDGE, SAFARI
    }

    // Private constructor to prevent instantiation
    private WebDriverManager() {}

    /**
     * Initialize WebDriver based on a browser type
     */
    public static void initializeDriver(String browserName) {
        initializeDriver(browserName, false);
    }

    /**
     * Initialize WebDriver with a headless option
     */
    public static void initializeDriver(String browserName, boolean headless) {
        if (getDriver() != null) {
            logger.warn("Driver already initialized. Skipping initialization.");
            return;
        }

        BrowserType browserType;
        try {
            browserType = BrowserType.valueOf(browserName.toUpperCase());
        } catch (IllegalArgumentException e) {
            logger.error("Unsupported browser: {}. Defaulting to Chrome.", browserName);
            browserType = BrowserType.CHROME;
        }

        WebDriver driver = createWebDriver(browserType, headless);
        setDriver(driver);
        configureDriver(driver);

        logger.info("WebDriver initialized successfully: {} (Headless: {})",
                browserType, headless);
    }

    /**
     * Create a WebDriver instance based on a browser type
     */
    private static WebDriver createWebDriver(BrowserType browserType, boolean headless) {
        WebDriver driver;

        try {
            switch (browserType) {
                case CHROME:
                    driver = new ChromeDriver(getChromeOptions(headless));
                    break;
                case FIREFOX:
                    driver = new FirefoxDriver(getFirefoxOptions(headless));
                    break;
                case EDGE:
                    driver = new EdgeDriver(getEdgeOptions(headless));
                    break;
                case SAFARI:
                    driver = new SafariDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Browser type not supported: " + browserType);
            }
            logger.info("Successfully created {} driver", browserType);
            return driver;
        } catch (Exception e) {
            logger.error("Failed to create {} driver: {}", browserType, e.getMessage());
            throw new RuntimeException("Driver creation failed for browser: " + browserType, e);
        }
    }

    /**
     * Configure Chrome options
     */
    private static ChromeOptions getChromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();

        // Basic options for stability
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--disable-extensions",
                "--disable-web-security",
                "--allow-running-insecure-content",
                "--disable-logging",
                "--disable-browser-side-navigation",
                "--disable-blink-features=AutomationControlled"
        );

        // Window size
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }

        // Performance optimizations
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-backgrounding-occluded-windows");

        // Remove "Chrome is being controlled by automated test software" banner
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        return options;
    }

    /**
     * Configure Firefox options
     */
    private static FirefoxOptions getFirefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("--headless");
        }

        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        // Disable notifications
        options.addPreference("dom.webnotifications.enabled", false);

        return options;
    }

    /**
     * Configure Edge options
     */
    private static EdgeOptions getEdgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();

        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--disable-extensions"
        );

        if (headless) {
            options.addArguments("--headless", "--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }

        return options;
    }

    /**
     * Configure WebDriver with timeouts and window management
     */
    private static void configureDriver(WebDriver driver) {
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        // Create WebDriverWait instance
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        waitThreadLocal.set(wait);

        // Maximize a window (except for headless mode)
        try {
            if (!isHeadless(driver)) {
                driver.manage().window().maximize();
            }
        } catch (Exception e) {
            logger.warn("Could not maximize window: {}", e.getMessage());
        }
    }

    /**
     * Check if a driver is running in headless mode
     */
    private static boolean isHeadless(WebDriver driver) {
        try {
            return driver.manage().window().getSize().width == 1920 &&
                    driver.manage().window().getSize().height == 1080;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the current WebDriver instance
     */
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    /**
     * Get WebDriverWait instance
     */
    public static WebDriverWait getWait() {
        return waitThreadLocal.get();
    }

    /**
     * Set WebDriver instance
     */
    private static void setDriver(WebDriver driver) {
        driverThreadLocal.set(driver);
    }

    /**
     * Quit WebDriver and clean up
     */
    public static void quitDriver() {
        WebDriver driver = getDriver();
        WebDriverWait wait = getWait();

        if (driver != null) {
            try {
                driver.quit();
                logger.info("WebDriver quit successfully");
            } catch (Exception e) {
                logger.error("Error while quitting WebDriver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }

        if (wait != null) {
            waitThreadLocal.remove();
        }
    }

    /**
     * Check if WebDriver is initialized
     */
    public static boolean isDriverInitialized() {
        return getDriver() != null;
    }

    /**
     * Get the current browser name
     */
    public static String getCurrentBrowserName() {
        WebDriver driver = getDriver();
        if (driver != null) {
            return driver.getClass().getSimpleName().replace("Driver", "");
        }
        return "No driver initialized";
    }

    /**
     * Refresh the current page
     */
    public static void refreshPage() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.navigate().refresh();
            logger.info("Page refreshed");
        }
    }

    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.get(url);
            logger.info("Navigated to: {}", url);
        }
    }

    /**
     * Get the current page title
     */
    public static String getPageTitle() {
        WebDriver driver = getDriver();
        if (driver != null) {
            return driver.getTitle();
        }
        return null;
    }

    /**
     * Get current URL
     */
    public static String getCurrentUrl() {
        WebDriver driver = getDriver();
        if (driver != null) {
            return driver.getCurrentUrl();
        }
        return null;
    }
}