package com.thebytecodehq.hooks;

import com.thebytecodehq.context.ConfigReader;
import com.thebytecodehq.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * PicoContainer injects the SAME TestContext instance into Hooks and into
 * every step-def class used within one scenario, so setDriver() here is
 * immediately visible to CommonWebSteps/LoginSteps without any static state.
 */
public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(ConfigReader.get("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        testContext.setDriver(driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = testContext.getDriver();
        if (driver == null) {
            return;
        }

        if (scenario.isFailed() && driver instanceof TakesScreenshot) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        driver.quit();
    }
}
