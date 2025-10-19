Feature: Get all users

  Scenario: Successfully fetch all users
    Given the get base API is ready
    When I send a GET request to fetch all users
    Then the Get API should return status code