package com.pages;



import org.openqa.selenium.By;

import com.omrbranch.baseclass.*;

public class LoginPage extends BaseClass {

	
	By txtEmail=By.xpath("//android.widget.EditText[@content-desc='Email Address']");
	By txtPassword=By.xpath("//android.widget.EditText[@content-desc='Password']");
	By btnLogin=By.xpath("//android.view.ViewGroup[@resource-id='login_button']");
	By txtLoginErrorMessage=By.xpath("//android.widget.TextView[@resource-id='login_error_message']");
	By txtWelcomeMessage = By.xpath("//android.widget.TextView[@resource-id='header_welcome']");

	
	public void login(String userName,String password) {
		elementSendKeys(findLocatorBy(txtEmail),userName);
		elementSendKeys(findLocatorBy(txtPassword),password);
		clickLoginButton();
	}
	
	public String getLoginErrorMessage()
	{
		implicitWait();
		String elementGetText=elementGetText(findLocatorBy(txtLoginErrorMessage));
		return elementGetText;
	}
	public void clickLoginButton() {
		
		elementClick(findLocatorBy(btnLogin));
	}
	public By getBtnLogin() {
		return btnLogin;
	}
	
	public String getWelcomeMessage() {
		implicitWait();
	    String txtWelcome = elementGetText(findLocatorBy(txtWelcomeMessage));
				return txtWelcome;
	}

	
}