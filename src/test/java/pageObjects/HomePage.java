package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BaseObjects {
	// constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	// locators
	@FindBy(xpath = "//span[contains(text(),'My Account')]")
	WebElement drp_myaccount;

	@FindBy(xpath = "//a[contains(text(),'Register')]")
	WebElement drp_register;
	
	@FindBy(xpath="//a[contains(text(),'Login')]")
	WebElement drp_login;

	//action methods
	public void click_myaccount() {
		drp_myaccount.click();
	}

	public void click_register() {
		drp_register.click();

	}

	public void clicklogin() {
		drp_login.click();	
	}

}
