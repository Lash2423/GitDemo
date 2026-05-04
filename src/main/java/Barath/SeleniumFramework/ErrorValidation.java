package Barath.SeleniumFramework;

import org.testng.Assert;
import org.testng.annotations.Test;

import Barath.SeleniumFramwork.Abstract.BaseTest;

public class ErrorValidation extends BaseTest{
	
	@Test(groups= {"ErrorHandleing"})
	
	public void loginError()
	{

		landingPage.loginApplication("barath444test77@gmail.com", "Test@123");
		landingPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	
}
}
