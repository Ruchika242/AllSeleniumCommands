package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExplicitWaitDemo extends BaseClass {

	WebDriverWait wait;

	@BeforeMethod
	public void openUrl() {
		setup();

		driver.get("https://www.webroot.com/us/en/home/products/compare#see-pricing");
		driver.manage().window().maximize();
		

	}

	@Test
	public void explicitDemo() {
		WebElement acceptBtn = isElementDisplayed(By.xpath("(//button[text()='Accept All'])[1]"), 10);
		acceptBtn.click();

		WebElement buyNowButton = isElementClickable(By.xpath("(//a[text()='Buy now'])[2]"), 10);
		buyNowButton.click();

		WebElement emailTextBox = isElementPresent(By.xpath("//input[@type=\"email\"]"), 15);
		emailTextBox.sendKeys("abc@gmail.com");
	}

}
