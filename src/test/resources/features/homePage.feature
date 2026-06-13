Feature: HomePage

  Scenario: Validate a header is interactable
    Given User is on homepage
    When User goes through the header
    Then Corresponding pages should be displayed