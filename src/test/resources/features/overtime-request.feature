Feature: Overtime request submission
  Scenario: Open the overtime request form
    Given I open the overtime request page
    Then the overtime request page should be visible
    When I open the overtime request form
    Then the overtime request form should be displayed

  Scenario: Reject a non-PDF upload for overtime request
    Given I open the overtime request page
    And I open the overtime request form
    When I fill the overtime request form with valid data
    And I upload a non-PDF file for overtime request
    And I submit the overtime request form
    Then I should see an overtime PDF upload validation error
