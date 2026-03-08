package com.ruchika.AllSeleniumCommands;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PracticeForm extends BaseClass {

	Actions actions;

	@BeforeMethod
	public void openUrl() {
		setup();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, 10);

	}

	@Test
	public void fillRegistrationForm() {
		WebElement firstNameInput = isElementClickable(By.cssSelector("input#firstName"), 5);
		firstNameInput.sendKeys("Ruchi");

		WebElement lastNameInput = isElementClickable(By.cssSelector("input#lastName"), 5);
		lastNameInput.sendKeys("Chaudhary");

		WebElement emailInput = isElementClickable(By.cssSelector("input#userEmail"), 2);
		emailInput.sendKeys("ruchi92@gmail.com");

		WebElement genderFemailRadioBtn = isElementClickable(By.xpath("//input[@value='Female']"), 3);
		genderFemailRadioBtn.click();

		WebElement mobNumInput = isElementClickable(By.cssSelector("#userNumber"), 3);
		mobNumInput.sendKeys("4378786160");

		WebElement dobTextbox = isElementClickable(By.cssSelector("#dateOfBirthInput"), 3);
		dobTextbox.click();

		WebElement yearDropdown = isElementClickable(By.xpath("//select[@class='react-datepicker__year-select']"), 5);
		yearDropdown.click();

		Select sc = new Select(yearDropdown);
		sc.selectByVisibleText("1992");

		WebElement monthDropdown = isElementClickable(By.xpath("//select[@class='react-datepicker__month-select']"), 5);
		monthDropdown.click();

		Select sc2 = new Select(monthDropdown);
		sc2.selectByVisibleText("September");

		WebElement daySelection = isElementClickable(
				By.xpath("//div[@aria-label='Choose Tuesday, September 15th, 1992']"), 5);
		daySelection.click();

		WebElement subjectInput = isElementClickable(By.cssSelector("div>input#subjectsInput"), 5);
		subjectInput.sendKeys("Eng");
		subjectInput.sendKeys(Keys.ARROW_DOWN);
		subjectInput.sendKeys(Keys.ENTER);
		
		subjectInput.sendKeys("Physics");
		subjectInput.sendKeys(Keys.ARROW_DOWN);
		subjectInput.sendKeys(Keys.ENTER);

		WebElement hobbyRadiobtn = isElementClickable(By.cssSelector("div>input#hobbies-checkbox-3"), 5);
		hobbyRadiobtn.click();

		WebElement uploadPicture = isElementClickable(By.cssSelector("input#uploadPicture"), 10);

		uploadPicture.sendKeys("C:\\Users\\Deepak\\Downloads\\Interview Questions Java.docx");

		WebElement currentAddressTextbox = isElementClickable(By.cssSelector("textarea#currentAddress"), 5);
		
        JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1000)"	);

		currentAddressTextbox.sendKeys("Brampton");

		

		//WebElement selectState =isElementClickable(By.id("state"), 5);
		//selectState.sendKeys("Haryana");
		//selectState.sendKeys(Keys.ARROW_DOWN);
		//selectState.sendKeys(Keys.ENTER);

		WebElement submitButton = isElementClickable(By.xpath("//button[text()='Submit']"), 5);
		submitButton.click();

		WebElement closeBtn = isElementClickable(By.cssSelector("button#closeLargeModal"), 2);
		closeBtn.click();

	}

}
