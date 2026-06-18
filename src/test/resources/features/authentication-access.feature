Feature: Access control and authentication redirects
  Scenario: Unauthenticated user is redirected when accessing the dashboard
    Given I open the dashboard page
    Then the browser should be redirected to the sign in page

  Scenario: Unauthenticated user is redirected when accessing the admin approvals page
    Given I open the admin approvals page
    Then the browser should be redirected to the sign in page
