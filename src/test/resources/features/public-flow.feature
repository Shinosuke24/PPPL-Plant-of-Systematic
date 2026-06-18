Feature: Public navigation flow
  Scenario: Navigate through public pages
    Given I open the home page
    Then the home page should be displayed
    When I open the about page
    Then the about page should be displayed
    When I open the people page
    Then the people page should be displayed
    When I open the read and watch page
    Then the read and watch page should be displayed
    When I open the sign in page
    Then the sign in page should be displayed

  Scenario: Open the research portal from the home page
    Given I open the home page
    When I open the research portal from the student portal menu
    Then the research request page should be displayed
