package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
@FindBy(xpath="//h2[text()='My Account]")//my account heading 
WebElement  msgHeading;

@FindBy(xpath="//div[@class='list-group']//a[test()='Logout']")
		WebElement lnklogout;


public boolean isMyaccountPageExisys() {
	try {
	return (msgHeading.isDisplayed());
	
}
	catch(Exception e) {
		return false;
	}
}

public void clicklogout() {
	lnklogout.click();
}
}
