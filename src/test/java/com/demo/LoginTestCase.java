package com.demo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.LoginData.BaseSetup;
import com.LoginData.LoginTestCaseData;

public class LoginTestCase extends BaseSetup {
	
	WebDriver driver;
	
	@Test
	
	public void login() throws IOException, InterruptedException {
		
		driver = initializeDriver(); 
//		driver.get("https://omayo.blogspot.com/");  // its hard coded
		driver.get(prop.getProperty("url2")); // now this is not hard coded, just to change in properties
		
		Thread.sleep(2000);
		
		LoginTestCaseData loginTestCaseData = new LoginTestCaseData(driver);
		Thread.sleep(2000);
		
		loginTestCaseData.myAccountDropdown().click();
		loginTestCaseData.MyAccountLogin().click();
		
		Thread.sleep(2000);
		
		loginTestCaseData.EmailId().sendKeys(prop.getProperty("email"));
		loginTestCaseData.Password().sendKeys(prop.getProperty("password"));
		
		Thread.sleep(3000);
		loginTestCaseData.Login().click();
		
		loginTestCaseData.Clickontext().click();
	}
	  @AfterMethod
      public void closure() {
    	  driver.close();
      }
}
