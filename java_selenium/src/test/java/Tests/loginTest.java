package Tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.loginPage;
import Utils.WaitMechanism;

public class loginTest extends base{
//	- TC_001: Login with valid credentials (username: demouser, password: testingisfun99) 
//	- TC_002: Login with invalid credentials 
//	- TC_003: Login with empty username/password
	
	@Test
	public void validLogin() {
		test = extent.createTest("LogIn with valid credentials");
		loginPage login = new loginPage(driver);
		login.login("demouser","testingisfun99");
		
//		validation of login Page
		String successful = login.isLoginSuccessful();
    	 Assert.assertEquals(successful.trim(), "Logout");
    	 test.pass("LogIn successful");

	}
	
	@Test
	public void invalidLogin() {
		test = extent.createTest("LogIn with invalid credentials");
		loginPage login = new loginPage(driver);
		login.login("wronguser", "testingisfun");
		String Errormsg = WaitMechanism.waitForVisibility(driver, By.className("api-error"),10).getText();
		Assert.assertEquals(Errormsg,"Invalid Username");
		test.pass("Invalid Login");
		
	}
	
	@Test
	public void emptyCredential() {
		test = extent.createTest("LogIn with empty username/password ");
		loginPage login = new loginPage(driver);
		driver.findElement(By.id("login-btn")).click();
		String Errormsg = WaitMechanism.waitForVisibility(driver, By.className("api-error"),10).getText();
		Assert.assertEquals(Errormsg,"Invalid Username");
		test.pass("Empty Credential");
		
	}

}
