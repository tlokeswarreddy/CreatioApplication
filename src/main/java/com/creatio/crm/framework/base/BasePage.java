package com.creatio.crm.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.creatio.crm.framework.reports.Reports;

public class BasePage extends Reports {

	private static WebDriver driver = null;

	// This is the method to Launch the browser based on type of browser
	@BeforeMethod(alwaysRun = true)
	@Parameters(value = "browser")
	public void setBrowser(String browser) {

		if (browser.equalsIgnoreCase("Chrome")) {

			driver = new ChromeDriver();

		} else if (browser.equalsIgnoreCase("Firefox")) {

			driver = new FirefoxDriver();

		} else if (browser.equalsIgnoreCase("Edge")) {

			driver = new EdgeDriver();

		} else {

			Assert.fail("Invalid Browser");

		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();

	}

	// This Method used to close the browser
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {

		driver.quit();

	}

	// Method to share browser details for other classes
	public WebDriver getDriver() {

		return driver;

	}

	// Method to Update/modify browser details for other classes
	public void setDriver(WebDriver newDriver) {

		driver = newDriver;

	}

}
