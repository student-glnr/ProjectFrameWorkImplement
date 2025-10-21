package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
public static WebDriver driver;


public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}



	@FindBy(xpath="//input[@id='email']")WebElement email;
	@FindBy(xpath="//input[@id='pass']")WebElement pass;
	@FindBy(xpath="//button[@value='1']")WebElement loginbutton;
	
	public  void EnterEmail() {
		email.sendKeys("arjun");
	
	}
	public void EnterPassword() {
		pass.sendKeys("arjun123");
	}
	
	
	public void clickLogin() {
		loginbutton.click();
	}

}
