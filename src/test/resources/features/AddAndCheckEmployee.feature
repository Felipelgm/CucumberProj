Feature: Add employees in the system


  Background:
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully

    @test1
  Scenario:Add and search employee
    When user clicks on PIM option
    And user clicks on Add Employee button
    And user enters firstname and middle name and lastname
    And copy and store the new employee ID
    And user clicks on save button
    Then employee is added succesfully
    When user clicks on employee list option
    And user clicks on Employee Id
    And user enters valid employee id
    And user clicks on search button
    Then user is able to see the employee details