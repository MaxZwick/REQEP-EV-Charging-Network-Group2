@E5
Feature: E5 View Customers
  As the Owner, I want to view the Customers of my EV Charging Network,
  so that I know who uses it.

  Background:
    Given the following Customers are registered:
      | name          | email                     |
      | Anna Berger   | anna.berger@example.com   |
      | Felix Huber   | felix.huber@example.com   |
      | Sophie Wagner | sophie.wagner@example.com |
      | David Gruber  | david.gruber@example.com  |
      | Laura Steiner | laura.steiner@example.com |

  # US5.1: As the Owner, I want to see a list of all registered Customers,
  #        so that I know who uses my EV Charging Network.
  @US5.1
  Scenario: Owner sees all registered Customers with Customer ID, name and email
    When the Owner lists all registered Customers
    Then the list contains 5 Customers
    And the list shows the following Customers:
      | customerId | name          | email                     |
      | C001       | Anna Berger   | anna.berger@example.com   |
      | C002       | Felix Huber   | felix.huber@example.com   |
      | C003       | Sophie Wagner | sophie.wagner@example.com |
      | C004       | David Gruber  | david.gruber@example.com  |
      | C005       | Laura Steiner | laura.steiner@example.com |

  @US5.1
  Scenario: A newly registered Customer appears in the list
    Given a Customer registers with the name "Jonas Bauer" and the email "jonas.bauer@example.com"
    When the Owner lists all registered Customers
    Then the list contains 6 Customers
    And the list contains the Customer "Jonas Bauer" with the Customer ID "C006"
