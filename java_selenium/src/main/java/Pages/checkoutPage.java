package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utils.WaitMechanism;

public class checkoutPage {
WebDriver driver;
	
	By CheckOutbtn = By.cssSelector("*[class=\"buy-btn\"]");
	By firstName = By.id("firstNameInput");
	By lastName = By.id("lastNameInput");
	By address = By.id("addressLine1Input");
	By state = By.id("provinceInput");
	By postCode = By.id("postCodeInput");
	By submit = By.id("checkout-shipping-continue");
	By OrderSuccessMsg = By.id("confirmation-message");
	
	public checkoutPage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	public void clickCheckoutBtn() {
		driver.findElement(CheckOutbtn).click();
	}
	
	public void fillShippingForm(String fname,String lname,String addr,String s_value,String code) {
		driver.findElement(firstName).sendKeys(fname);
		driver.findElement(lastName).sendKeys(lname);
		driver.findElement(address).sendKeys(addr);
		driver.findElement(state).sendKeys(s_value);
		driver.findElement(postCode).sendKeys(code);
	}
	
	public void Submitform() {
		driver.findElement(submit).click();
	}
	
	public String confirmMsg() {
		return WaitMechanism.waitForVisibility(driver, OrderSuccessMsg, 10).getText();
		
	}
	
	public boolean isOrderPlace() {
		String currentUrl = driver.getCurrentUrl();
	    return currentUrl.contains("Checkout");
		
	}

}
