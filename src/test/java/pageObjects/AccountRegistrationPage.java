package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(name="firstname")
	WebElement FirstName;
	
	@FindBy(name="lastname")
	WebElement LastName;
	
	@FindBy(name="email")
	WebElement Email;
	
	@FindBy(name="telephone")
	WebElement TelePhone;
	
	
	@FindBy(name="password")
	WebElement Password;
	
	@FindBy(name="confirm")
	WebElement ConPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement Agree;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement clickContinue;
	
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']")
	WebElement confirmMsg;
	
	public void setFirstName(String fname) {
		FirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		LastName.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		Email.sendKeys(email);
	}
	
	public void setTel(String tel) {
		TelePhone.sendKeys(tel);
	}
	public void setPassword(String pass) {
		Password.sendKeys(pass);
	}
	
	public void setConPass(String pass) {
		ConPassword.sendKeys(pass);	}
	
	public void clickAgree() {
		Agree.click();
	}
	
	public void clickContinueBtn() {
		clickContinue.click();
	}
	
	public String confirmRegMsg() {
		try {
			return(confirmMsg.getText());
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
}
