package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BaseObjects {
	// constructor
	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	// locators
	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txt_firstname;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txt_lastname;
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txt_email;
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txt_telephone;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txt_password;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txt_confirmpassword;
	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement checkbox;
	@FindBy(xpath ="//input[@type='submit']")
	WebElement btn_continue;
	@FindBy(xpath="//div[@id='content']//h1")
	WebElement toast_msg;

	// methods
	public void setfirstname(String firstname) {
		txt_firstname.sendKeys(firstname);
	}
	public void setlastname(String lastname ) {
		txt_lastname.sendKeys(lastname);
	}
	public void setemail(String email) {
		txt_email.sendKeys(email);
	}
	public void settelephone(String telephone) {
		txt_telephone.sendKeys(telephone);
	}
	public void setpassword(String pass) {
		txt_password.sendKeys(pass);
	}

	public void setconfirmpassword(String confirmpass) {
		txt_confirmpassword.sendKeys(confirmpass);
	}
	public void setcheckboxes() {
		checkbox.click();
	}
	public void clickcontinue() {
		btn_continue.click();

	}
	
	public String sucessmessage() {
		try{
			String message=toast_msg.getText();
			return message;	
		}
		catch (Exception e) {
			return (e.getMessage());
		}		
	}
		

}
