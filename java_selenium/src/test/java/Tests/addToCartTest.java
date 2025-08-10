package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.cartPage;
import Pages.loginPage;
import Pages.productPage;
import Utils.WaitMechanism;

public class addToCartTest extends base{
//	- TC_004: Add single item to cart 
//	- TC_005: Add multiple items to cart and verify cart count
//	- TC_006: Remove item from cart
	
	@Test
	public void AddSingleItem() {
		test = extent.createTest("Add Single Item to cart");
		loginPage login = new loginPage(driver);
		login.login("demouser","testingisfun99");
		
		productPage productpage = new productPage(driver);
		WaitMechanism.sleep();
		productpage.addSingleItemToCart();
		int ActualCartCount = productpage.getCartCount();
		Assert.assertEquals(ActualCartCount, 1); 
		test.pass("Adding Single item sucessfully");
	}
	
	@Test
	public void AddMultipleItem() {
		test = extent.createTest("Add Multiple Item to cart");
		loginPage login = new loginPage(driver);
		login.login("demouser","testingisfun99");
		
		productPage productpage = new productPage(driver);
		int itemcount =3;
		WaitMechanism.sleep();
		productpage.addMultipleItemToCart(itemcount);
		int ActualCartCount = productpage.getCartCount();
		Assert.assertEquals(ActualCartCount, itemcount);  
		test.pass("Adding multiple item sucessful");
	}
	
	@Test
	public void RemoverProduct() {
		test = extent.createTest("Remove Item from cart");
		loginPage login = new loginPage(driver);
		login.login("demouser","testingisfun99");
		
		productPage productpage = new productPage(driver);
		int itemcount =3;
		WaitMechanism.sleep();
		productpage.addMultipleItemToCart(itemcount);
		
		cartPage cart = new cartPage(driver);
		cart.RemoveItems();
		int cartCount = cart.GetCartCount();
		Assert.assertEquals(cartCount,0);
		test.pass("Removing all the Items sucessfully");
	}

}
