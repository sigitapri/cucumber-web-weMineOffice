Why i choose java, selenium, and cucumber 
Java has been used in test automation for many years and is proven to be stable for long-term projects. With strong OOP principles and type safety, Java makes automation code easier to maintain as the test suite grows.
Selenium is one of the most widely used UI automation frameworks with long-term community support. It supports all major browsers, ensuring consistent testing across different user environments. Selenium integrates seamlessly with Java, Cucumber, and popular test frameworks like TestNG and JUnit.
Cucumber allows tests to be written in a business-readable format using Gherkin syntax (Given / When / Then). Non-technical stakeholders can understand test scenarios, reducing miscommunication between teams. Test scenarios directly represent user behavior, not just technical implementation. Step definitions can be reused across multiple scenarios, reducing duplication and maintenance effort.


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


@regression @generateForm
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
