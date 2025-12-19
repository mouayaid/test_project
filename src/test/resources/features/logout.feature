@LogoutTest
Feature: User Logout

  Background:
    Given the user is on the login page
    When the user enters a username as "standard_user"
    And the user enters a password as "secret_sauce"
    And clicks on the login button
    Then the user should be redirected to the inventory page


  @ValidLogout
  Scenario: Successful logout using side menu
    When the user opens the side menu
    And the user clicks on the logout button
    Then the user should be redirected to the login page

    @InvalidLogout
    Scenario: Clicking on about instead of logout
      When the user opens the side menu
      And the user clicks on the about button
      Then the user should be redirected to the login page
