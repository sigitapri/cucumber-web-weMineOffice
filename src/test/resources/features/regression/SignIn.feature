@regression @login
Feature: Login
  Scenario: User signs in WeMineOffice
    Given the user opens the WeMineOffice
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with valid microsoft password "Password123"
    Then verify login success

  Scenario: User sign in with unregister username
    Given the user opens the WeMineOffice
    And user input unregistered username "retppoter"
    Then verify display an error message username

  Scenario: User sign in with invalid password
    Given the user opens the WeMineOffice
    And user input a registered username "reporter"
    And verify redirect to microsoft login
    And user logs in with invalid microsoft password "pssss123123"
    Then verify display an error message password