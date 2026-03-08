package com.ruchika.AllSeleniumCommands;

import java.util.concurrent.TimeUnit;

import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionsAttribute;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertExample extends BaseClass {
	

	
	
	@BeforeMethod
	//Also tried with diff data types, it works smoothly
	public  void  openUrl() {
		setup(); // if we will not call this method then NullPointerException comes because driver becomes null.. 
		driver.get("https://demoqa.com/alerts");//If we will not pass url into "" then IllegalArgumentException comes.
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, 10);//if we add less time than expected and alert is not present then it will throw TimeOutException
		
		
		
		
	}
	
	@Test
	public void  validateGeneralAlert() {
		WebElement generalClickAlertBtn = driver.findElement(By.cssSelector("button#alertButton"));// If we use incorrect incorrect locator then it will throw InvalidSelectorException
	
		//WebElement generalClickAlertBtn= isElementClickable(By.cssSelector("button#alertButton"), 5);
		generalClickAlertBtn.click();
		
		driver.switchTo().alert().accept();
		
	}
	
	
	@Test
	public void validateTimedAlert() {
		
		WebElement timeAlertbtn = isElementClickable(By.cssSelector("button#timerAlertButton"), 6);
		timeAlertbtn.click();
		
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());// If this explicit wait is not used then it will throw NoAlertPresentException
		alert.accept();
		
		
		
		
	}
	
	
	@Test
	public void validatePromptAlert() {
		//WebElement promptAlertBtn = driver.findElement(By.cssSelector(""));
		WebElement promptAlertBtn = isElementClickable(By.cssSelector("button#promtButton"), 6);
		promptAlertBtn.click();
		
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys("abc");
		alert.accept();
	}
	
	@AfterMethod
	public void closeBrowser() {
		teardown();
	}
	
	

}
