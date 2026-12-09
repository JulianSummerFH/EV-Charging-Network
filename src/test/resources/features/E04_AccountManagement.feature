Feature: Account Management

  @US-C01
  Scenario: Register a new customer account
    Given the following customers are registered:
      | id   | name          | email               | password |
      | CU01 | Anna Berger   | anna@example.com    | Test1234 |
      | CU02 | Lukas Weber   | lukas@example.com   | Test1234 |
      | CU03 | Maria Fischer | maria@example.com   | Test1234 |
      | CU04 | David Wagner  | david@example.com   | Test1234 |
    When a Customer registers with id "CU05", name "Laura Bauer", email "laura@example.com" and password "Test1234"
    Then 5 customers should be registered
    And the customer "CU05" should have the name "Laura Bauer" and email "laura@example.com"
    And the customer "CU05" should have an account balance of 0.0

  @US-C01
  Scenario: Reject registration with an existing email
    Given the following customers are registered:
      | id   | name        | email            | password |
      | CU01 | Anna Berger | anna@example.com | Test1234 |
    When a Customer registers with id "CU02", name "Laura Bauer", email "anna@example.com" and password "Test1234"
    Then the customer registration should be rejected
    And 1 customers should be registered
    And the customer "CU01" should have the name "Anna Berger" and email "anna@example.com"


  @US-C02
  Scenario: Log in with valid credentials
    Given the following customers are registered:
      | id   | name        | email            | password |
      | CU01 | Anna Berger | anna@example.com | Test1234 |
    When a Customer logs in with email "anna@example.com" and password "Test1234"
    Then the customer login should be successful
    And the logged in customer should have the id "CU01"

  @US-C02
  Scenario: Reject login with an incorrect password
    Given the following customers are registered:
      | id   | name        | email            | password |
      | CU01 | Anna Berger | anna@example.com | Test1234 |
    When a Customer logs in with email "anna@example.com" and password "WrongPassword"
    Then the customer login should be rejected


  @US-C05
  Scenario: View the balance of a customer account
    Given the following customers are registered:
      | id   | name        | email            | password |
      | CU01 | Anna Berger | anna@example.com | Test1234 |
    When the Customer views the account balance of "CU01"
    Then the displayed account balance should be 0.0

  @US-C05
  Scenario: Reject viewing the balance of an unknown customer
    Given the following customers are registered:
      | id   | name        | email            | password |
      | CU01 | Anna Berger | anna@example.com | Test1234 |
    When the Customer views the account balance of "CU99"
    Then the account balance request should be rejected