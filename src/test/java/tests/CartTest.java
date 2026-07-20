package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.CartPage;
import pageobjects.InventoryPage;
import pageobjects.LoginPage;

public class CartTest extends BaseTest {
	
	@BeforeMethod
	
	public void LoginBeforeEachTest() {
		
		LoginPage lp = new LoginPage(driver);
		lp.login(config.getProperty("validUsername"), config.getProperty("validPassword"));
	}
	@Test
	
	public void testCartShowsAddedItems() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		List<String> cartItems =cp.getCartItemNames();
		
		Assert.assertTrue(cartItems.contains("Sauce Labs Backpack"));
		Assert.assertTrue(cartItems.contains("Sauce Labs Bike Light"));
	}
	
	@Test
	public void testRemoveItemFromCart() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.removeItem("Sauce Labs Backpack");
		
		List<String> remainingItems = cp.getCartItemNames();
		Assert.assertFalse(remainingItems.contains("Sauce Labs Backpack"));
		Assert.assertTrue(remainingItems.contains("Sauce Labs Bike Light"));
	}
	
	@Test
	
	public void testCheckOutButtonNavigation() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
	}
	
	@Test
	public void testContinueShoppingNavigation() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		CartPage cp = new CartPage(driver);
		cp.clickContinueShopping();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
	}
}
