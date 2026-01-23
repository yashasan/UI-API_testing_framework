package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import drivers.DriverFactory;
import utils.Log;

public class LoginPage {

	private WebDriver driver;

	/* Locators */
	private By usernameField = By.id("username");
	private By passwordField = By.id("password");
	private By loginButton = By.id("submit");

	public LoginPage() {
		this.driver = DriverFactory.getDriver();
	}

	/* Actions */
	public void enterUsername(String username) {
		Log.info("Entering username");
		driver.findElement(usernameField).sendKeys(username);
	}

	public void enterPassword(String password) {
		Log.info("Entering password");
		driver.findElement(passwordField).sendKeys(password);
	}

	public void clickLogin() {
		Log.info("Clicking login button");
		driver.findElement(loginButton).click();
	}

	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}

	public boolean isHomePageDisplayed() {
	    try {
	        boolean displayed = driver
	            .findElement(By.xpath("//h1[contains(text(),'Logged In Successfully')]"))
	            .isDisplayed();

	        if (displayed) {
	            Log.info("Home page is displayed");
	        }
	        return displayed;

	    } catch (Exception e) {
	        Log.error("Home page is not displayed");
	        return false;
	    }
	}


}
