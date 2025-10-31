package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class LoginPageElements extends WebCommons {
	
	@FindBy(xpath="//input[@aria-label='Business email']")
	public WebElement userName;
	
	@FindBy(xpath="//input[@aria-label='password']")
	public WebElement password;
	
	@FindBy(xpath="//span[contains(text(), 'LOG IN')]")
	public WebElement login;

}
