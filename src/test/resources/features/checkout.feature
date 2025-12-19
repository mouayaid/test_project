@Checkout
Feature: Checkout Process

  Background:
    Given the user is on the login page
    When the user enters a username as "standard_user"
    And the user enters a password as "secret_sauce"
    And clicks on the login button
    Then the user should be redirected to the inventory page

  @ValidCheckout
  Scenario: Complete checkout with valid information
    When the user adds "Sauce Labs Backpack" to the cart
    And the user clicks on the cart icon
    And the user clicks on checkout button
    And the user enters first name "mouayaid"
    And the user enters last name "chatti"
    And the user enters postal code "12345"
    And the user clicks continue
    And the user clicks finish
    Then the user should see order confirmation message

  @InvalidCheckoutEmptyFields
  Scenario: Attempt checkout with empty required fields
    When the user adds "Sauce Labs Backpack" to the cart
    And the user clicks on the cart icon
    And the user clicks on checkout button
    And the user clicks continue without entering information
    Then an error message should be displayed for first name

  @InvalidCheckoutMissingLastName
  Scenario: Attempt checkout with missing last name
    When the user adds "Sauce Labs Backpack" to the cart
    And the user clicks on the cart icon
    And the user clicks on checkout button
    And the user enters first name "mouayaid"
    And the user enters postal code "12345"
    And the user clicks continue
    Then an error message should be displayed for last name