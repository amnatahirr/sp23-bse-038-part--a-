Feature: Shopping Cart

  Scenario: Add one item to the cart
    Given an empty cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"

  Scenario: Add the same item twice
    Given an empty cart
    When the customer adds 1 "Pen" to the cart
    And the customer adds 2 "Pen" to the cart
    Then the cart should contain 3 "Pen"

  Scenario: Remove an item
    Given an empty cart
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  Scenario: Empty cart total is zero
    Given an empty cart
    Then the cart total should be $0.00

  Scenario: Subtotal of mixed items
    Given an empty cart
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the subtotal should be $100.00

  Scenario: Shipping is free above $50
    Given an empty cart
    When the customer adds 1 "Headphones" to the cart
    Then the shipping cost should be $0.00

  Scenario: Shipping is charged below $50
    Given an empty cart
    When the customer adds 1 "Pen" to the cart
    Then the shipping cost should be $5.00


  Scenario: Quantity zero is rejected
     Given an empty cart
     When the customer tries to add 0 "Pen" to the cart
     Then an error "Quantity must be at least 1" should occur

  Scenario: Eleventh unit is rejected
     Given an empty cart
     And the customer adds 10 "Pen" to the cart
     When the customer tries to add 1 "Pen" to the cart
     Then an error "Maximum 10 of any one item in the cart" should occur

  Scenario: Removed item does not appear in the cart
     Given an empty cart
     When the customer adds 1 "Notebook" to the cart
     But the customer removes "Notebook" from the cart
     Then the cart should not contain "Notebook"