Feature: View and Update Project Specific Library functionality

  Scenario Outline: View and update EPD details in Project Specific Library

    Given Login page
    When Enter username "<username>" and password "<Password>"
    And Click on the login button
    Then Logged in based on "<expectedstatus>"
    Then User navigates to Estimate Revisions Management Page for View and Update
    Then User navigate to Project Specific Library section for View and Update
    Then User clicks on use existing from another baseline
    Then User selects estimate from the popup
    Then User clicks on save
    Then User views Project Specific Library
    Then User clicks on View or Update button
    And User updates the EPD details in the popup
    And User clicks on save button in the popup
    Then Updated EPD details should be highlighted in Project Specific Library
    When User clicks on save button in Project Specific Library Page
    Then User should verify the updated EPD details in the popup
    Then User clicks on close button
    Then User should verify the resource is added in Dynamic Carbon Library
    Then User navigates to Dynamic Carbon Library
    Then User searches the updated resource in Dynamic Carbon Library
    Then User should verify the updated value in the Unassured tab

    Examples:
      | username       | Password | expectedstatus |
      | meenal.singhal | singmeen | success        |
