package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;
import utilities.Dataproviders;

public class LoginDDT extends BaseClass {
    @Test(dataProvider = "logindataprovider" ,dataProviderClass = Dataproviders.class , groups={"datadriven","masters"})
	public void loginbdd(String email ,String pass ,String exp) {
		//logger.info("***Test case execution started...****");
		try {
			LoginPage lp = new LoginPage(driver);
			HomePage hp = new HomePage(driver);
			hp.click_myaccount();
			hp.clicklogin();
			lp.setemail(email);
			lp.setpassword(pass);
			lp.clicklogin();

			MyAccount acc = new MyAccount(driver);
			boolean msg = acc.verifylogin();
			//Assert.assertEquals(msg, true);
			if(exp.equalsIgnoreCase("valid")) {
				if(msg==true) {
					acc.logout();
					Assert.assertTrue(true);
				}
			else {
				Assert.assertTrue(false);
			}
				
			}
			if(exp.equalsIgnoreCase("invalid")) {
				if(msg==true) 
				{  
					acc.logout();
					Assert.assertTrue(false);
				}	
			else
			{   
				Assert.assertTrue(true);
			}
			}
			
		} catch (Exception e) {

			//logger.error("execution failed");
			//logger.debug("debug the logs ");
			Assert.fail();
		}

		//logger.info("**** TC_002 Execution is completed");
	}

}
