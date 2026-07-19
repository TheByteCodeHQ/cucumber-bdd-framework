@login
Feature: Login
  As a user of the store
  I want to log in with my credentials
  So that I can access the product catalog

  Background:
    Given I am on the login page

  @smoke
  Scenario: Standard user logs in successfully
    When I log in as a standard user
    Then I should land on the products page

  Scenario Outline: Invalid credentials show an error
    When I log in with username "<username>" and password "<password>"
    Then I should see a login error containing "<errorFragment>"

    Examples:
      | username           | password       | errorFragment           |
      | locked_out_user     | secret_sauce   | locked out              |
      | standard_user       | wrong_password | do not match            |
      | invalid_user        | secret_sauce   | do not match            |
