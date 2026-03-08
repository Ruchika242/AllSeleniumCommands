package com.ruchika.AllSeleniumCommands;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ImpilictWaitDemo extends BaseClass {
	
	@BeforeMethod
	
	public void getURL() {
		setup();
		
		driver.get("https://www.webroot.com/us/en/cart?key=9C8868A3-2846-4BC4-AAFC-C7B9B69AF60C");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
	}
	@Test
	public void implictWait() {
		WebElement acceptCookies = driver.findElement(By.xpath("(//button[text()='Accept All'])[1]"));
		acceptCookies.click();
		WebElement country = driver.findElement(By.cssSelector("select[name='billing.country']"));
		Select sc = new Select(country);
		sc.selectByIndex(4);
		
	}

}
