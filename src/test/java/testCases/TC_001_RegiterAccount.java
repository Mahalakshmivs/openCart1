package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001_RegiterAccount extends BaseClass {
    
	@Test(groups={"sanity" ,"masters"})
	public void registertomyaccount() {
		
		try {
		logger.info("*****Starting the test execution*******");
		HomePage hp=new HomePage(driver);
		hp.click_myaccount();
		logger.info("*****clicked on my account*******");
		hp.click_register();
		logger.info("*****clicked on the register link*******");
		
		RegisterPage rpo=new RegisterPage(driver);
		logger.info("*****provoding customer details *******");
		rpo.setfirstname(generatedrandomstring().toUpperCase());
		rpo.setlastname(generatedrandomstring().toUpperCase());
		rpo.setemail(generatedrandomstring()+"@gmail.com");
		rpo.settelephone(generatedrandomnum());
		
		String getpassword=passwords();
		rpo.setpassword(getpassword);
		rpo.setconfirmpassword(getpassword);
		rpo.setcheckboxes();
		rpo.clickcontinue();
		logger.info("*****Validating the message******");
		String msg=rpo.sucessmessage();
		if(msg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
			
		}
			
		else {
			logger.error("***** test failed *******");
			logger.debug("Debug logs");
			Assert.assertTrue(false);		
		}
		
		}
		catch (Exception e) {

			Assert.fail();
		}
		
		logger.info("****Finished the test execution*******");
	}
	
	
	

}
