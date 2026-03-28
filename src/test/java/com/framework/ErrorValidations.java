package com.framework;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.framework.part3.TestComponents.BaseTest;
import com.framework.part3.TestComponents.Retry;
import com.frameworkPart2.pageObject.CartPage;
import com.frameworkPart2.pageObject.CheckOutPage;
import com.frameworkPart2.pageObject.ConfirmationPage;
import com.frameworkPart2.pageObject.ProductCatalogue;

public class ErrorValidations extends BaseTest {
	
	@Test(retryAnalyzer = Retry.class)
	public void loginErorValidation() {
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("seleniumpractice01@gmail.com", "Selenium@123456");
		System.out.println(landingPage.getErrorMessage());
		Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());
	}
	
	@Test
	public void productErrorValidation() throws IOException, InterruptedException{
		
		String productName = "ZARA COAT 3";
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("seleniumpractice01@gmail.com", "Selenium@123");
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage = productCatalogue.gotCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		
		Assert.assertFalse(match);
		
	}
}
