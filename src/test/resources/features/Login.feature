@login
Feature: User Login Functionality

  Background:
    Given the user is on the landing page

  @login-data-driven
  Scenario Outline: Login with multiple credentials
    When the user navigates to the login page
    When the user enters email "<email>" and password "<password>"
    And the user clicks the login button
    Then the login result should be "<expectedResult>"

    Examples:
      | email                    | password     | expectedResult |
      | vvcvdf@sdad.com          | Password123  | success        |
      | invalid@test.com         | Password123  | failure        |
      | dsdas@gmail.com          | wrongpass    | failure        |
      | invalid-email            | Password123  | failure        |


