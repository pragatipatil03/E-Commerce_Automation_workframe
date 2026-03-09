package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement myAccount;
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement register;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement Login;
	
	
	
	public void clickMyAccountBtn() {
		myAccount.click();
	}
	
	public void clickRegisterBtn() {
		register.click();
	}
	
	public void clickLoginBtn() {
		Login.click();
	}
	
	
	
	

}
