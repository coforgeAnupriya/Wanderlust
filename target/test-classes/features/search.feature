@search
Feature: Search Airbnb listings

       Scenario: User searches destination and prints top 5 prices
  
            Given User is on Airbnb homepage
            When User enters destination "pune" 
            And User selects checkin and checkout dates
            And User clicks on search button
            Then User prints top 5 listing prices 
            