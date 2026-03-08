package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DropdownBySelectDeomo extends BaseClass{
	
	@BeforeMethod
	public void launch() {
		setup();
		driver.get("https://www.webroot.com/us/en/cart?key=9C8868A3-2846-4BC4-AAFC-C7B9B69AF60C");
		driver.manage().window().maximize();
	}
	
	@Test
	public void validateSelectDropdown() {
		
	    sleep();
		WebElement acceptCookies= driver.findElement(By.xpath("(//button[text()='Accept All'])[1]"));
		acceptCookies.click();
		WebElement country = driver.findElement(By.cssSelector("select[name='billing.country']"));
		Select sc = new Select(country);
		sc.selectByIndex(4);
		//sc.selectByValue("AL");
		//sc.selectByVisibleText("Canada");
		
		
		
	}
	
	public void selectFromDropdown(WebElement element, String visibleText) {
		Select sc= new Select(element);
		sc.selectByVisibleText(visibleText);
		
		
	}

	public void sleep() {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
