package hooks;

import drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentManager;

public class Hooks {
	@Before
	public void beforeScenario(Scenario scenario) {
		ExtentManager.createTest(scenario.getName());
	}

	@After
	public void afterScenario(Scenario scenario) {
		DriverFactory.quitDriver();
		ExtentManager.flush();
	}

}
