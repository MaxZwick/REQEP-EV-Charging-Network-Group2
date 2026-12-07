@E7
Feature: E7 Register
  As a Customer, I want to register at the EV Charging Network,
  so that I can use its Charging Stations with my own Customer Account.

  # US7.1: As a Customer, I want to register with my personal data,
  #        so that I get my own Customer Account.
  @US7.1
  Scenario Outline: Customer registers with name and email and gets an empty Customer Account
    When a Customer registers with the name "<name>" and the email "<email>"
    Then the Customer "<name>" with the email "<email>" is registered
    And the Customer "<name>" has a Customer Account with a Balance of 0.00 EUR

    Examples:
      | name          | email                     |
      | Anna Berger   | anna.berger@example.com   |
      | Felix Huber   | felix.huber@example.com   |
      | Sophie Wagner | sophie.wagner@example.com |
      | David Gruber  | david.gruber@example.com  |
      | Laura Steiner | laura.steiner@example.com |

  @US7.1
  Scenario: Every registered Customer gets an own Customer ID
    When the following Customers register:
      | name          | email                     |
      | Anna Berger   | anna.berger@example.com   |
      | Felix Huber   | felix.huber@example.com   |
      | Sophie Wagner | sophie.wagner@example.com |
      | David Gruber  | david.gruber@example.com  |
      | Laura Steiner | laura.steiner@example.com |
    Then 5 Customers are registered
    And the Customers have the following Customer IDs:
      | name          | customerId |
      | Anna Berger   | C001       |
      | Felix Huber   | C002       |
      | Sophie Wagner | C003       |
      | David Gruber  | C004       |
      | Laura Steiner | C005       |

  @US7.1
  Scenario: Customer cannot register with an invalid email
    When a Customer tries to register with the name "Max Muster" and the email "max.muster.example.com"
    Then the action is rejected with the message "The email 'max.muster.example.com' is not valid."
    And 0 Customers are registered
