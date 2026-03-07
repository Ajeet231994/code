package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
WebDriver driver;

 public HomePage(WebDriver driver) {
	 super(driver );
 }
 
	 @FindBy(xpath="//span[normalize-space()='My Account']")
	 WebElement  myaccount ;
	 @FindBy(xpath="(//a[normalize-space()='Register'])[1]")
	 WebElement register;
	 @FindBy(linkText="Login") //login link added innstep 5
	 WebElement clicklogin;
	 
	 
	 
	 
	 
	 public void clickmyAccount() {
		 myaccount.click(); 
	 }
	public void clickRgister() {	 
		register.click();
	}	
	public void clicklogin() {
		clicklogin.click();
	}
	 }
	 
 
	






