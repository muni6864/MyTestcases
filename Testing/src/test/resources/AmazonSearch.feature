Feature: Amazon Search Auto-Suggestions

  Scenario: Capture and print search suggestions for iPhone
    Given the user opens the Amazon website
    When the user enters "iPhone" in the search box
    Then the user captures and prints all search suggestions separately