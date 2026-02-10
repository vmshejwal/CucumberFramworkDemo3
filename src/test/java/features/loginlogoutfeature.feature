Feature: User Login and Logout Functionality

  Scenario: Successful login and logout with evidence capture
    Given the user has opened the application URL successfully
    When the user clicks on the login button
    And enters valid login credentials
    Then the user captures evidence of successful login
    When the user clicks on the logout button
    Then the user captures evidence of the login page displayed correctly
