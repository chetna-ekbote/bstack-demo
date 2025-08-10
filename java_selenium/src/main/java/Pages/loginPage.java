package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import Utils.WaitMechanism;

public class loginPage {
WebDriver driver;
	
	By username = By.id("react-select-2-input");
	By password = By.id("react-select-3-input");
	By logIn = By.id("login-btn");
	
	public loginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void login(String Username, String Password) {
		driver.findElement(username).sendKeys(Username + Keys.ENTER);
		driver.findElement(password).sendKeys(Password + Keys.ENTER);
		driver.findElement(logIn).click();
	}

	 public String isLoginSuccessful() {
		  return WaitMechanism.waitForVisibility(driver, By.cssSelector("*[role='link']"), 10).getText();
	    }
}
