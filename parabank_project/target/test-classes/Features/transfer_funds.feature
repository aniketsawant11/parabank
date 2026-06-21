Feature: Transfer Funds

  @End-To-End
  Scenario: Successful fund transfer
    Given user logging with username "aniket_12345" and password "123"
    When user navigates to Transfer Funds page
    Then enters transfer amount "200"
    And selects From account and To account
    Then submits the transfer
    And balances of both accounts should update instantly
