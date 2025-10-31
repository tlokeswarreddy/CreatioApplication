package com.creatio.crm.application.tests;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.creatio.crm.application.steps.CookiesPageSteps;
import com.creatio.crm.application.steps.HomePageSteps;
import com.creatio.crm.application.steps.LoginPageSteps;
import com.creatio.crm.application.steps.SignUpPageSteps;
import com.creatio.crm.framework.base.BasePage;
import com.creatio.crm.framework.utilies.ExcelUtil;

public class BaseTest extends BasePage{
	
	public CookiesPageSteps cookiespage=null;
	
	@BeforeMethod(alwaysRun=true, dependsOnMethods="setBrowser")
	public void initializePageObjects() {
		WebDriver driver = new BasePage().getDriver();
		cookiespage = new CookiesPageSteps(driver);
		//loginPage = new LoginPageSteps(driver);
		//signUpPage = new SignUpPageSteps(driver);
		//homePage = new HomePageSteps(driver);
	}
	
	@DataProvider(name="data")
	public Object[][] testData(Method method){
		String [][] data1 = ExcelUtil.readExcelData("TestData_2.xlsx", method.getName());
		return data1;
	}

}
