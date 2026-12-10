Feature: Amazon.in Product Search

  Scenario: Search for a wireless mouse on Amazon.in
    Given I am on the Amazon India home page
    When I search for "wireless mouse"
    Then search results should be displayed

  Scenario Outline: Search multiple products on Amazon.in
    Given I am on the Amazon India home page
    When I search for "<product>"
    Then search results should be displayed

    Examples:
      | product           |
      | laptop stand      |
      | bluetooth speaker |

  Scenario: Sort search results by price low to high
    Given I am on the Amazon India home page
    When I search for "usb c cable"
    And I sort the results by price low to high
    Then search results should be displayed

  Scenario: Search for a non-existent product shows no results
    Given I am on the Amazon India home page
    When I search for "zxqwkjhgfdsa12345nonexistent"
    Then a no results message should be displayed
