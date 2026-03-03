@PhaseOne

Feature: Task CRUD Management

Background: User Log in #common steps of each scenario we add here this will execute before each scenario
Given User is logged in 

@SmokeTest
Scenario: Create a new task
#Given User is logged in 
When User creates a new Task

@RegressionTest
Scenario: View Task detail
#Given User is logged in 
When User views task details

#@SmokeTest @RegressionTest
Scenario: Delete task
#Given User is logged in 
When User deletes task 