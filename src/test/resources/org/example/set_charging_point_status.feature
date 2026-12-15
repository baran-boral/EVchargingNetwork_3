@US-07
Feature: US-07 Set Charging Point Status
  As Owner
  I want to set the Charging Point Status to Available or Out of Order
  so that Customers only use Charging Points that work

  Background:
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
    And the following Charging Points exist
      | station       | chargingPointId | chargingMode |
      | Praterstern   | ST01-CP1        | AC           |
      | Praterstern   | ST01-CP2        | AC           |
      | Praterstern   | ST01-CP3        | DC           |
      | Westbahnhof   | ST02-CP1        | AC           |
      | Westbahnhof   | ST02-CP2        | AC           |
      | Westbahnhof   | ST02-CP3        | DC           |
      | Westbahnhof   | ST02-CP4        | DC           |
      | Hauptbahnhof  | ST03-CP1        | AC           |
      | Hauptbahnhof  | ST03-CP2        | AC           |
      | Hauptbahnhof  | ST03-CP3        | AC           |
      | Hauptbahnhof  | ST03-CP4        | DC           |
      | Hauptbahnhof  | ST03-CP5        | DC           |
      | Schwedenplatz | ST04-CP1        | AC           |
      | Schwedenplatz | ST04-CP2        | DC           |
      | Karlsplatz    | ST05-CP1        | AC           |
      | Karlsplatz    | ST05-CP2        | AC           |
      | Karlsplatz    | ST05-CP3        | DC           |
      | Stephansplatz | ST06-CP1        | AC           |
      | Stephansplatz | ST06-CP2        | AC           |
      | Floridsdorf   | ST07-CP1        | AC           |
      | Floridsdorf   | ST07-CP2        | AC           |
      | Floridsdorf   | ST07-CP3        | DC           |
      | Floridsdorf   | ST07-CP4        | DC           |
      | Meidling      | ST08-CP1        | AC           |
      | Meidling      | ST08-CP2        | DC           |
      | Meidling      | ST08-CP3        | DC           |
      | Kagran        | ST09-CP1        | AC           |
      | Kagran        | ST09-CP2        | DC           |
      | Hütteldorf    | ST10-CP1        | AC           |
      | Hütteldorf    | ST10-CP2        | AC           |
      | Hütteldorf    | ST10-CP3        | AC           |
      | Hütteldorf    | ST10-CP4        | DC           |
      | Hütteldorf    | ST10-CP5        | DC           |

  @AC-07.1
  Scenario: AC-07.1 Set a Charging Point to Out of Order
    When the Owner sets the Charging Point Status of the Charging Point "ST01-CP3" at the Station "Praterstern" to "Out of Order"
    Then the Charging Point "ST01-CP3" at the Station "Praterstern" has the Charging Mode "DC" and the status "Out of Order"
    And the Charging Point "ST01-CP1" at the Station "Praterstern" has the Charging Mode "AC" and the status "Available"
    And the Charging Point "ST01-CP2" at the Station "Praterstern" has the Charging Mode "AC" and the status "Available"

  @AC-07.2
  Scenario: AC-07.2 Set the Charging Point Status of Charging Points at several Stations
    When the Owner sets the following Charging Point Status
      | station       | chargingPointId | status       |
      | Westbahnhof   | ST02-CP4        | Out of Order |
      | Hauptbahnhof  | ST03-CP1        | Out of Order |
      | Stephansplatz | ST06-CP2        | Out of Order |
      | Floridsdorf   | ST07-CP3        | Out of Order |
      | Kagran        | ST09-CP2        | Available    |
    Then the Charging Points have the following Charging Point Status
      | station       | chargingPointId | status       |
      | Westbahnhof   | ST02-CP3        | Available    |
      | Westbahnhof   | ST02-CP4        | Out of Order |
      | Hauptbahnhof  | ST03-CP1        | Out of Order |
      | Stephansplatz | ST06-CP1        | Available    |
      | Stephansplatz | ST06-CP2        | Out of Order |
      | Floridsdorf   | ST07-CP3        | Out of Order |
      | Kagran        | ST09-CP2        | Available    |

  @AC-07.3
  Scenario: AC-07.3 Set a Charging Point that is Out of Order back to Available
    Given the Charging Point "ST05-CP2" at the Station "Karlsplatz" is "Out of Order"
    When the Owner sets the Charging Point Status of the Charging Point "ST05-CP2" at the Station "Karlsplatz" to "Available"
    Then the Charging Point "ST05-CP2" at the Station "Karlsplatz" has the Charging Mode "AC" and the status "Available"

  @AC-07.4
  Scenario: AC-07.4 The new Charging Point Status is shown in the Charging Points of the Station
    Given the Charging Point "ST10-CP2" at the Station "Hütteldorf" is "Out of Order"
    When the Owner sets the Charging Point Status of the Charging Point "ST10-CP5" at the Station "Hütteldorf" to "Out of Order"
    And the Owner views the Charging Points of the Station "Hütteldorf"
    Then the following Charging Points are shown
      | chargingPointId | chargingMode | status       |
      | ST10-CP1        | AC           | Available    |
      | ST10-CP2        | AC           | Out of Order |
      | ST10-CP3        | AC           | Available    |
      | ST10-CP4        | DC           | Available    |
      | ST10-CP5        | DC           | Out of Order |

  @AC-07.5
  Scenario: AC-07.5 Reject setting a Charging Point to Occupied
    Given the Charging Point "ST08-CP1" at the Station "Meidling" is "Out of Order"
    When the Owner sets the Charging Point Status of the Charging Point "ST08-CP1" at the Station "Meidling" to "Occupied"
    Then the error message "The Charging Point Status Occupied can only be set by a Charging Session." is shown
    And the Charging Point "ST08-CP1" at the Station "Meidling" has the Charging Mode "AC" and the status "Out of Order"

  @AC-07.6
  Scenario Outline: AC-07.6 Reject an unknown Station, an unknown Charging Point or an empty Charging Point Status
    When the Owner sets the Charging Point Status of the Charging Point "<chargingPointId>" at the Station "<station>" to "<status>"
    Then the error message "<message>" is shown
    And the Charging Point "ST04-CP1" at the Station "Schwedenplatz" has the Charging Mode "AC" and the status "Available"

    Examples:
      | station       | chargingPointId | status       | message                                      |
      | Donauinsel    | ST11-CP1        | Out of Order | The Station does not exist.                  |
      | Schwedenplatz | ST04-CP9        | Out of Order | The Charging Point ST04-CP9 does not exist.  |
      | Schwedenplatz | ST04-CP1        |              | The Charging Point Status must not be empty. |
