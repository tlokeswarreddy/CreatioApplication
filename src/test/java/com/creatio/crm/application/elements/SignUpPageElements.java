package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class SignUpPageElements extends WebCommons{
	
	@FindBy(xpath="//span[contains(text(), 'SIGN UP')]")
	public WebElement clickOnSignUp;
	
	@FindBy(xpath="//input[@aria-label='Business email']")
	public WebElement userName;
	
	@FindBy(xpath="//input[@aria-label='password']")
	public WebElement password;
	
	@FindBy(xpath="//span[contains(text(), 'CONTINUE')]")
	public WebElement continueSignUp;

}
