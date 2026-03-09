package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class TC002_LoginPageTest extends BaseClass{
	
	@Test(groups= {"Sanity","Master"})
	public void verifylogin() {
		
		try {
		HomePage pg=new HomePage(driver);
		pg.clickMyAccountBtn();
		pg.clickLoginBtn();
		
		LoginPage lp=new LoginPage(driver);
		lp.SetEmail(p.getProperty("email"));
		lp.SetPassword(p.getProperty("password"));
		lp.clickLoginBtn();
		
		MyAccount acc=new MyAccount(driver);
		boolean target=acc.IsDiplayedMyAccount();
		
		Assert.assertEquals(target, true,"Login failed");
		}
		catch(Exception e) {
			Assert.fail();
		}
		
	}

}
