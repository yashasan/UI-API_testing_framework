package stepdefinitions.api;

import org.testng.Assert;

import api.APIClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import utils.ConfigReader;

public class UserSteps {
	Response response;

	@Given("user calls GET user api")
	public void callUserApi() {
		APIClient.init(ConfigReader.get("api.base.uri"));
        response = APIClient.get("/productsList");
	}

	@Then("status code should be 200")
	public void verifyStatus() {
		Assert.assertEquals(200, response.getStatusCode());
	}

}
