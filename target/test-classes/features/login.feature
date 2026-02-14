

Feature: Login functionality

       Scenario: User logs in with valid credentials
       
       credentials
            Given User is on login page
            When User enters username and password
            And User clicks on login button
            Then User should be logged in successfully 
            