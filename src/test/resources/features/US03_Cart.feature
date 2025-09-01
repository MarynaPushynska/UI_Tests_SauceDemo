@maryna
Feature: Shopping Cart functionality
  As a logged-in user
  I want to manage my cart and checkout
  So that I can complete my purchase

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  Scenario: TC-007] Add product to cart
    When I add the first product to the cart
    Then the cart icon should show 1 item


  Scenario: [TC-008] Remove product from cart
    When product was added to cart
    And remove the product from the cart
    Then the cart should be empty

  Scenario: [TC-009] Complete checkout
    Given  I have a product in the cart
    When I proceed to checkout and enter "John", "Doe", "12345"
    And I finish the checkout
    Then I should see the confirmation message "Thank you for your order!"
