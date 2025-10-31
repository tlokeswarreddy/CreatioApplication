package com.creatio.crm.framework.listeners;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentTest;
import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.reports.Reports;
import com.creatio.crm.framework.web.commons.WebCommons;


public class TestListener extends Reports implements ITestListener {
	
	
	
	public void onTestStart(ITestResult result) {

		String testMethodName = result.getMethod().getMethodName();

		startReporting(testMethodName);
		logger.pass("Test Excection is started for test case : " + testMethodName);

	}
	 
	public void onTestSuccess(ITestResult result) {

		String testMethodName = result.getMethod().getMethodName();
		logger.pass("Test Excection is Success for test case : " + testMethodName);
		stopReporting();

	}
	 
	public void onTestFailure(ITestResult result) {
		String testMethodName = result.getMethod().getMethodName();
		
		logger.fail("Test Excection is failed for test case : " + testMethodName);
		logger.fail(
				"Test Excection is failed for test case due to Error" + result.getThrowable().getLocalizedMessage());
		try {
			logger.addScreenCaptureFromPath(
					WebCommons.takeWindowscreenshot(new BasePage().getDriver(), testMethodName + ".png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		stopReporting();

	}
	
	public void onTestSkipped(ITestResult result) {
		String testMethodName = result.getMethod().getMethodName();
		logger.fail("Test Excection is Skipped for test case : " + testMethodName);
		logger.fail(
				"Test Excection is Skipped for test case due to Error" + result.getThrowable().getLocalizedMessage());
		try {
			logger.addScreenCaptureFromPath(
					WebCommons.takeWindowscreenshot(new BasePage().getDriver(), testMethodName + ".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		stopReporting();

	}

}
