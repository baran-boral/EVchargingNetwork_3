@US-14
Feature: US-14 Create Customer Account
  As Customer
  I want to create a Customer Account
  so that I am allowed to charge my Electric Vehicle

  Background:
    Given the EV Charging Network has no Customer Accounts

  @AC-14.1
  Scenario: AC-14.1 Create a Customer Account that starts with a Prepaid Balance of 0.00 EUR
    When the Customer creates the Customer Account "C01" with the name "Anna Huber" and the email "anna.huber@mail.at"
    Then the EV Charging Network has 1 Customer Account
    And the Customer Account "C01" has the name "Anna Huber", the email "anna.huber@mail.at" and the Prepaid Balance 0.00 EUR

  @AC-14.2
  Scenario: AC-14.2 Create the 5 Customer Accounts of the EV Charging Network
    When the Customers create the following Customer Accounts
      | customerId | name         | email                 |
      | C01        | Anna Huber   | anna.huber@mail.at    |
      | C02        | Lukas Gruber | lukas.gruber@mail.at  |
      | C03        | Sarah Wagner | sarah.wagner@mail.at  |
      | C04        | David Bauer  | david.bauer@mail.at   |
      | C05        | Lena Pichler | lena.pichler@mail.at  |
    Then the EV Charging Network has 5 Customer Accounts
    And the Customer Account "C05" has the name "Lena Pichler", the email "lena.pichler@mail.at" and the Prepaid Balance 0.00 EUR

  @AC-14.3
  Scenario: AC-14.3 Reject a Customer ID that already exists
    Given the following Customer Accounts exist
      | customerId | name       | email              |
      | C01        | Anna Huber | anna.huber@mail.at |
    When the Customer creates the Customer Account "C01" with the name "Lukas Gruber" and the email "lukas.gruber@mail.at"
    Then the error message "The Customer Account C01 already exists." is shown
    And the EV Charging Network has 1 Customer Account
    And the Customer Account "C01" has the name "Anna Huber", the email "anna.huber@mail.at" and the Prepaid Balance 0.00 EUR

  @AC-14.4
  Scenario Outline: AC-14.4 Reject a Customer Account with empty or invalid data
    When the Customer creates the Customer Account "<customerId>" with the name "<name>" and the email "<email>"
    Then the error message "<message>" is shown
    And the EV Charging Network has 0 Customer Accounts

    Examples:
      | customerId | name         | email                | message                                     |
      |            | Anna Huber   | anna.huber@mail.at   | The Customer ID must not be empty.          |
      | C02        |              | lukas.gruber@mail.at | The Customer name must not be empty.        |
      | C03        | Sarah Wagner |                      | The Customer email must not be empty.       |
      | C04        | David Bauer  | david.bauer.mail.at  | The email david.bauer.mail.at is not valid. |
