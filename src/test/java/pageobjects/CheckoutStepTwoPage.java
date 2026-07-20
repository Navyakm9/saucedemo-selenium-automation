package pageobjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class CheckoutStepTwoPage extends BasePage {
	private By productNames = By.cssSelector("[data-test='inventory-item-name']");
	private By productPrices = By.cssSelector("[data-test='inventory-item-price']");
	private By paymentInfo = By.cssSelector("[data-test='payment-info-value']");
	private By shippingInfo = By.cssSelector("[data-test='shipping-info-value']");
	private By itemTotal = By.cssSelector("[data-test='subtotal-label']");
	private By tax =By.cssSelector("[data-test='tax-label']");
	private By total = By.cssSelector("[data-test='total-label']");
	private By cancelButton = By.cssSelector("[data-test='cancel']");
	private By finishButton = By.cssSelector("[data-test='finish']");
	
	public CheckoutStepTwoPage(WebDriver driver) {
		super(driver);
	}
	
	public List<String> getAllProductNames() {
		List<WebElement>nameElement = driver.findElements(productNames); 
		List<String> names=new ArrayList<>();
		for(WebElement e1:nameElement) {
			names.add(e1.getText());
		}
		return names;
	}
	
	public List<Double> getAllProductPrices() {
		List<WebElement>priceElement = driver.findElements(productPrices);
		List<Double> prices = new ArrayList<>();
        for (WebElement e1 : priceElement) {
			
			String priceText = e1.getText();
			String cleaned = priceText.replace("$", "");
			Double price = Double.parseDouble(cleaned);
			prices.add(price);
		}
		return prices;
		
	}
	
	public String getPaymentInfo() {
		return getText(paymentInfo);
	}
	
	public String getShippingInfo() {
		return getText(shippingInfo);
		
	}
	
	public String getSubTotal() {
		return getText(itemTotal);
		
	}
	
	public String getTax() {
		return getText(tax);
		
	}
	
	public String getTotal() {
		return getText(total);
		
	}
	
	public void clickFinish() {
		click(finishButton);
	}
	
	public void clickCancel() {
		click(cancelButton);
	}
}
