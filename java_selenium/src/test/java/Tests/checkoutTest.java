package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.cartPage;
import Pages.checkoutPage;
import Pages.loginPage;
import Pages.productPage;
import Utils.WaitMechanism;

public class checkoutTest extends base{
//	- TC_007: Place order with valid details
//	- TC_008: Checkout flow without adding items (negative test)
	
	@Test
	public void PlaceOrder() {
		test = extent.createTest("Place order with valid details");
		loginPage login = new loginPage(driver);
		login.login("demouser", "testingisfun99");
		
		productPage productpage = new productPage(driver);
		productpage.addSingleItemToCart();
		
		checkoutPage checkOut = new checkoutPage(driver);
		checkOut.clickCheckoutBtn();
		WaitMechanism.sleep();
		checkOut.fillShippingForm("Aarya","Stark","4/28 Housing Colony", "Gujarat", "394580");
		checkOut.Submitform();
		String SuccessMsg = checkOut.confirmMsg();
		Assert.assertEquals(SuccessMsg, "Your Order has been successfully placed.");
		test.pass("Order placed successfully");

	}
	
	@Test
	public void NegativeTest() {
		test= extent.createTest("checkOut without adding item");
		loginPage login = new loginPage(driver);
		login.login("demouser", "testingisfun99");
		
		cartPage cart = new cartPage(driver);
		WaitMechanism.sleep();
		cart.openCart();
		
		checkoutPage checkoutPage = new checkoutPage(driver);
		  checkoutPage.clickCheckoutBtn();
		  
		  boolean OrderStatus = checkoutPage.isOrderPlace();
		  Assert.assertEquals(OrderStatus, false);
		  test.pass("Order is not placed without item");
	}


}
