Feature: Add a new user to the system

  Scenario: Successfully add a new user
    Given the base API is ready
    And I have valid user details with Id , username, email , and password
    When I send a POST request to create a new user
    Then the API should return status code