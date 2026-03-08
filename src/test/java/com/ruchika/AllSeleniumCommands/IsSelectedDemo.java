package com.ruchika.AllSeleniumCommands;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IsSelectedDemo {
	
ChromeDriver driver;
	
	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		driver.manage().window().maximize();
	}
	
	
	//@Test
    //public void validateLogin() {
    	
    	//find all the elements to which you want to interact.
    	
    	//WebElement emailInput= driver.findElement(By.cssSelector("#input-email"));
    	//WebElement pwdInput= driver.findElement(By.cssSelector("#input-password"));
    	//WebElement loginButton = driver.findElement(By.cssSelector("input[value='Login']"));
    	
    	
    	//emailInput.sendKeys("chaudharyruchika24@gmail.com");
    	//pwdInput.sendKeys("Ravish@94");
    	//loginButton.click();
    	
    	//WebElement myAccount = driver.findElement(By.cssSelector("div#content>h2:first-of-type"));
    	//boolean mA= myAccount.isDisplayed();
    	//Assert.assertTrue(mA, "Login Unsucessful");
    	
    	//String mAText= myAccount.getText();
    	//Assert.assertEquals(mAText, "My Account", "My Account Text is not as expected");
    	
    //}
	
	
	
	
	
	@Test
	public void validateCheckboxSelected() {
		WebElement checkbox = driver.findElement(By.cssSelector("input[type='checkbox']"));
		System.out.println(checkbox.isSelected());
		checkbox.click();
		System.out.println(checkbox.isSelected());
		
		
		
		
	}
	
//	@AfterMethod
//	public void tearDown() {
//		driver.close();
//	}
	

}
