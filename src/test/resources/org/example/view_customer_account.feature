@US-15
Feature: US-15 View Customer Account
  As Customer
  I want to view my Customer Account
  so that I can check my Customer data

  Background:
    Given the following Customer Accounts exist
      | customerId | name         | email                |
      | C01        | Anna Huber   | anna.huber@mail.at   |
      | C02        | Lukas Gruber | lukas.gruber@mail.at |
      | C03        | Sarah Wagner | sarah.wagner@mail.at |
      | C04        | David Bauer  | david.bauer@mail.at  |
      | C05        | Lena Pichler | lena.pichler@mail.at |

  @AC-15.1
  Scenario: AC-15.1 View the own Customer Account
    When the Customer views the Customer Account "C03"
    Then the following Customer Account is shown
      | customerId | name         | email                | prepaidBalance |
      | C03        | Sarah Wagner | sarah.wagner@mail.at | 0.00           |
    And the Customer Account is shown as "Customer Account C03 | Name: Sarah Wagner | Email: sarah.wagner@mail.at | Prepaid Balance: 0.00 EUR"

  @AC-15.2
  Scenario: AC-15.2 View a Customer Account right after the Registration
    When the Customer creates the Customer Account "C06" with the name "Jonas Steiner" and the email "jonas.steiner@mail.at"
    And the Customer views the Customer Account "C06"
    Then the following Customer Account is shown
      | customerId | name          | email                 | prepaidBalance |
      | C06        | Jonas Steiner | jonas.steiner@mail.at | 0.00           |
    And the EV Charging Network has 6 Customer Accounts

  @AC-15.3
  Scenario Outline: AC-15.3 Reject an unknown or empty Customer ID
    When the Customer views the Customer Account "<customerId>"
    Then the error message "<message>" is shown
    And no Customer Account is shown

    Examples:
      | customerId | message                                  |
      | C09        | The Customer Account C09 does not exist. |
      | c01        | The Customer Account c01 does not exist. |
      |            | The Customer ID must not be empty.       |
