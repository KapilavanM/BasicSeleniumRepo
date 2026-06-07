Feature: Login feature

Scenario: Poitive scenario
Given User is on the login page
When User enters the username "student"
And User enter the password "Password123"
And User clicks on Login button
Then User is on the homepage
Then User logsout