

Feature: Purchase the order from ecommerce website
 
 Background:
Given  I landed on Ecomerce Page

 Scenario Outline: Happy path of submitt order

	Given  Login with username <name> and password <password>
	When Adding product <productName> to the cart
	And Checkout <productName> and submit order
	Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page
	
	Examples:
	|name							| password				|	productName	|
	|barathtest77@gmail.com		 	| Test@123				|	ZARA COAT 3 |
	
	