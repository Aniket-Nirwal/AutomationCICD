Feature: Subitting Order on Ecommerce Website
  I want to use this template for my feature file

Background:
Given I landed on Ecommerce Page
  
  Scenario Outline: Positive Test of Submitting the Order
    Given Logged in with <username> and <password>
    When Add <productName> to the cart
    And Checkout <productName> and submit Order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage  

    Examples: 
      | username  									| password 								 | productName   |
      | "aniketNirwal@gmail.com" 		|     "AniketTesting@10" 	 | "ZARA COAT 3" |
