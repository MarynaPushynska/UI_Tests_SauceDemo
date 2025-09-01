
Feature: Product Catalog functionality
  As a logged-in user
  I want to view and sort products
  So that I can choose what to buy


  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  Scenario: [TC-004] Display list of products after login
    Then I should see the product list with at least 1 item


    Scenario: [TC-005] Sort products by price
      When I sort products by "Price (low to high)"
      Then the products should be displayed in ascending order by price
