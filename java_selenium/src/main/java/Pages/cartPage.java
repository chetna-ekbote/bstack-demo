package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class cartPage {
WebDriver driver;
	
	By CartIcon = By.cssSelector("*[class=\"bag bag--float-cart-closed\"]");
	By cartCount = By.className("bag__quantity");
	By removeItem = By.cssSelector("*[class=\"shelf-item__del\"]");
	
	
	public cartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void openCart() {
		driver.findElement(CartIcon).click();
	}
	
	public int GetCartCount() {
		return Integer.parseInt(driver.findElement(cartCount).getText());
	}
	
	public void RemoveItems() {
		List<WebElement> remove = driver.findElements(removeItem);
		for(WebElement button : remove) {
			button.click();
		}
	}

}
