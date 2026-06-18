Feature: Plant identification request submission
  Scenario: Open the plant identification request form
    Given I open the plant identification page
    Then the plant identification page should be visible
    When I open the plant identification form
    Then the plant identification form should be displayed

  Scenario: Reject a non-PDF upload for plant identification
    Given I open the plant identification page
    And I open the plant identification form
    When I fill the plant identification form with valid data
    And I upload a non-PDF file for plant identification
    And I submit the plant identification form
    Then I should see an identification PDF upload validation error
