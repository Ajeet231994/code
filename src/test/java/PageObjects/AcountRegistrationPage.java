package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AcountRegistrationPage extends BasePage{
     
public AcountRegistrationPage(WebDriver driver) {
	super(driver);
	}


/*@FindBy(xpath="//*[@id='input-username']")
WebElement username;*/
@FindBy (xpath="//*[@id='input-firstname']")
WebElement firstname;
@FindBy(xpath="//*[@id='input-lastname']")
WebElement lastname;
@FindBy (xpath="//*[@id='input-email']")
WebElement Email;
@FindBy(xpath="//*[@id='input-telephone']")
WebElement telephone;
@FindBy (xpath="//*[@id='input-password']")
WebElement password;
@FindBy(xpath="//*[@id='input-confirm']")
WebElement conformpassword;
@FindBy(xpath="//input[@value='0']")
WebElement Subscribe;
@FindBy (xpath="//input[@name='agree']")
WebElement aggery;
@FindBy(xpath="//input[@value='Continue']")
WebElement Continue;

public void setFirstName(String fname) {
firstname.sendKeys(fname);
}
public void setlastName(String lname) {
lastname.sendKeys(lname);		
}
public void setEmail(String Emailadd) {
	Email.sendKeys(Emailadd);
}
public void setTelphone(String teli) {
	telephone.sendKeys(teli);
}
public void setPassword(String pass) {
	password.sendKeys(pass);
}

public void setconfPassword(String confpass) {
	conformpassword.sendKeys(confpass);
}
public void setPrivecyPolicy() {
	Subscribe.click();
}
public void setaggrey() {
	aggery.click();
}
public void clickContinue() {
	Continue.click();
}
@FindBy(xpath="//*[text()='Your Account Has Been Created!']")
WebElement getConfirmation;

/* public String getConfirmationMsg() {
	try {
		return(getConfirmation.getText());
	}catch(Exception e) {
		return (e.getMessage());
		
	}*/
 }






	







