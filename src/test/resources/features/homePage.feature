Feature: HomePage

  Scenario: Validate a header is interactable
    Given User is on homepage
    When User goes through the header
    Then Corresponding pages should be displayed

  Scenario: Validate Search functionality
    Given User is on homepage
    When User searches for "Terms"
    Then Corresponding items should be displayed
