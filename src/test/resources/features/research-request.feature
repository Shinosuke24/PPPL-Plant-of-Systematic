Feature: Research request submission
  Scenario: Open the research request form
    Given I open the research request page
    Then the research request page should be visible
    When I open the research request form
    Then the research request form should be displayed

  Scenario: Reject a non-PDF upload
    Given I open the research request page
    And I open the research request form
    When I fill the research request form with valid data
    And I upload a non-PDF file
    And I submit the research request form
    Then I should see a PDF upload validation error
