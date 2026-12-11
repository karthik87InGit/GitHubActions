@smoke
Feature: Dynamic browser metrics table

  Scenario: Chrome CPU usage matches the summary
    Given I open the dynamic metrics table
    Then the Chrome CPU summary matches the Chrome row's CPU value
