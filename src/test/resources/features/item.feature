Feature: Item Management feature

#Scenario: Adding items to cart 
#Given User is on login page 
#And User enters credentials
#|standard_user|secret_sauce|
#When User adds item
#|Sauce Labs Backpack|
#Then item should be added to cart 


#Scenario: Adding items to cart 
#Given User is on login page 
#And User enters credentials
#|Username     |Password    |
#|standard_user|secret_sauce|
#When User adds item
#|itemname           |
#|Sauce Labs Backpack|
#Then item should be added to cart 




Scenario Outline: Adding items to cart 
Given User is on login page 
And User enters credentials "standard_user" and "secret_sauce"
When User adds item
Then item should be added to cart 





