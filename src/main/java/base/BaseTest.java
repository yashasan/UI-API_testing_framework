package base;

import org.openqa.selenium.WebDriver;
import drivers.DriverFactory;
import io.restassured.RestAssured;
import utils.ConfigReader;
import utils.Log;

public class BaseTest {

	protected WebDriver driver;
	
/* ---------------- UI SETUP ---------------- */
	protected void initUI() {
		Log.info("Initializing WebDriver");
		driver = DriverFactory.initDriver(ConfigReader.get("browser"));
	}

	protected void quitUI() {
		Log.info("Closing WebDriver");
		DriverFactory.quitDriver();
	}

	/* ---------------- API SETUP ---------------- */
	protected void initAPI() {
		Log.info("Initializing REST Assured");
		RestAssured.baseURI = ConfigReader.get("api.base.uri");
	}

	/* ---------------- GETTERS ---------------- */
	protected WebDriver getDriver() {
		return DriverFactory.getDriver();
	}

}
