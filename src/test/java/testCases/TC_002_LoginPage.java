package testCases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class TC_002_LoginPage extends BaseClass {
	@Test(groups={"regression" ,"masters"})
	 public void logipage() throws IOException {
		logger.info("***Test case execution started...****");
		try {
		LoginPage lp=new LoginPage(driver);
		HomePage hp=new HomePage(driver);
		hp.click_myaccount();
		hp.clicklogin();
		lp.setemail(pro.getProperty("email"));
		lp.setpassword(pro.getProperty("pass"));
		lp.clicklogin();
		MyAccount acc=new MyAccount(driver);
		boolean msg=acc.verifylogin();
		Assert.assertEquals(msg,true);
		}
		catch (Exception e) {
			
		   logger.error("execution failed");
		   logger.debug("debug the logs ");
		   Assert.fail();
		}
		
		logger.info("**** TC_002 Execution is completed");
	}

}
