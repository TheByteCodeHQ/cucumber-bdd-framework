package com.thebytecodehq.context;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Cucumber's PicoContainer object factory creates one fresh instance of
 * every class in the step-def constructor graph per scenario, then discards
 * it. That's what makes this safe for parallel execution without a
 * ThreadLocal: TestContext (and the WebDriver it holds) is never shared
 * across scenarios, even when they run on the same thread pool.
 *
 * It also doubles as a scenario-scoped key/value bag so step libraries
 * that don't know about each other (e.g. a login step and a checkout step)
 * can pass data forward without coupling to each other's classes.
 */
public class TestContext {

    private WebDriver driver;
    private final Map<String, Object> scenarioData = new HashMap<>();

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public void put(String key, Object value) {
        scenarioData.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) scenarioData.get(key);
    }
}
