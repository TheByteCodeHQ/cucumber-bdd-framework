package com.thebytecodehq.stepdefs.common;

import com.thebytecodehq.context.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * GENERIC, PROJECT-AGNOSTIC step library.
 *
 * These steps take a CSS selector as a Gherkin parameter instead of a named
 * page-object method, which is what makes them reusable across *any*
 * feature file in *any* project without writing new Java: a new feature can
 * be written entirely against this library by a non-technical BDD author
 * who only needs to know CSS selectors, not the framework's Java classes.
 *
 * Feature-specific steps (see stepdefs/login) sit on top of this layer and
 * translate business language ("I log in as a standard user") into calls
 * against page objects - reserve that layer for language that's genuinely
 * business-specific; put everything else here.
 */
public class CommonWebSteps {

    private final TestContext testContext;

    public CommonWebSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    private WebDriver driver() {
        return testContext.getDriver();
    }

    private WebDriverWait wait() {
        return new WebDriverWait(driver(), Duration.ofSeconds(10));
    }

    @When("I navigate to {string}")
    public void iNavigateTo(String url) {
        driver().get(url);
    }

    @When("I click on the element with selector {string}")
    public void iClickOnElement(String cssSelector) {
        wait().until(ExpectedConditions.elementToBeClickable(By.cssSelector(cssSelector))).click();
    }

    @When("I enter {string} into the element with selector {string}")
    public void iEnterTextIntoElement(String text, String cssSelector) {
        var element = wait().until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(cssSelector)));
        element.clear();
        element.sendKeys(text);
    }

    @Then("I should see the text {string} within selector {string}")
    public void iShouldSeeText(String expectedText, String cssSelector) {
        var element = wait().until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(cssSelector)));
        assertTrue(element.getText().contains(expectedText),
                "Expected element '" + cssSelector + "' to contain '" + expectedText
                        + "' but found '" + element.getText() + "'");
    }

    @Then("the element with selector {string} should be visible")
    public void theElementShouldBeVisible(String cssSelector) {
        wait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(cssSelector)));
    }

    @And("I wait {int} seconds")
    public void iWaitSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000L);
    }
}
