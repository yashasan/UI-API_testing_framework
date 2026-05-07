@ui @smoke
Feature: Login functionality

Scenario Outline: Login with different credentials
  Given user launches the given application
  When user logs in with username "<username>" and password "<password>"
  Then home page should be "<result>"

Examples:
  | username | password    | result  |
  | student  | Password123 | success |
  | student  | wrongpass   | failure |
