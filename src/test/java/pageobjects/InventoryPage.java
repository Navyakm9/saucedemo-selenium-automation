package pageobjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class InventoryPage extends BasePage {
	
	private By cartBadge = By.className("shopping_cart_link");
	private By sortDropdown =By.className("product_sort_container");
	private By productNames =By.className("inventory_item_name");
	private By productPrices =By.className("inventory_item_price");
	private By cartBadgeCount = By.className("shopping_cart_badge");
	//Builds locator dynamically since each products's button Id is generated from its name
	
	private By addToCartButton(String productName) {
		String formattedName = productName.toLowerCase().replace(" ", "-");
		return By.xpath("//button[@id='add-to-cart-" + formattedName + "']");
	}
	public InventoryPage(WebDriver driver) {
		super(driver);
		
	}
	public String getCartBadgeCount() {
		 return getText(cartBadgeCount);
	}
	public void clickCartBadge() {
		click(cartBadge);
	}
	
	public List<String> getAllproductName() {
		List<WebElement> nameElements = driver.findElements(productNames);
		List<String> names = new ArrayList<>();
		
		for(WebElement e1:nameElements) {
			names.add(e1.getText());
		}
		return names;
		
	}
	public List<Double> getAllProductPrices() {
		List<WebElement> priceElements = driver.findElements(productPrices);
		List<Double> prices = new ArrayList<>();
		
		for (WebElement e1 : priceElements) {
			
			String priceText = e1.getText();
			String cleaned = priceText.replace("$", "");
			double price = Double.parseDouble(cleaned);
			prices.add(price);
		}
		return prices;
		
	}
	  
	public void addToCart(String productName) {
		click(addToCartButton(productName));
	}
	public void sortByOption(String visibleText) {
		WebElement dropdown =driver.findElement(sortDropdown);
		Select select = new Select(dropdown);
		select.selectByVisibleText(visibleText);
	}

}
