Feature: Account Registration
@End-To-End
  Scenario: Successful account registration
    Given user is on the ParaBank sign-up page
    When user enters valid personal details including First Name, Last Name, Address, and SSN
    Then creates a unique Username and Password
    Then clicks on Register
    And success message should display 