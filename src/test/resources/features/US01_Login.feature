

Feature: Login functionality
  As a user of SauceDemo
  I want to login with different credentials
  So that I can access the product catalog


  Scenario: [TC-001] Successful login with valid credentials
    Given User is on the login page
    When User enters valid username "standard_user" and password "secret_sauce"
    And User clicks the login button
    Then User should see the products page


  Scenario: [TC-002] Login fails with invalid password
    Given User is on the login page
    When User enters valid username "standard_user" and invalid password "wrong_pass"
    And User clicks the login button
    Then User should see an error message

  Scenario: [TC-003] Login fails with empty username and password
    Given User is on the login page
    When User leaves username and password fields empty
    And Clicks on login button
    Then User should see an error message "Epic sadface: Username is required"