package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CheckoutCompletePage extends BasePage{
	private By checkoutStatus = By.cssSelector("[data-test='title']");
	private By confirmationMessage = By.cssSelector("[data-test='complete-header']");
	private By backHomeButton = By.cssSelector("[data-test='back-to-products']");
	
	public CheckoutCompletePage(WebDriver driver) {
		super(driver);
	}
	
	public String getCheckoutStatus() {
		return getText(checkoutStatus);
	}
	
	public String getConfirmationMessage() {
		return getText(confirmationMessage);
	}
	
	public void clickBackHome() {
		click(backHomeButton);
	}

	
}
