package testCase;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.AcountRegistrationPage;
import PageObjects.HomePage;
import testBase.BaseClass;

public class Tc001registration extends BaseClass{
	
@Test(groups={"Regression","Master"})
    public void verify_account_registration() throws InterruptedException {
	logger.info("***********Starting Tc001*******************");
	try {
    	HomePage hp =new HomePage(driver);
    	hp.clickmyAccount();
    	logger.info("***********click on my account link*******************");
    	hp.clickRgister();
    	logger.info("***********click on  register link*******************");
    	AcountRegistrationPage regpage=new AcountRegistrationPage(driver);
    	logger.info("***********provading customer details*******************");
        regpage.setFirstName("Ajeet");
    	regpage.setlastName("Gautam");
    	regpage.setEmail(randomeString()+"@gmail.com");
    	regpage.setTelphone("06244224499");
    	Thread.sleep(1000);
    	regpage.setPassword("Ajeetgautamm0001@.");
    	regpage.setconfPassword("Ajeetgautamm0001@.");
    	Thread.sleep(1000);
    	regpage.setPrivecyPolicy();
    	regpage.setaggrey();
    	Thread.sleep(4000);
    	regpage.clickContinue();
    	logger.info("************login done*******************");
    /*	String confmsg=regpage.getConfirmationMsg();
    	if(confmsg.equals("Your Account Has Been Created!")) {
    		Assert.assertTrue(true);
    	}else {
    		Assert.assertTrue(false);	
    	}
    	*/
    	logger.info("***********validating expected *******************");
    }

catch(Exception e ) {
	logger.error("testFail.....");
	logger.debug("Debugs log");
	Assert.fail();
}
	logger.info("**********finished tc001_acount_registration******************");
}

}













