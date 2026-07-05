package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import page.HomePage;
import page.LoginPage;
public class LoginTest extends BaseClass {
	@Test
	public void verifyLoginNavigation() {
		HomePage home = new HomePage(driver);
		home.clicklogin();
		Assert.assertTrue(driver.getCurrentUrl().contains("login"));
		LoginPage login = new LoginPage(driver);
		login.enterMobileNumber("7019893881");
		login.clickContinue();
		Assert.assertTrue(true);
	}
}
