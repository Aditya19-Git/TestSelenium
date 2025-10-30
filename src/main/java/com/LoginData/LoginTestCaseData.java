package com.LoginData;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginTestCaseData {

	WebDriver driver;

	public LoginTestCaseData(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@title='My Account']")
	WebElement myAccountDropdown;

	@FindBy(xpath = "//a[@href='https://tutorialsninja.com/demo/index.php?route=account/login']")
	WebElement MyAccountLogin;
	
	@FindBy(id="input-email")
	WebElement EmailId;
	
	@FindBy(id="input-password")
	WebElement Password;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement Login;
	
	@FindBy(xpath="//a[@href='https://tutorialsninja.com/demo/index.php?route=common/home']")
	WebElement Clickontext;

	public WebElement myAccountDropdown() {
		return myAccountDropdown;
	}

	public WebElement MyAccountLogin() {
		return MyAccountLogin;
	}
	public WebElement EmailId() {
		return EmailId;
	}
	public WebElement Password() {
		return Password;
	}
	public WebElement Login() {
		return Login;
	}
    public WebElement Clickontext(){
	return Clickontext;
}
}