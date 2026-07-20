package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CheckoutStepOnePage extends BasePage{
	
	private By firstNameField = By.id("first-name");
	private By lastNameField = By.id("last-name");
	private By zipcodeField = By.id("postal-code");
	private By cancelButton = By.id("cancel");
	private By continueButton = By.id("continue");
	private By errorMessage =By.cssSelector("[data-test='error']");
	public  CheckoutStepOnePage(WebDriver driver) {
		super(driver);
		
	}
	
	public void enterFirstName(String fname) {
		type(firstNameField,fname);
	}
	
	public void enterLastName(String lname) {
		type(lastNameField,lname);
	}
	
	public void enterZipcode(String zipcode) {
		type(zipcodeField,zipcode);
	}
	
	public void clickCancel() {
		click(cancelButton);
	}
	
	public void clickContinue() {
		click(continueButton);
	}
	public String getErrorMessage() {
		return getText(errorMessage);
	}
}
