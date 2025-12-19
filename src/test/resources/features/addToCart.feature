@AddToCart
Feature: Add to Cart functionality

  Background:
    Given the user is on the login page
    When the user enters a username as "standard_user"
    And the user enters a password as "secret_sauce"
    And clicks on the login button
    Then the user should be redirected to the inventory page

  @ValidAddToCart
  Scenario: Successfully add a single item to cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should display "1"
    And the button should change to "Remove"

  @AddMultipleItems
  Scenario: Successfully add multiple items to cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user adds "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart badge should display "3"

  @ViewCart
  Scenario: View cart after adding items
    When the user adds "Sauce Labs Backpack" to the cart
    And the user clicks on the cart icon
    Then the user should be on the cart page
    And the cart should contain "Sauce Labs Backpack"

  @RemoveFromCart
  Scenario: Remove item from cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should display "1"
    When the user removes "Sauce Labs Backpack" from the cart
    Then the cart badge should not be displayed


  @InvalidNegativeTest
  Scenario: Intentional failure - Wrong cart badge count
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should display "7"