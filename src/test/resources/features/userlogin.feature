Feature: User Login Function
This feature is to implement user login functionality 

#Scenario: Valid Login
#Given User is on login page 
#When User enters credentials
#Then Should display list page 

#Scenario: Valid Login 
#Given User is on login page
#When User enters "standard_user" and "secret_sauce"
#Then Should display list page 

Scenario Outline: Valid Login 
Given User is on login page
When User enters "<Username>" and "<Password>"
Then Should display list page 

Examples:

|Username     |Password    |
|standard_user|secret_sauce|
|visual_user  |secret_sauce|



#Scenario: Invalid Login
#Given User is on login page 
#When User enters invalid credentials
#Then Should display error message 


#Scenario: Invalid Login 
#Given User is on login page
#When User enters invalid values "standard1" and "secret1"
#Then Should display error message 
