package com.thebytecodehq.runners;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

/**
 * Entry point picked up by Surefire (see pom.xml <includes>). Uses the
 * JUnit Platform Suite engine rather than the older cucumber-junit runner,
 * which is what unlocks cucumber.execution.parallel.* configuration -
 * scenarios run in parallel, not just feature files.
 *
 * Tag filtering is config-driven: run only smoke tests with
 *   mvn test -Dcucumber.filter.tags="@smoke"
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.thebytecodehq.stepdefs,com.thebytecodehq.hooks")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-report/report.html, json:target/cucumber-report/report.json")
@ConfigurationParameter(key = Constants.EXECUTION_DRY_RUN_PROPERTY_NAME, value = "false")
public class CucumberRunner {
}
