package com.frameworkPart2.pageObject;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.frameworkPart2.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;
	
	// *** class 160
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(driver, this); //this line assign the driver to FindBy so he can locate the elments
	}
	
 	// ***Notes :- 
 	// PageFactory design patter = it is use to find an element on the web page it is a simplified
 	// way of driver.findement
	
	// @FindBy(id ="userEmail") => driver.findElement(By.id("userEmail"));
 	
// 	WebElement userEmail = driver.findElement(By.id("userEmail"));
 	@FindBy(id = "userEmail")
 	WebElement userEmail;
 	
// 	WebElement userPassword = driver.findElement(By.id("userPassword"));
 	@FindBy(id = "userPassword")
 	WebElement userPassword;
 	
// 	WebElement loginBtn = driver.findElement(By.id("login"));
 	@FindBy(id = "login")
 	WebElement loginBtn;
 	
 	@FindBy(css = "[class*='flyInOut']")
 	WebElement errorMessage;
 	
 	public void goTo(String webLink) {
 		driver.get(webLink);
 	}

 	// Login Test
 	public ProductCatalogue loginApplication(String email, String password) {
 		userEmail.sendKeys(email);
 		userPassword.sendKeys(password);
 		
 		loginBtn.click();
 		
 		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
 		return productCatalogue;
 	}
 	
 	public String getErrorMessage() {
 		waitForWebElementToAppear(errorMessage);
 		return errorMessage.getText();
 	}

}
