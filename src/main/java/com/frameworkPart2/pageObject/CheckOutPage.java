package com.frameworkPart2.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.frameworkPart2.AbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents {
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[placeholder = 'Select Country']")
	WebElement selectCountrySearch;
	
	@FindBy(xpath = "(//button[contains(@class, 'ta-item')])[2]")
	WebElement selectCountry;
	
	@FindBy(css = ".action__submit")
	WebElement submitBtn;
	
	By resultBy = By.cssSelector(".ta-results");
	
	public void selectCountry(String country) {
		Actions a = new Actions(driver);
		
		a.sendKeys(selectCountrySearch, country).build().perform();
		
		waitForElementToAppear(resultBy);
		
		selectCountry.click();
	}
	
	public ConfirmationPage submitOrder() {
		submitBtn.click();
		return new ConfirmationPage(driver);
	}
	
	
	
	
	
	
	
}
