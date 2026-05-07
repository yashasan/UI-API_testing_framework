package stepdefinitions.ui;

import org.testng.Assert;

import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {
	LoginPage loginPage;

	@Given("user launches the given application")
	public void launchApp() {
		DriverFactory.initDriver(ConfigReader.get("browser"));
		DriverFactory.getDriver().get(ConfigReader.get("app.url"));
		loginPage = new LoginPage();
	}

	 

	@When("user logs in with username {string} and password {string}")
	public void user_logs_in_with_credentials(String username, String password) {
	    loginPage.login(username, password);
	}


	@Then("home page should be {string}")
	public void home_page_should_be_displayed(String result) {

	    if (result.equalsIgnoreCase("success")) {
	        Assert.assertTrue(
	            loginPage.isHomePageDisplayed(),
	            "Home page is not displayed after login"
	        );
	    } else {
	        Assert.assertFalse(
	            loginPage.isHomePageDisplayed(),
	            "Home page SHOULD NOT be displayed for invalid login"
	        );
	    }
	}

}
