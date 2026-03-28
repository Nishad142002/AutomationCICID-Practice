package com.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.framework.part3.TestComponents.BaseTest;
import com.frameworkPart2.pageObject.CartPage;
import com.frameworkPart2.pageObject.CheckOutPage;
import com.frameworkPart2.pageObject.ConfirmationPage;
import com.frameworkPart2.pageObject.LandingPage;
import com.frameworkPart2.pageObject.ProductCatalogue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinations extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on the Ecommerce Page")
	public void I_landed_on_the_Ecommerce_Page() throws IOException {
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = landingPage.loginApplication(username, password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_added_product_to_cart(String productName) {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_order(String productName) throws InterruptedException {
		CartPage cartPage = productCatalogue.gotCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		
		Assert.assertTrue(match);
		
		CheckOutPage checkOutPage = cartPage.checkOut();
		checkOutPage.selectCountry("India");
		
		confirmationPage= checkOutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on Confirmation Page")
	public void message_dispalyed_confirmationPage(String string) {
		String confirmationMessage = confirmationPage.getConfirmationMessage();
		System.out.println(confirmationMessage);
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}
	
	@Then("^\"([^\"]*)\" message is displayed")
	public void somthing_message_is_dispalyed(String strArgl) {
		Assert.assertEquals(strArgl, landingPage.getErrorMessage());
		driver.close();
	}
	
}
