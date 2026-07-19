package com.thebytecodehq.stepdefs.login;

import com.thebytecodehq.context.TestContext;
import com.thebytecodehq.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * FEATURE-SPECIFIC step library. Unlike CommonWebSteps, these steps speak
 * business language ("a standard user") rather than CSS selectors, and are
 * backed by a page object rather than a raw locator string. This is the
 * layer to grow per-project; CommonWebSteps stays project-agnostic and gets
 * copied as-is into new frameworks.
 */
public class LoginSteps {

    private final TestContext testContext;
    private LoginPage loginPage;

    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        testContext.getDriver().get("https://www.saucedemo.com");
        loginPage = new LoginPage(testContext.getDriver());
    }

    @When("I log in as a standard user")
    public void iLogInAsAStandardUser() {
        loginPage.loginAs("standard_user", "secret_sauce");
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWith(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("I should land on the products page")
    public void iShouldLandOnProductsPage() {
        assertEquals("Products", loginPage.getPageTitle());
    }

    @Then("I should see a login error containing {string}")
    public void iShouldSeeALoginErrorContaining(String expectedFragment) {
        assertTrue(loginPage.getErrorMessage().contains(expectedFragment),
                "Expected login error to contain: " + expectedFragment);
    }
}
