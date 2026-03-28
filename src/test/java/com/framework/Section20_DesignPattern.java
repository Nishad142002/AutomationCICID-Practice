package com.framework;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.framework.part3.TestComponents.BaseTest;
import com.frameworkPart2.AbstractComponents.OrderPage;
import com.frameworkPart2.pageObject.CartPage;
import com.frameworkPart2.pageObject.CheckOutPage;
import com.frameworkPart2.pageObject.ConfirmationPage;
import com.frameworkPart2.pageObject.LandingPage;
import com.frameworkPart2.pageObject.ProductCatalogue;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Section20_DesignPattern extends BaseTest {
	
	String productName = "ZARA COAT 3";

	@Test
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException{
		
		String productName = "ZARA COAT 3";
		String country = "India";
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("seleniumpractice01@gmail.com", "Selenium@123");
//		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		productCatalogue.addProductToCart(productName);
		
		CartPage cartPage = productCatalogue.gotCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		
		Assert.assertTrue(match);
		
		CheckOutPage checkOutPage = cartPage.checkOut();
		checkOutPage.selectCountry(country);
		
		ConfirmationPage confirmationPage= checkOutPage.submitOrder();
		String confirmationMessage = confirmationPage.getConfirmationMessage();
		
		System.out.println(confirmationMessage);
		
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));
	}
	
	// ***first way of data provider
//	@DataProvider
//	public Object[][] getaData(){
//		return new Object[][]  {{"seleniumpractice01@gmail.com", "Selenium@123", "ZARA COAT 3"}, {"seleniumpractice02@gmail.com", "Selenium@446", "ADIDAS ORIGINAL"}};
//	}
	
	
	@DataProvider
	public Object[][] getaData() throws IOException{
		// *** second way of data provider
		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "seleniumpractice01@gmail.com");
//		map.put("password", "Selenium@123");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "seleniumpractice02@gmail.com");
//		map1.put("password", "Selenium@446");
//		map1.put("product", "ADIDAS ORIGINAL");
		
		// *** Third way of data provider
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\com\\framework\\part4\\data\\PurchaseOrder.json");
		return new Object [][]  {{data.get(0)}, {data.get(1)}};
	}
	
	
	
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() throws InterruptedException {
		ProductCatalogue productCatalogue = landingPage.loginApplication("seleniumpractice01@gmail.com", "Selenium@123");
		OrderPage orderpage = productCatalogue.gotoOrdersPage();
		
		Boolean result = orderpage.verifyOrderDisplay(productName);
		
		Assert.assertTrue(result);
	}

}
