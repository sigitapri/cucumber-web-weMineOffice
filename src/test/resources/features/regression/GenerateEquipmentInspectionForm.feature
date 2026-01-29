@regression
Feature: Generate Equipment Inspection Form
Background:
  Given the user opens the WeMineOffice
  And user input a registered username "reporter"
  And verify redirect to microsoft login
  And user logs in with valid microsoft password "Password123"
  Then verify login success

  Scenario: User opens an equipment inspection form
    Given user user on homepage
    And user open menu generate from
    And the user clicks button new submission
    And user input form name
    And user put field head safety as input select
    And user input option list type of head safety
    And user put field head safety evidence as image picker
    And user set field head safety mandatory
    And user put field eye safety as input select
    And user input  option list type of eye safety
    And user put field eye safety evidence as image picker
    And user set field eye safety mandatory
    And user put field body safety as input select
    And user input  option list type of body safety
    And user put field body safety evidence as image picker
    And user set field body safety mandatory
    And user put field foot safety as input select
    And user input  option list type of foot safety
    And user put field foot safety evidence as image picker
    And user set field foot safety mandatory
    And user click button generate form
    Then verify new submission generated


