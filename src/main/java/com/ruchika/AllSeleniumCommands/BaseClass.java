package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	protected WebDriver driver;
	WebDriverWait wait;

	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}

	public void teardown() {
		driver.quit();

	}

	protected WebElement isElementDisplayed(By by, int timeInSec) {

		return new WebDriverWait(driver, timeInSec).until(ExpectedConditions.visibilityOfElementLocated(by));

	}

	public WebElement isElementClickable(By by, int timeInSec) {
		return new WebDriverWait(driver, timeInSec).until(ExpectedConditions.elementToBeClickable(by));

	}

	public WebElement isElementPresent(By by, int timeInSec) {
		return new WebDriverWait(driver, timeInSec).until(ExpectedConditions.presenceOfElementLocated(by));
	}

}
