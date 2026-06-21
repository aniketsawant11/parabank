Feature: Database Response
@Smoke
  Scenario: Request loan
    Given user is logg into ParaBank
    When user submits a loan request
    Then backend should respond with loan confirmation

  Scenario: Account balance check
    Given user is log into ParaBank
    When user requests account balance
    Then backend should return correct balance to frontend
