Feature: E2 Charging Point
  As Owner I want to manage the Charging Points of my Stations
  so that Customers can charge their Electric Vehicles in AC or DC Charging Mode.

  Background:
    Given the following Stations exist
      | name          | address                             |
      | Praterstern   | Praterstern 1, 1020 Wien            |
      | Westbahnhof   | Europaplatz 2, 1150 Wien            |
      | Hauptbahnhof  | Am Hauptbahnhof 1, 1100 Wien        |
      | Schwedenplatz | Schwedenplatz 3, 1010 Wien          |
      | Karlsplatz    | Karlsplatz 5, 1040 Wien             |
      | Stephansplatz | Stephansplatz 2, 1010 Wien          |
      | Floridsdorf   | Franz-Jonas-Platz 1, 1210 Wien      |
      | Meidling      | Philadelphiabrücke 1, 1120 Wien     |
      | Kagran        | Wagramer Straße 94, 1220 Wien       |
      | Hütteldorf    | Hütteldorfer Straße 130, 1140 Wien  |

  # US05 Create Charging Point per Station
  # As Owner I want to create a Charging Point with AC or DC Charging Mode at a Station
  # so that Customers can charge their Electric Vehicles there.

  @US05
  Scenario: Create an AC Charging Point at a Station
    When the Owner creates the Charging Point "ST01-CP1" with the Charging Mode "AC" at the Station "Praterstern"
    Then the Station "Praterstern" has 1 Charging Point
    And the Charging Point "ST01-CP1" at the Station "Praterstern" has the Charging Mode "AC" and the status "Available"

  @US05
  Scenario: Create a DC Charging Point at a Station
    When the Owner creates the Charging Point "ST03-CP5" with the Charging Mode "DC" at the Station "Hauptbahnhof"
    Then the Station "Hauptbahnhof" has 1 Charging Point
    And the Charging Point "ST03-CP5" at the Station "Hauptbahnhof" has the Charging Mode "DC" and the status "Available"

  @US05
  Scenario: Create the Charging Points of all Stations
    When the Owner creates the following Charging Points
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
    Then the Stations have the following number of Charging Points
      | station       | numberOfChargingPoints |
      | Praterstern   | 3                      |
      | Westbahnhof   | 4                      |
      | Hauptbahnhof  | 5                      |
      | Schwedenplatz | 2                      |
      | Karlsplatz    | 3                      |
      | Stephansplatz | 2                      |
      | Floridsdorf   | 4                      |
      | Meidling      | 3                      |
      | Kagran        | 2                      |
      | Hütteldorf    | 5                      |

  @US05
  Scenario: Create a Charging Point with an ID that already exists at the Station
    Given the Station "Karlsplatz" has the Charging Point "ST05-CP1" with the Charging Mode "AC"
    When the Owner creates the Charging Point "ST05-CP1" with the Charging Mode "DC" at the Station "Karlsplatz"
    Then the error message "The Charging Point ST05-CP1 already exists." is shown
    And the Station "Karlsplatz" has 1 Charging Point

  # US06 View Charging Points per Station
  # As Owner I want to view all Charging Points of a Station
  # so that I know which Charging Points and Charging Modes the Station offers.

  @US06
  Scenario: View the Charging Points of a Station
    Given the following Charging Points exist
      | station     | chargingPointId | chargingMode |
      | Praterstern | ST01-CP1        | AC           |
      | Praterstern | ST01-CP2        | AC           |
      | Praterstern | ST01-CP3        | DC           |
      | Westbahnhof | ST02-CP1        | AC           |
      | Westbahnhof | ST02-CP2        | AC           |
      | Westbahnhof | ST02-CP3        | DC           |
      | Westbahnhof | ST02-CP4        | DC           |
    When the Owner views the Charging Points of the Station "Westbahnhof"
    Then the following Charging Points are shown
      | chargingPointId | chargingMode | status    |
      | ST02-CP1        | AC           | Available |
      | ST02-CP2        | AC           | Available |
      | ST02-CP3        | DC           | Available |
      | ST02-CP4        | DC           | Available |

  @US06
  Scenario: View the Charging Points of a Station without Charging Points
    When the Owner views the Charging Points of the Station "Kagran"
    Then no Charging Points are shown
