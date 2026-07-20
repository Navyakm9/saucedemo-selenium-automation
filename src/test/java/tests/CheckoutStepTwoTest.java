package tests;


import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.CartPage;
import pageobjects.CheckoutStepOnePage;
import pageobjects.CheckoutStepTwoPage;
import pageobjects.InventoryPage;
import pageobjects.LoginPage;

public class CheckoutStepTwoTest extends BaseTest {
	@BeforeMethod
	public void LoginBeforeEachTest() {
		LoginPage lp = new LoginPage(driver);
		lp.login(config.getProperty("validUsername"), config.getProperty("validPassword"));
	}
	@Test
	public void testAllProductNames() {
		InventoryPage ip = new InventoryPage(driver) ;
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
			
			CheckoutStepTwoPage csp2 = new CheckoutStepTwoPage(driver); 
				;
				List<String> productNames =csp2.getAllProductNames();
				
				Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
			
				Assert.assertTrue(productNames.contains("Sauce Labs Backpack"));
		        Assert.assertTrue(productNames.contains("Sauce Labs Bike Light"));
			}
	@Test
	public void testAllProductPrices() {
		InventoryPage ip = new InventoryPage(driver) ;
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
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		List<Double>productprices =csp2.getAllProductPrices();
		
		Assert.assertEquals(productprices.size(),2,"Expected 2 items in checkout overview");
		Assert.assertTrue(productprices.contains(29.99));
		Assert.assertTrue(productprices.contains(9.99));
	}
	@Test
	public void testPaymentInfo() {
		InventoryPage ip = new InventoryPage(driver) ;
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
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		String paymentInfo=csp2.getPaymentInfo();
		Assert.assertTrue(paymentInfo.contains("SauceCard"),"#31337");
	}
		
	@Test
	public void testShippingInfo() {
		InventoryPage ip = new InventoryPage(driver) ;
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
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		String shippingInfo = csp2.getShippingInfo();
		Assert.assertTrue(shippingInfo.contains("Free Pony Express Delivery!"));
	}
	
	
	//Verifies displayed subtotal matches the actual sum of individual item prices
	//(independent calculations, not just re-displaying the same value)
	@Test
	public void testItemTotal() {
		InventoryPage ip = new InventoryPage(driver) ;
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
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		
		List<Double> itemPrices = csp2.getAllProductPrices();
		double expectedSubtotal = 0.0;
		for(Double price :itemPrices) {
			expectedSubtotal += price;
		}
		
		String itemTotalText = csp2.getSubTotal();
		String cleaned = itemTotalText.replace("Item total: $", "");
		double actualSubtotal = Double.parseDouble(cleaned);
		
		Assert.assertEquals(actualSubtotal, expectedSubtotal, 0.01 , "Displayed item total does not match sum of individual item prices");
	}
	
	@Test
	public void testGrandTotal() {
		InventoryPage ip = new InventoryPage(driver) ;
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
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
		String subtotalText = csp2.getSubTotal();
		double actualSubtotal = Double.parseDouble(subtotalText.replace("Item total: $", ""));
		
		String taxText = csp2.getTax();
		double actualTax = Double.parseDouble(taxText.replace("Tax: $", ""));
		
		String totalText = csp2.getTotal();
		double actualTotal = Double.parseDouble(totalText.replace("Total: $", ""));
		double grandTotal = actualSubtotal+actualTax; 
		Assert.assertEquals(actualTotal,grandTotal,0.01,"Displayed total doesnot match sum of itemtotal and tax");
	}
	
	}

