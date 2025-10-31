package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class CookiesPageElements extends WebCommons {
	
	@FindBy(xpath="//div[@id='CybotCookiebotDialogBodyContentTitle']")
	public WebElement cookiesHeader;
	
	@FindBy(xpath="//div[@id='CybotCookiebotDialogBodyContentText']")
	public WebElement cookiesContent;

	@FindBy(xpath="//button[@id='CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll']']")
	public WebElement cookiesAllowAll;

}
