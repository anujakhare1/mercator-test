Feature: SauceDemo Product Purchase

  Scenario: Login and add highest priced product to cart
    Given I navigate to the SauceDemo login page
    When I login with username "standard_user" and password "secret_sauce"
    And I select the highest priced item
    And I add the highest priced item to the cart
    Then the item should be in the cart
