@tag
Feature: Purchase the order from Ecommerce website
	I want to use this template for my feature file
	
	Background:
	Given I landed on the Ecommerce Page
	
	@SubmitOrder
	Scenario Outline: Positive Test of Submitting the order
		Given Logged in with username <name> and password <password>
		When I add product <productName> to Cart
		And Checkout <productName> and submit the order
		Then "Thankyou for the order." message is displayed on Confirmation Page
		
		Examples:
			| name							| password		| productName |
			| seleniumpractice01@gmail.com	| Selenium@123	| ZARA COAT 3 |
