package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utils.WaitMechanism;

public class productPage {
WebDriver driver;
	
	By addSingleProduct = By.cssSelector("*[id='4'] [class=\"shelf-item__buy-btn\"]");
	By AllProduct = By.cssSelector("*[class=\"shelf-item__buy-btn\"]");
	By cartCount = By.className("bag__quantity");
	
	
	public productPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void addSingleItemToCart() {
		WaitMechanism.waitForClickability(driver, addSingleProduct, 10).click();
	}
	
	
	
	public void addMultipleItemToCart(int itemCount) {
		List<WebElement> addToCart = driver.findElements(AllProduct);
		for(int i = 1; i<=itemCount && i<addToCart.size(); i++) {
			By addMultipleProduct = By.cssSelector("*[id= '"+i+"'] [class=\"shelf-item__buy-btn\"]");
			WaitMechanism.waitForClickability(driver, addMultipleProduct, 10).click();
		}
		
	}
	public int getCartCount(){
		  String countText = WaitMechanism.waitForVisibility(driver, cartCount, 10).getText();
		return Integer.parseInt(countText);
		
	}
}
