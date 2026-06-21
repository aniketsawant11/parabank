Feature: Bill Payment
@End-To-End
  Scenario: Successful bill payment
    Given user is logged into ParaBank
    When user navigates to Bill Pay page
    And enters payee details with name "John Doe", address "123 Main St", city "thane",state "maharashtra",zipcode "400604",phone "1234567890",account number "98765"
    And enters amount "500"
    And submits the payment
    Then a confirmation message should be displayed
    And the transaction should appear in account history