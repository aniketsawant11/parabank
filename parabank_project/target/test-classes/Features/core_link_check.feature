Feature: Core Link Check
@Smoke
  Scenario: Verify essential navigation links
    Given user is logged into CoreLink
    When user clicks on Open New Account
    Then the Open New Account page should load
    When user clicks on Accounts Overview
    Then the Accounts Overview page should load
    When user clicks on Transfer Funds
    Then the Transfer Funds page should load
