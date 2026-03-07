package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends BasePage {

	public loginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
		@FindBy(xpath="//*[@id='input-email']")
		WebElement txtEmailAddress;
		@FindBy(xpath="//*[@id='input-password']")
		WebElement txtpassword;
		@FindBy(xpath="//*[@value='Login']")
		WebElement btnlogin;
		
		public void setEmail(String email) {
		txtEmailAddress	.sendKeys(email);
		}
		public void setpassword(String pwd) {
			txtpassword .sendKeys(pwd);
		}
		public void clicklogin() {
			btnlogin.click();
		}
		
	}

