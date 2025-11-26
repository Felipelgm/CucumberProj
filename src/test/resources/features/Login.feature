Feature: User story 12345 - Login related scenarios

  Background:
  Background:
    #Given user is able to access HRMS application


  @login @yasir @sprint1 @ana
  Scenario: Valid admin login
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully

  @invalid @sprint1
  Scenario: Invalid admin login
    When user enters invalid username and password
    And user clicks on login button
    Then user is able to see error message






