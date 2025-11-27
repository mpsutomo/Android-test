Feature: End-to-End Shopping Journey

  @E2E_Shopping
  Scenario: Complete item purchase and login during checkout
    Given User is on the Home Screen
    When User adds an item to the cart
    Then The cart count should be "1"
    
    When User navigates to the Cart page
    And User proceeds to Checkout
    And User logs in with valid custom credentials
    Then User should be redirected to the Products title screen