package com.creatio.crm.framework.reports;

import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class Reports {

	public static ExtentHtmlReporter html = null;
	public static ExtentReports extent = null;
	public static ExtentTest logger = null;

	// Method to setup Report
	@SuppressWarnings("deprecation")
	@BeforeSuite(alwaysRun = true)
	public void setupReport() {

		html = new ExtentHtmlReporter(System.getProperty("user.dir") + "/Reports/Automationreports.html");
		extent = new ExtentReports();
		extent.attachReporter(html);
	}

	// Method to print the process for specific test case

	public static void startReporting(String testcasename) {

		logger = extent.createTest(testcasename);
		logger.info("Reporting started");
		

	}

	// Method to stop the process for specific test case

	public void stopReporting() {

		extent.flush();

	}
	
	

}
