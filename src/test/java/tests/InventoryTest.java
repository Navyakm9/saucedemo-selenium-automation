package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.InventoryPage;
import pageobjects.LoginPage;

public class InventoryTest extends BaseTest {
	@BeforeMethod
	public void loginBeforeEachTest() {
		LoginPage lp1= new LoginPage(driver);
		lp1.login(config.getProperty("validUsername"),config.getProperty("validPassword"));
		
	}
	@Test
	public void testAddSingleItemToCart() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		
		Assert.assertEquals(ip.getCartBadgeCount(),"1");
	}
	@Test
	public void testAddMultipleItemsToCart() {
		InventoryPage ip = new InventoryPage(driver);
		ip.addToCart("Sauce Labs Backpack");
		ip.addToCart("Sauce Labs Bike Light");
		
		Assert.assertEquals(ip.getCartBadgeCount(), "2");
	}
	@Test
	public void testSortByPriceLowToHigh() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.sortByOption("Price (low to high)");
		
		List<Double> prices = ip.getAllProductPrices();
		List<Double> sortedCopy = new ArrayList<>(prices);
		Collections.sort(sortedCopy);
		
		Assert.assertEquals(prices, sortedCopy, "Prices are not sorted in ascending order");
		
	}
	@Test
	public void testSortByPriceHighToLow() {
		
		InventoryPage ip = new InventoryPage(driver);
		ip.sortByOption("Price (high to low)");
		
		List<Double> prices = ip.getAllProductPrices();
		List<Double> sortedCopy = new ArrayList<>(prices);
		Collections.sort(sortedCopy, Collections.reverseOrder());
		
		Assert.assertEquals(prices, sortedCopy, "Prices are not sorted in descending order");
	}
	
	@Test
	
	public void testSortByNameAToZ() {
		InventoryPage ip = new InventoryPage(driver);
		ip.sortByOption("Name (A to Z)");
		List<String> names = ip.getAllproductName();
		List<String> sortedCopy = new ArrayList<>(names);
		Collections.sort(sortedCopy);
		
		Assert.assertEquals(names, sortedCopy, "Names are not sorted in alphabetical order");
	}
	
	@Test
	public void testSortByNameZToA() {
		InventoryPage ip = new InventoryPage(driver);
		ip.sortByOption("Name (Z to A)");
		List<String> names = ip.getAllproductName();
		List<String> sortedCopy = new ArrayList<>(names);
		Collections.sort(sortedCopy,Collections.reverseOrder());
		
		Assert.assertEquals(names, sortedCopy,"names are not sorted in reverse alphabetic order");
	}
}
