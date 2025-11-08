Feature: User Login
   @Smoke
  Scenario: Successful login with valid credentials
    Given user is on the login page
    When user enters valid username and password
    And clicks on the login button
    Then user should be redirected to the Homepage

  Scenario: Unsuccessful login with invalid password
    Given user is on the login page
    When user enters valid username and invalid password
    Then user should see an error message
