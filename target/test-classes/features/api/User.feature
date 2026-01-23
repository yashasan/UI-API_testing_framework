@api @regression
Feature: User API

Scenario: Get user details
  Given user calls GET user api
  Then status code should be 200

