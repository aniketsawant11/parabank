Feature: Homepage Accessibility
@Smoke
  Scenario: Homepage loads successfully
    Given user navigates to ParaBank home page
    Then the Login portal should be displayed
    And the top navigation bar should be visible
