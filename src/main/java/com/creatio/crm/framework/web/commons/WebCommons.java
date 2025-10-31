package com.creatio.crm.framework.web.commons;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Properties;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.reports.Reports;
import com.creatio.crm.framework.utilies.PropUtil;

public class WebCommons {

	// This class used to have all common methods related to selenium

	public WebDriver driver = new BasePage().getDriver();
	Properties prop = PropUtil.readData("Config.Properties");

	// Method to Launch the application
	public void launchApplication() {
		driver.get(prop.getProperty("url"));
	}

	// Method to scroll the element
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", element);
	}

	// Method to click the element
	public void click(WebElement element) {
		scrollToElement(element);
		element.click();
	}

	// Method to click the hidden element
	public void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);
	}

	// Method to double click the element
	public void doubleClick(WebElement element) {
		scrollToElement(element);
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}

	// Method to enter the text in to the text box
	public void enterText(WebElement textbox, String value) {
		scrollToElement(textbox);
		textbox.clear();
		textbox.sendKeys(value);
	}

	// Method to select the checkbox for the element
	public void checkbox(WebElement checkbox, boolean status) {
		scrollToElement(checkbox);
		if (checkbox.isSelected() != status) {
			checkbox.click();
		}
	}

	// Method to Select the dropdown options
	public void selectDropdown(WebElement dropdown, String selectBy, String option) {
		scrollToElement(dropdown);
		Select s = new Select(dropdown);
		if (selectBy.equalsIgnoreCase("VisibleText")) {
			s.selectByVisibleText(option);
		} else if (selectBy.equalsIgnoreCase("Value")) {
			s.selectByValue(option);
		} else if (selectBy.equalsIgnoreCase("Index")) {
			s.selectByIndex(Integer.parseInt(option));
		}

	}

	// Method to wait
	public void wait(int seconds) {

		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	// Method to Implicit Wait
	public void implicitWait(int seconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}

	// Method to Explicit Wait
	public void waitforElement(By locator, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, 0));
	}

	// Method to Explicit Wait
	public void waitforElement(WebElement element, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Method to Explicit Wait
	public void waitforElementDisappeard(WebElement element, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// Method to take Window Screenshot
	public static String takeWindowscreenshot(WebDriver driver, String nameandformat) {
		String filePath = System.getProperty("user.dir") + "/Screenshots/" + nameandformat;
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(screenshot, new File(filePath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return filePath;
	}

	// Method to take Element Screenshot
	public static String takeElementcreenshot(WebElement element, String nameandformat) {
		String filePath = System.getProperty("user.dir") + "/Screenshots/" + nameandformat;
		File screenshot = element.getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(screenshot, new File(filePath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return filePath;
	}

	public String getElementText(WebElement element) {

		return element.getText();

	}

	public String getAttributeValue(WebElement element, String attribute) {

		return element.getAttribute(attribute);

	}

	public String getTitle(WebElement element) {

		return driver.getTitle();

	}

	public boolean isElementDisplayed(WebElement element) {

		return element.isDisplayed();

	}

	public boolean isElementEnabled(WebElement element) {

		return element.isEnabled();

	}

	public String uniqueId(String format) {

		SimpleDateFormat sdf = new SimpleDateFormat(format);
		String uniqueId = sdf.format(Calendar.getInstance().getTime());
		return uniqueId;

	}

	public void switchToAlertAccept() {

		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	public void switchToAlertDismiss() {

		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public void getAlertText() {

		Alert alert = driver.switchTo().alert();
		alert.getText();
	}

	public void switchtoFrame(int index) {

		driver.switchTo().frame(index);
	}

	public void switchtoFrame(String nameorId) {

		driver.switchTo().frame(nameorId);
	}

	public void switchtoFrame(WebElement frameelement) {

		driver.switchTo().frame(frameelement);
	}

	public void switchtoDefaultContent() {

		driver.switchTo().defaultContent();
	}

	public String getWindowHandle() {

		return driver.getWindowHandle();
	}

	public Set<String> getWindowHandles() {

		return driver.getWindowHandles();
	}

	public void switchtoWindow(String handle) {

		driver.switchTo().window(handle);

	}

	public String getCurrentUrl() {

		return driver.getCurrentUrl();
	}

	public void log(String status, String message) {

		if (status.equalsIgnoreCase("pass")) {

			Reports.logger.pass(message);

		} else if (status.equalsIgnoreCase("fail")) {

			Reports.logger.fail(message);

		} else if (status.equalsIgnoreCase("warning")) {

			Reports.logger.warning(message);

		} else if (status.equalsIgnoreCase("info")) {

			Reports.logger.info(message);

		}

	}
	
	

}
