@US-01
Feature: US-01 Create Station
  As Owner
  I want to create a Station with name and address
  so that the Station becomes part of my EV Charging Network

  Background:
    Given the EV Charging Network has no Stations

  @AC-01.1
  Scenario: AC-01.1 Create a Station with name and address
    When the Owner creates the Station "Praterstern" with the address "Praterstern 1, 1020 Wien"
    Then the EV Charging Network has 1 Station
    And the Station "Praterstern" has the address "Praterstern 1, 1020 Wien"

  @AC-01.2
  Scenario: AC-01.2 Create the 10 Stations of the EV Charging Network
    When the Owner creates the following Stations
      | name          | address                            |
      | Praterstern   | Praterstern 1, 1020 Wien           |
      | Westbahnhof   | Europaplatz 2, 1150 Wien           |
      | Hauptbahnhof  | Am Hauptbahnhof 1, 1100 Wien       |
      | Schwedenplatz | Schwedenplatz 3, 1010 Wien         |
      | Karlsplatz    | Karlsplatz 5, 1040 Wien            |
      | Stephansplatz | Stephansplatz 2, 1010 Wien         |
      | Floridsdorf   | Franz-Jonas-Platz 1, 1210 Wien     |
      | Meidling      | Philadelphiabrücke 1, 1120 Wien    |
      | Kagran        | Wagramer Straße 94, 1220 Wien      |
      | Hütteldorf    | Hütteldorfer Straße 130, 1140 Wien |
    Then the EV Charging Network has 10 Stations
    And the Station "Hütteldorf" has the address "Hütteldorfer Straße 130, 1140 Wien"

  @AC-01.3
  Scenario: AC-01.3 Reject a Station whose name already exists
    Given the Station "Karlsplatz" with the address "Karlsplatz 5, 1040 Wien" exists
    When the Owner creates the Station "Karlsplatz" with the address "Resselpark 1, 1040 Wien"
    Then the error message "The Station Karlsplatz already exists." is shown
    And the EV Charging Network has 1 Station
    And the Station "Karlsplatz" has the address "Karlsplatz 5, 1040 Wien"

  @AC-01.4
  Scenario Outline: AC-01.4 Reject a Station without name or address
    When the Owner creates the Station "<name>" with the address "<address>"
    Then the error message "<message>" is shown
    And the EV Charging Network has 0 Stations

    Examples:
      | name        | address                  | message                                |
      |             | Praterstern 1, 1020 Wien | The Station name must not be empty.    |
      | Praterstern |                          | The Station address must not be empty. |
