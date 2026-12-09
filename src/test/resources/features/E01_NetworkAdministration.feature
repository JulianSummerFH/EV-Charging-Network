Feature: Network Administration

  @US-001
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
    When the operator views all charging stations
    Then 10 charging stations should be displayed

  @US-001
  Scenario: View charging stations in an empty network
    Given the charging network contains no charging stations
    When the operator views all charging stations
    Then no charging stations should be displayed