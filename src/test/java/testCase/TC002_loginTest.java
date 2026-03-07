package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.MyAccountPage;
import PageObjects.loginPage;
import testBase.BaseClass;

public class TC002_loginTest extends BaseClass {
@Test(groups="Sanity")
	public void verify_login() {
	logger.info("***************starting tc_002_logintest********");
	try {
	HomePage hp= new HomePage(driver);
	hp.clickmyAccount();
	hp.clicklogin();
	loginPage lp =new loginPage(driver);
	lp.setEmail(p.getProperty("email"));
	lp.setpassword(p.getProperty("password"));
	lp.clicklogin();
	MyAccountPage macc =new MyAccountPage(driver);
	boolean tragetpage=macc.isMyaccountPageExisys();
	Assert.assertTrue(tragetpage);//Assert.assertEquals(targetpage,true,"login faild");
	
	}
	catch(Exception e)
	{
		Assert.fail();
	}
	logger.info("*<<<<<<<<<<<verification done of login page>>>>>>>>>>>>*");
	
   logger.info("******** finished tc0002_logintest*********");

}

}
