package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class QaBrainsForm extends BaseClass {
	
	
	@BeforeMethod
	public void openUrl() {
		setup();
		driver.get("https://practice.qabrains.com/ecommerce/login");
		driver.manage().window().maximize();
		wait= new WebDriverWait(driver, 10);
		
	}
	
	@Test
	public void validateFormSubmission() {
		WebElement emailID = isElementClickable(By.id("email"), 10);
		emailID.sendKeys("test@qabrains.com");
		
		WebElement passwordInput = isElementClickable(By.id("password"), 10);
		passwordInput.sendKeys("Password123");
		
		WebElement loginBtn = isElementClickable(By.xpath("//button[@type='submit']"), 10);
		loginBtn.click();
		
		
		WebElement addToCartSunglass = isElementClickable(By.xpath("(//button[text()='Add to cart'])[3]"), 10);
		addToCartSunglass.click();
		
		WebElement cartBtn = isElementClickable(By.xpath("(//span[@role='button'])[1]"), 10);
		cartBtn.click();
		
		WebElement addQty = isElementClickable(By.xpath("(//button[@type='button'])[4]"), 10);
		addQty.click();
		
		WebElement removeSecAddedProduct = isElementClickable(By.xpath("(//div[@class='mt-3']//button[text()='Remove'])[2]"), 10);
		
		removeSecAddedProduct.click();
		
		WebElement removePopupBtn = isElementClickable(By.xpath("(//button[text()='Remove'])[3]"), 10);
		removePopupBtn.click();
		
		WebElement againAdd1MoreQtyOf1Product = isElementClickable(By.xpath("//button[text()='+']"), 10);
		againAdd1MoreQtyOf1Product.click();
		
		WebElement checkOutBtn = isElementClickable(By.xpath("//span[text()='Checkout']"), 5);
		checkOutBtn.click();
		
		WebElement firstNameTextBox = isElementClickable(By.xpath("//input[@placeholder='Ex. John']"), 10);
		firstNameTextBox.sendKeys("Ruchi");
		
		
		WebElement lastNameTextBox = isElementClickable(By.xpath("//input[@placeholder='Ex. Doe']"), 10);
	    lastNameTextBox.sendKeys("Chaudhary");
	    
	    WebElement zipCodeTextBox = isElementClickable(By.xpath("//input[@value='1207']"), 10);
	    zipCodeTextBox.clear();
	    zipCodeTextBox.sendKeys("L7A5L3");
	    
	    WebElement continueBtn = isElementClickable(By.xpath("//span[text()='Continue']"), 10);
	    continueBtn.click();
	    
	    WebElement finishBtn = isElementClickable(By.xpath("//span[text()='Finish']"), 10);
	    finishBtn.click();
	    
	    WebElement completeOrder = isElementDisplayed(By.xpath("//h3[text()='Thank you for your order!']"), 5);
	    Assert.assertEquals(completeOrder.getText(), "THANK YOU FOR YOUR ORDER!", "This message is not displayed");
	    
	    teardown();
		
		
		
		
	}
	
	
	

}
