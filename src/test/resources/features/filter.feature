@Filter
Feature: Product filtering and sorting functionality

  Background:
    Given the user is on the login page
    When the user enters a username as "standard_user"
    And the user enters a password as "secret_sauce"
    And clicks on the login button
    Then the user should be redirected to the inventory page

  @SortNameAtoZ
  Scenario: Sort products by name A to Z
    When the user sorts products by "Name (A to Z)"
    Then the products should be sorted alphabetically A to Z

  @SortNameZtoA
  Scenario: Sort products by name Z to A
    When the user sorts products by "Name (Z to A)"
    Then the products should be sorted alphabetically Z to A

  @SortPriceLowToHigh
  Scenario: Sort products by price low to high
    When the user sorts products by "Price (low to high)"
    Then the products should be sorted by price ascending

  @SortPriceHighToLow
  Scenario: Sort products by price high to low
    When the user sorts products by "Price (high to low)"
    Then the products should be sorted by price descending