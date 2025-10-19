Feature: Login API Testing

  Scenario: Verify user login with valid credentials
    Given the login API is ready
    When send a POST request with valid username and password
    Then user should receive a valid token in response