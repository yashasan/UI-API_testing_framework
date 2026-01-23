package drivers;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class DriverFactory {

	private DriverFactory() {}

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /* Initialize driver */
    public static WebDriver initDriver(String browser) {

        if (driver.get() == null) {

            switch (browser.toLowerCase()) {
                case "firefox":
                    driver.set(new FirefoxDriver());
                    break;

                case "edge":
                    driver.set(new EdgeDriver());
                    break;

                case "chrome":
                default:
                    driver.set(new ChromeDriver());
                    break;
            }

            driver.get().manage().window().maximize();
            driver.get().manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));
        }

        return driver.get();
    }

    /* Get current driver */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /* Quit driver */
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }

}
