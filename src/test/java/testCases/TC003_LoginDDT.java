package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups= {"DataDriven"})
    public void verifylogin(String email, String pwd, String exp) {

        try {

            HomePage pg = new HomePage(driver);
            pg.clickMyAccountBtn();
            pg.clickLoginBtn();

            LoginPage lp = new LoginPage(driver);
            lp.SetEmail(email);
            lp.SetPassword(pwd);
            lp.clickLoginBtn();

            MyAccount acc = new MyAccount(driver);
            boolean target = acc.IsDiplayedMyAccount();

            if(exp.equalsIgnoreCase("valid")) {

                if(target == true) {
                    acc.clickLogoutBtn();
                    Assert.assertTrue(true);
                }
                else {
                    Assert.fail();
                }

            }

            if(exp.equalsIgnoreCase("invalid")) {

                if(target == true) {
                    acc.clickLogoutBtn();
                    Assert.fail();
                }
                else {
                    Assert.assertTrue(true);
                }

            }

        }
        catch(Exception e) {
            Assert.fail();
        }
    }
}