package hooks;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import driverfactory.Driver;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
//import io.qameta.allure.Allure;
//import pageObjectManager.PageObjectManager;
import utilities.LoggerReader;

public class Hooks {

	@Before
	public void Setup() throws IOException {

		Driver.initBrowser();
		//pom = new PageObjectManager(DriverManager.getDriver());
	}
	
	@After
	public void tearDown(Scenario scenario) {
		if (Driver.getDriver() != null) {
			Driver.getDriver().quit();
		}
		LoggerReader.info("DONE tearDown()..");
	}

	@AfterStep
	public void takeScreenShot(Scenario scenario) {
		if (scenario.isFailed()) {
			TakesScreenshot takesScreenshot = (TakesScreenshot) Driver
					.getDriver();
			byte[] screenShot = takesScreenshot
					.getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenShot, "image/png", scenario.getName());
			//Allure.addAttachment(scenario.getName(),
					//new ByteArrayInputStream(screenShot));
		}
	}
}
