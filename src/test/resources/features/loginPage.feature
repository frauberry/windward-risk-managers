Feature: Login Page

  Scenario: Sign in Errors are displayed when user signs in with empty fields
    Given User is on Login page
    When ser signs in with empty fields
    Then Inline Errors should be displayed