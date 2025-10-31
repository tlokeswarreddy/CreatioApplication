package com.creatio.crm.application.tests;

import org.testng.annotations.Test;

public class ApplicationTest extends BaseTest {
	

	@Test(priority=1)
	public void verifycookiespopup() {
		cookiespage.launchApplication();
		cookiespage.verifycookiespopupDisplayed();

	}
	
	
	@Test(priority=2,dataProvider="data")
	public void verifyCookiesPopUpContent(String content) {
		cookiespage.launchApplication();
		cookiespage.verifycookiespopupDisplayed();
		cookiespage.verifycookiespopupContent(content);
	}	
}
