package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseActionsExample extends BaseClass {
	
	Actions action;
	WebElement webElement;
	
	@BeforeMethod
	public void openUrl() {
		setup();
		driver.get("https://demoqa.com/tool-tips");
		driver.manage().window().maximize();
		action = new Actions(driver);
		
	}
	
	
   public void validateActionButton() {
	   
		WebElement clickbutton = isElementClickable(By.xpath("//button[text()='Click Me']"), 10);
	   // driver click first identify the element whether it is present or clickable or visible or not before clicking and then perform the action nd if does not able to perform action then it will block the execution and throw exception
		//clickbutton.click();
		//action click will just the click on the element irrespective it is visible or not and move further.
	   action.click(clickbutton).perform();
	   WebElement messageAfterClickButton = isElementDisplayed(By.xpath("//p[text()='You have done a dynamic click']"), 5);
	   Assert.assertEquals(messageAfterClickButton.getText(), "You have done a dynamic click", "Message not found");
   }
	
	
	public void validateRightClickButton() {
		WebElement rightClickbtn = isElementClickable(By.xpath("//button[text()='Right Click Me']"), 10);
		action.contextClick(rightClickbtn).perform();
		WebElement msgOnRightClick = isElementDisplayed(By.xpath("//p[text()='You have done a right click']"), 5);
		
		Assert.assertEquals(msgOnRightClick.getText(), "You have done a right click", "Message on right click not found");
	}
	
	
	public void validateDoubleClick() {
		WebElement doublieClickbtn = isElementClickable(By.cssSelector("button#doubleClickBtn"), 5);
		action.doubleClick(doublieClickbtn).perform();
		WebElement msgOnDoubleClick = isElementDisplayed(By.xpath("//p[text()='You have done a double click']"), 5);
		Assert.assertEquals(msgOnDoubleClick.getText(), "You have done a double click", "Message on double click not found");
	}
	
	@Test
	
	public void validateMouseHover() {
		WebElement mouseHoverbtn = isElementDisplayed(By.cssSelector("button#toolTipButton"), 5);
		action.moveToElement(mouseHoverbtn).perform();
		Assert.assertEquals(mouseHoverbtn.getAttribute("aria-describedby"), "buttonToolTip", "Message on mouse hover not found");
	}
}


    
