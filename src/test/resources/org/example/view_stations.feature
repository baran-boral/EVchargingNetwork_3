@US-02
Feature: US-02 View Stations
  As Owner
  I want to view all Stations
  so that I have an overview of my EV Charging Network

  @AC-02.1
  Scenario: AC-02.1 View all Stations of the EV Charging Network
    Given the following Stations exist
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
    When the Owner views the Stations
    Then the following Stations are shown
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

  @AC-02.2
  Scenario: AC-02.2 A new Station is shown in the overview
    Given the following Stations exist
      | name        | address                  |
      | Praterstern | Praterstern 1, 1020 Wien |
      | Westbahnhof | Europaplatz 2, 1150 Wien |
    When the Owner creates the Station "Karlsplatz" with the address "Karlsplatz 5, 1040 Wien"
    And the Owner views the Stations
    Then the following Stations are shown
      | name        | address                  |
      | Praterstern | Praterstern 1, 1020 Wien |
      | Westbahnhof | Europaplatz 2, 1150 Wien |
      | Karlsplatz  | Karlsplatz 5, 1040 Wien  |

  @AC-02.3
  Scenario: AC-02.3 View Stations when the EV Charging Network has no Stations
    Given the EV Charging Network has no Stations
    When the Owner views the Stations
    Then no Stations are shown
