@generic
Feature: Generic navigation using the common step library
  Demonstrates that CommonWebSteps alone is enough to automate a new page
  with zero new Java - only CSS selectors in the feature file.

  Scenario: Search on a public site using only generic steps
    When I navigate to "https://duckduckgo.com"
    And I enter "Cucumber BDD Java" into the element with selector "#searchbox_input"
    And I click on the element with selector "#searchbox_homepage button[type='submit']"
    Then the element with selector "#react-layout" should be visible
