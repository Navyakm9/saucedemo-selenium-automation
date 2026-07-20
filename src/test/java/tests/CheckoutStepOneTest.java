package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.CartPage;
import pageobjects.CheckoutStepOnePage;
import pageobjects.InventoryPage;
import pageobjects.LoginPage;

public class CheckoutStepOneTest extends BaseTest {

	@BeforeMethod
	public void LoginBeforeEachTest() {
		LoginPage lp = new LoginPage(driver);
		lp.login(config.getProperty("validUsername"), config.getProperty("validPassword"));
	}
	
	@Test
	public void testValidCheckoutInfo() {
		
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
		
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		
		//csp1.clickCancel();
		
		//Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
	}
	@Test
	public void testCancelFromStepOne() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		CheckoutStepOnePage csp1 = new CheckoutStepOnePage(driver);
		csp1.clickCancel();
		Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
	}
	
	
	
	@Test
	public void testMissingFirstname() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		CheckoutStepOnePage csp1= new CheckoutStepOnePage(driver);
		csp1.enterLastName(config.getProperty("validLastname"));
		csp1.enterZipcode(config.getProperty("validZipcode"));
		csp1.clickContinue();
		
		Assert.assertTrue(csp1.getErrorMessage().contains("First Name is required"));
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
	}
	
	@Test

	public void testMissingLastname() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		CheckoutStepOnePage csp1= new CheckoutStepOnePage(driver);
		csp1.enterFirstName(config.getProperty("validFirstname"));
		csp1.enterZipcode(config.getProperty("validZipcode"));
		csp1.clickContinue();
		
		Assert.assertTrue(csp1.getErrorMessage().contains("Last Name is required"));
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
	}
	
	@Test
	public void testMissingZipcode() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		CheckoutStepOnePage csp1= new CheckoutStepOnePage(driver);
		csp1.enterFirstName(config.getProperty("validFirstname"));
		csp1.enterLastName(config.getProperty("validLastname"));
		csp1.clickContinue();
		
		Assert.assertTrue(csp1.getErrorMessage().contains("Postal Code is required"));
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
		
	}
	
	@Test
	public void testEmptyCheckoutInfo() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		ip.clickCartBadge();
		
		CartPage cp = new CartPage(driver);
		cp.clickCheckout();
		CheckoutStepOnePage csp1= new CheckoutStepOnePage(driver);
		csp1.clickContinue();
		
		Assert.assertTrue(csp1.getErrorMessage().contains("First Name is required"));
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
	}
}

