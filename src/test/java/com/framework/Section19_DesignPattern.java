package com.framework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.frameworkPart2.pageObject.CartPage;
import com.frameworkPart2.pageObject.CheckOutPage;
import com.frameworkPart2.pageObject.ConfirmationPage;
import com.frameworkPart2.pageObject.LandingPage;
import com.frameworkPart2.pageObject.ProductCatalogue;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Section19_DesignPattern {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		String productName = "ZARA COAT 3";
		String country = "India";
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.manage().window().maximize();	
//		driver.get("https://rahulshettyacademy.com/client");
		
		// *** class 159 :
		LandingPage landingPage = new LandingPage(driver);
		
		// *** class 160
		landingPage.goTo("https://rahulshettyacademy.com/client");
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("seleniumpractice01@gmail.com", "Selenium@123");
		
		List<WebElement> allProdcuts = productCatalogue.getProductList();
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

}
