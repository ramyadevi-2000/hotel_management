Feature: Home Module Testing

  Scenario: Verify logo visibility
    Given User launches the application
    Then Logo should be visible

  
  Scenario: Verify order button
    Given User launches the application
    When User clicks order button
    Then User should navigate to login page

  Scenario: Verify Learn More button
    Given User launches the application
    When User clicks Learn More button
    Then User should navigate to About Us page


  
  Scenario: Verify Get Started button
    Given User launches the application
    When User clicks Get Started button
    Then User should navigate to login page