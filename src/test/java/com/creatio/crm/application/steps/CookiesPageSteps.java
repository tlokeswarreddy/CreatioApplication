package com.creatio.crm.application.steps;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.creatio.crm.application.elements.CookiesPageElements;

public class CookiesPageSteps extends CookiesPageElements {

	public CookiesPageSteps(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	public void verifycookiespopupDisplayed() {
		waitforElement(cookiesHeader, 30);
		log("pass", "Cookies popup displayed successfully");
	}

	public void verifycookiespopupContent(String expcontent) {
		waitforElement(cookiesHeader, 30);
		String actualContent = getElementText(cookiesContent);
		Assert.assertEquals(actualContent, expcontent);
		log("pass", "Cookies popup content displayed as Expected");
		log("info", "Actual Content - "+actualContent);
		log("info", "Expected Content "+ expcontent);
	}

}
