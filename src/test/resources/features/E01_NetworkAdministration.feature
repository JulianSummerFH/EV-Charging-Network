Feature: Network Administration

  @US-O01
  Scenario: View all charging stations
    Given the charging network contains the following charging stations:
      | id  | name               |
      | S01 | Vienna Central     |
      | S02 | Vienna West        |
      | S03 | Graz Central       |
      | S04 | Linz Central       |
      | S05 | Salzburg Central   |
      | S06 | Innsbruck Central  |
      | S07 | Klagenfurt Central |
      | S08 | St. Poelten        |
      | S09 | Eisenstadt         |
      | S10 | Bregenz            |
    When the Owner views all charging stations
    Then 10 charging stations should be displayed
    And the following charging stations should be displayed:
      | id  | name               |
      | S01 | Vienna Central     |
      | S02 | Vienna West        |
      | S03 | Graz Central       |
      | S04 | Linz Central       |
      | S05 | Salzburg Central   |
      | S06 | Innsbruck Central  |
      | S07 | Klagenfurt Central |
      | S08 | St. Poelten        |
      | S09 | Eisenstadt         |
      | S10 | Bregenz            |

  @US-O01
  Scenario: View charging stations in an empty network
    Given the charging network contains no charging stations
    When the Owner views all charging stations
    Then no charging stations should be displayed

  @US-O02
  Scenario: Create a new charging station
    Given the charging network contains no charging stations
    When the Owner creates a charging station with id "S01" and name "Vienna Central"
    Then 1 charging stations should be displayed
    And the charging station "S01" should have the name "Vienna Central"

  @US-O02
  Scenario: Reject a charging station with a duplicate id
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner creates a charging station with id "S01" and name "Vienna West"
    Then the charging station creation should be rejected
    And 1 charging stations should be displayed
    And the charging station "S01" should have the name "Vienna Central"

  @US-O03
  Scenario: Update an existing charging station
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner updates the charging station "S01" with name "Vienna North"
    Then the charging station "S01" should have the name "Vienna North"
    And 1 charging stations should be displayed

  @US-O03
  Scenario: Reject updating a non-existing charging station
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner updates the charging station "S99" with name "Vienna North"
    Then the charging station update should be rejected
    And the charging station "S01" should have the name "Vienna Central"
    And 1 charging stations should be displayed

  @US-O05
  Scenario: View chargers at a charging station
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
      | S02 | Vienna West    |
    And the charging network contains the following chargers:
      | id  | stationId | type | status    |
      | C01 | S01       | AC   | AVAILABLE |
      | C02 | S01       | DC   | AVAILABLE |
      | C03 | S02       | AC   | AVAILABLE |
      | C04 | S02       | DC   | AVAILABLE |
    When the Owner views the chargers at charging station "S01"
    Then 2 chargers should be displayed
    And the following chargers should be displayed:
      | id  | stationId | type | status    |
      | C01 | S01       | AC   | AVAILABLE |
      | C02 | S01       | DC   | AVAILABLE |

  @US-O05
  Scenario: View chargers at a station without chargers
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner views the chargers at charging station "S01"
    Then 0 chargers should be displayed

  @US-O06
  Scenario: Add an AC charger to a charging station
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner adds charger "C01" of type "AC" to charging station "S01"
    Then 1 chargers should be displayed
    And the following chargers should be displayed:
      | id  | stationId | type | status    |
      | C01 | S01       | AC   | AVAILABLE |

  @US-O06
  Scenario: Add a DC charger to a charging station
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    When the Owner adds charger "C02" of type "DC" to charging station "S01"
    Then 1 chargers should be displayed
    And the following chargers should be displayed:
      | id  | stationId | type | status    |
      | C02 | S01       | DC   | AVAILABLE |

  @US-O05
  Scenario: View chargers across all ten charging stations
    Given the charging network contains the following charging stations:
      | id  | name               |
      | S01 | Vienna Central     |
      | S02 | Vienna West        |
      | S03 | Graz Central       |
      | S04 | Linz Central       |
      | S05 | Salzburg Central   |
      | S06 | Innsbruck Central  |
      | S07 | Klagenfurt Central |
      | S08 | St. Poelten        |
      | S09 | Eisenstadt         |
      | S10 | Bregenz            |
    And the charging network contains the following chargers:
      | id  | stationId | type | status    |
      | C01 | S01       | AC   | AVAILABLE |
      | C02 | S01       | DC   | AVAILABLE |
      | C03 | S02       | AC   | AVAILABLE |
      | C04 | S02       | DC   | AVAILABLE |
      | C05 | S03       | AC   | AVAILABLE |
      | C06 | S03       | DC   | AVAILABLE |
      | C07 | S04       | AC   | AVAILABLE |
      | C08 | S04       | DC   | AVAILABLE |
      | C09 | S05       | AC   | AVAILABLE |
      | C10 | S05       | DC   | AVAILABLE |
      | C11 | S06       | AC   | AVAILABLE |
      | C12 | S06       | DC   | AVAILABLE |
      | C13 | S07       | AC   | AVAILABLE |
      | C14 | S07       | DC   | AVAILABLE |
      | C15 | S08       | AC   | AVAILABLE |
      | C16 | S08       | DC   | AVAILABLE |
      | C17 | S09       | AC   | AVAILABLE |
      | C18 | S09       | DC   | AVAILABLE |
      | C19 | S10       | AC   | AVAILABLE |
      | C20 | S10       | DC   | AVAILABLE |
    When the Owner views the chargers at charging station "S10"
    Then 2 chargers should be displayed
    And the following chargers should be displayed:
      | id  | stationId | type | status    |
      | C19 | S10       | AC   | AVAILABLE |
      | C20 | S10       | DC   | AVAILABLE |

  @US-O07
  Scenario: Set a charger to occupied
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    And the charging network contains the following chargers:
      | id  | stationId | type | status    |
      | C01 | S01       | AC   | AVAILABLE |
    When the Owner sets the status of charger "C01" to "OCCUPIED"
    Then the charger "C01" should have the status "OCCUPIED"

  @US-O07
  Scenario: Set a charger to out of order
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    And the charging network contains the following chargers:
      | id  | stationId | type | status    |
      | C01 | S01       | DC   | AVAILABLE |
    When the Owner sets the status of charger "C01" to "OUT_OF_ORDER"
    Then the charger "C01" should have the status "OUT_OF_ORDER"

  @US-O07
  Scenario: Set an occupied charger back to available
    Given the charging network contains the following charging stations:
      | id  | name           |
      | S01 | Vienna Central |
    And the charging network contains the following chargers:
      | id  | stationId | type | status   |
      | C01 | S01       | AC   | OCCUPIED |
    When the Owner sets the status of charger "C01" to "AVAILABLE"
    Then the charger "C01" should have the status "AVAILABLE"