package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BaseObjects {

	public MyAccount(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='content']//h2") WebElement loginconfirm;
	@FindBy(xpath="//div[@class='list-group']//a[contains(text(),'Logout')]") WebElement logout;
	
	
	public boolean verifylogin() {
		try {
			boolean success=loginconfirm.isDisplayed();
			return success;
		}
		catch (Exception e) {
			return false;
		}
	}
	
	public void logout() {
		logout.click();
	}
	
	
	

}
