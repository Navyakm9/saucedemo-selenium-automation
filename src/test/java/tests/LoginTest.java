package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

//import base.BasePage;
import base.BaseTest;
import pageobjects.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test(dataProvider ="loginData", dataProviderClass=utils.DataProviders.class)
	public void testLogin(String username, String password,String expectedResult) {
		
		LoginPage lp = new LoginPage(driver);
		lp.login(username, password);
		
		if(expectedResult.equals("success")) {
			Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),"Expected to land on inventory page of user:" +username);
		}else if(expectedResult.equals("locked")) {
			Assert.assertTrue(lp.getErrorMessage().toLowerCase().contains("locked"),"Expected locked-out error message for user:" + username);
		}
		
		
	}

}
