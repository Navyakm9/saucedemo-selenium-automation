package pageobjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class CartPage extends BasePage {
	
	private By cartItemNames = By.className("inventory_item_name");
	private By checkoutButton = By.id("checkout");
	private By continueShoppingButton = By.id("continue-shopping");
	private By removeButton(String productName) {
		String formattedName = productName.toLowerCase().replace(" ", "-");
		return By.xpath("//button[@id='remove-" + formattedName + "']");
	}
	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	public List<String> getCartItemNames() {
		List<WebElement> nameElements = driver.findElements(cartItemNames);
		List<String> names = new ArrayList<>();
		for(WebElement e1:nameElements) {
			names.add(e1.getText());
		}
		return names;
	}
	
	public void removeItem(String productName) {
		click(removeButton(productName));
	}
	
	public void clickCheckout() {
		click(checkoutButton);
	}

	public void clickContinueShopping() {
		click(continueShoppingButton);
	}
}
