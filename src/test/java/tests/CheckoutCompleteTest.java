package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.CartPage;
import pageobjects.CheckoutCompletePage;
import pageobjects.CheckoutStepOnePage;
import pageobjects.CheckoutStepTwoPage;
import pageobjects.InventoryPage;
import pageobjects.LoginPage;

public class CheckoutCompleteTest extends BaseTest {
	@BeforeMethod
	
	public void LoginBeforeEachTest() {
		
		LoginPage lp = new LoginPage(driver);
		lp.login(config.getProperty("validUsername"), config.getProperty("validPassword"));
	}
	@Test
	public void testOrderCompletion() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		
		CheckoutStepOnePage csp1 = new CheckoutStepOnePage(driver);
		csp1.enterFirstName(config.getProperty("validFirstname"));
		csp1.enterLastName(config.getProperty("validLastname"));
		csp1.enterZipcode(config.getProperty("validZipcode"));
		csp1.clickContinue();
		
		CheckoutStepTwoPage csp2 = new CheckoutStepTwoPage(driver);
		csp2.clickFinish();
		
		CheckoutCompletePage ccp = new CheckoutCompletePage(driver);
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"));
		String status =ccp.getCheckoutStatus();
		Assert.assertTrue(status.contains("Complete!"));
		String confirMessage =ccp.getConfirmationMessage();
		Assert.assertTrue(confirMessage.contains("Thank you for your order!"));
	}
	
	@Test
	
	public void testBackHomeNavigation() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		
		CheckoutStepOnePage csp1 = new CheckoutStepOnePage(driver);
		csp1.enterFirstName(config.getProperty("validFirstname"));
		csp1.enterLastName(config.getProperty("validLastname"));
		csp1.enterZipcode(config.getProperty("validZipcode"));
		csp1.clickContinue();
		
		CheckoutStepTwoPage csp2 = new CheckoutStepTwoPage(driver);
		csp2.clickFinish();
		
		CheckoutCompletePage ccp = new CheckoutCompletePage(driver);
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"));
		ccp.clickBackHome();
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
	}
}
