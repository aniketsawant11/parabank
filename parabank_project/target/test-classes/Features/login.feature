Feature: Valid Login
  @Smoke
  Scenario: Login with valid credentials
    Given user is on the ParaBank login page
    When user enters valid username and password
    And clicks Login
    Then user should be redirected to Accounts Overview page
