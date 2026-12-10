Feature: Amazon.in Add to Cart

  Scenario: Search a product and add it to the shopping cart
    Given I am on the Amazon India home page
    When I search for "logitech wireless mouse"
    And I click on the first product
    Then the product details page should open
    When I add the product to the cart
    And I open the shopping cart
    Then the cart should have at least 1 item

  Scenario: Verify product title matches between search results and product page
    Given I am on the Amazon India home page
    When I search for "sandisk pendrive 64gb"
    And I click on the first product
    Then the product details page should open
    And the product title should match the selected search result

  Scenario: Add a product to the cart and then remove it
    Given I am on the Amazon India home page
    When I search for "logitech wireless mouse"
    And I click on the first product
    Then the product details page should open
    When I add the product to the cart
    And I open the shopping cart
    Then the cart should have at least 1 item
    When I remove the item from the cart
    Then the cart should be empty
