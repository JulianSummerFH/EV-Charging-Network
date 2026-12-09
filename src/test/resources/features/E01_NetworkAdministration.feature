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