package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage{
	
	private	By usernameField = By.id("user-name");
	private	 By passwordField =By.id("password");
	private	 By loginButton = By.id("login-button");
	private	 By errorMessage = By.cssSelector("[data-test='error']");
	public LoginPage(WebDriver driver) {
		super(driver);
	}		
		public void enterUsername(String username) {
			type(usernameField, username);
		}
		
		public void enterPassword(String password) {
			type(passwordField,password);
		}
		
		public void clickLoginButton() {
			click(loginButton);
		}
		
		public String getErrorMessage() {
			return getText(errorMessage);
		}
		
		public void login(String username, String password) {
			enterUsername(username);
			enterPassword(password);
			clickLoginButton();
		}
}


