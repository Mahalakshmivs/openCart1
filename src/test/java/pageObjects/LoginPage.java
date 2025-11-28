package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseObjects {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	//locators 
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_email;
	@FindBy(xpath="//input[@id='input-password']") WebElement txt_pass;
	@FindBy(xpath="//input[@type='submit']") WebElement btn_submit;
	
	//methods 
	public void setemail(String email) {
		txt_email.sendKeys(email);
		
	}
	public void setpassword(String pass) {
		txt_pass.sendKeys(pass);
		
	}
	public void clicklogin() {
		btn_submit.click();
		
	}

}
