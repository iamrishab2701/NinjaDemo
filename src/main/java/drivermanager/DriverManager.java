package drivermanager;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    protected WebDriver driver;
    protected static final int IMPLICIT_WAIT_TIMEOUT = 10;
    protected static final int PAGE_LOAD_TIMEOUT = 30;

    public WebDriver createDriver() {
        throw new UnsupportedOperationException("Must be implemented by subclass");
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }


}
