package tests;


import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.LaunchBrowserSetup;
import pages.LoginPage;

public class LoginTestviaPom extends LaunchBrowserSetup {
	@Test
	public void TestValidLogin() {
		
		LoginPage login = new LoginPage(driver);
		
		login.enterUsername("Admin");
		login.enterPassword("admin123");
		login.clickLogin();
		System.out.println("Login test is complete");
		System.out.println("Title of the page is : "+driver.getTitle());
		//Assert.assertEquals(driver.getTitle(),"OrangeHrm");
	}
	

	
}
