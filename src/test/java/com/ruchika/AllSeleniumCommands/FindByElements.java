package com.ruchika.AllSeleniumCommands;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FindByElements extends BaseClass{
	@Test
	public void findElements() {
		setup();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		List<WebElement> elements = driver.findElements(By.cssSelector("#column-right"));
		for(int i =0; i<elements.size();i++) {
			if(elements.get(i).getText().equals("Forgotten Password")) {
				elements.get(i).click();
				break;
			}
		}
		
	}
	
	
	

}
