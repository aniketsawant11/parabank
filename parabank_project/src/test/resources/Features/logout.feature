Feature: Logout
  @End-To-End @Smoke
  Scenario: Successful logout
    Given user is logged into ParaBank
    When user clicks on Log Out
    Then user should be redirected to the home page
    And session should be terminated
