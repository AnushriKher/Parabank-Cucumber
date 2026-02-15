package hooks;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import utils.DriverFactory;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);
	private WebDriver driver;
    private ExtentTest test;

    @Before
    public void setUp(Scenario scenario) throws IOException {
        logger.info("Initializing WebDriver for scenario: {}", scenario.getName());
        DriverFactory.initializeDriver(); 
        driver = DriverFactory.getDriver();
        
        String scenarioName = scenario.getName();
        test = ExtentManager.getExtentReports().createTest("Scenario: " + scenarioName);
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {
        if (scenario.isFailed()) { // Check if the scenario failed
            // Capture screenshot
            String screenshotPath = ScreenshotUtil.captureScreenshot(DriverFactory.getDriver(), scenario.getName());
            test.fail("Scenario Failed").addScreenCaptureFromPath(screenshotPath);
        }else {
            logger.info("Scenario passed: {}", scenario.getName());
            test.pass("Scenario Passed");
        }
        logger.info("Flushing Extent Reports and quitting WebDriver for scenario: {}", scenario.getName());
        ExtentManager.getExtentReports().flush();
        DriverFactory.quitDriver();
    }


}
