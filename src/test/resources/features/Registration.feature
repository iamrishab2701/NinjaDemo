@registration
Feature: User Registration Functionality

  Background:
    Given the user is on the landing page

  @valid-registration @smoke
  Scenario: Successful user registration with valid details
    When the user navigates to the registration page
    Then the user should see the registration page
    When the user fills the registration form with following details and submit:
      | firstName | John              |
      | lastName  | Doe               |
      | email     | sdsds@sdad.com   |
      | telephone | 1234567890        |
      | password  | Password123       |
    Then the user should see account created confirmation

  @registration-boundary @negative
  Scenario Outline: Registration with boundary value testing
    When the user navigates to the registration page
    When the user fills registration form with "<fieldName>" as "<value>"
    And the user clicks the privacy policy checkbox
    And the user clicks the continue button
    Then the user should see field validation error "<expectedError>"

    Examples:
      | fieldName | value | expectedError                                     |
      | firstName |       | First Name must be between 1 and 32 characters!   |
      | lastName  |       | Last Name must be between 1 and 32 characters!    |
      | email     |       | E-Mail Address does not appear to be valid!       |
      | telephone | 12    | Telephone must be between 3 and 32 characters!    |
      | password  | 123   | Password must be between 4 and 20 characters!     |