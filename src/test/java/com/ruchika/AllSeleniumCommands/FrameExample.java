package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameExample extends BaseClass {
	
	@BeforeMethod
	
	public  void  openUrl() {
		setup();  
		driver.get("https://demoqa.com/frames");
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, 10);
		

	}
	
	
	@Test
	public void validateTextInFrame() {
		driver.switchTo().frame("frame1");
		WebElement frameText = isElementDisplayed(By.cssSelector("h1#sampleHeading"), 5);
		
		Assert.assertEquals(frameText.getText(), "This is a sample page", "Text not as expected");
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//div[text()='Elements']")).click();
		driver.switchTo().frame("frame2");
		WebElement frame2Text = isElementClickable(By.cssSelector("h1#sampleHeading"), 5);
		Assert.assertEquals(frame2Text.getText(), "This is a sample page", "Text2 not as expected");
		
		
		
	}
}
