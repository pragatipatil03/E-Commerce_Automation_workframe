package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"Regression","Master"})
	public void Verify_account_Registration() {
		HomePage pg=new HomePage(driver);
		pg.clickMyAccountBtn();
		pg.clickRegisterBtn();
		
		AccountRegistrationPage ac=new AccountRegistrationPage(driver);
		ac.setFirstName(RandomAlph());
		ac.setLastName(RandomAlph());
		ac.setEmail(RandomAlph()+"@gmail.com");
		ac.setTel(RandomNum());
		
		String pass=RandomAlphNum();
		ac.setPassword(pass);
		ac.setConPass(pass);
		ac.clickAgree();
		ac.clickContinueBtn();
		String msg=ac.confirmRegMsg();
		Assert.assertEquals(msg, "Your Account Has Been Created!");
		
	}

	
}
