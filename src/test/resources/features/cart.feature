Feature: Shopping Cart

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"

  @regression
  Scenario: Add the same item twice
    When the customer adds 1 "Pen" to the cart
    And the customer adds 2 "Pen" to the cart
    Then the cart should contain 3 "Pen"

  @regression
  Scenario: Remove an item
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @smoke
  Scenario: Empty cart total is zero
    Then the cart total should be $0.00

  @smoke
  Scenario: Subtotal of mixed items
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the subtotal should be $100.00

  @regression
  Scenario: Shipping is free above $50
    When the customer adds 1 "Headphones" to the cart
    Then the shipping cost should be $0.00

  @regression
  Scenario: Shipping is charged below $50
    When the customer adds 1 "Pen" to the cart
    Then the shipping cost should be $5.00

  @negative
  Scenario: Quantity zero is rejected
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should occur

  @negative
  Scenario: Eleventh unit is rejected
    Given the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error "Maximum 10 of any one item in the cart" should occur

  @negative
  Scenario: Removed item does not appear in the cart
    When the customer adds 1 "Notebook" to the cart
    But the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @regression
  Scenario Outline: Discount codes and shipping boundary
    Given a subtotal of $<subtotal>
    When the customer applies discount code "<code>"
    Then the discounted subtotal should be "<discountedSubtotal>"
    And the resulting shipping cost should be "<shipping>"

    Examples:
      | subtotal | code    | discountedSubtotal | shipping |
      | 60.00    | SAVE10  | 54.00               | 0.00     |
      | 99.00    | SAVE20  | 99.00               | 0.00     |
      | 100.00   | SAVE20  | 80.00               | 0.00     |
      | 40.00    | INVALID | ERROR               | N/A      |
      | 45.00    | NONE    | 45.00               | 5.00     |
      | 50.00    | NONE    | 50.00               | 0.00     |

  @regression
  Scenario: Add multiple items at once using a table
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Backpack   | 1        |
    Then the cart should contain 3 "Pen"
    And the cart should contain 2 "Notebook"
    And the cart should contain 1 "Backpack"

  @smoke
  Scenario: Verify subtotal and total using money parameter type
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the subtotal should equal $100.00
    And the total should equal $100.00

  Rule: Discount codes apply correctly based on subtotal

    Example: SAVE10 applies to any subtotal
      Given a subtotal of $60.00
      When the customer applies discount code "SAVE10"
      Then the discounted subtotal should be "54.00"

    Example: SAVE20 only applies above $100
      Given a subtotal of $99.00
      When the customer applies discount code "SAVE20"
      Then the discounted subtotal should be "99.00"

    Example: Invalid codes are rejected
      Given a subtotal of $40.00
      When the customer applies discount code "INVALID"
      Then the discounted subtotal should be "ERROR"