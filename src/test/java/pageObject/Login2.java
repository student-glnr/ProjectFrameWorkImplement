package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login2 {
	public static WebDriver driver;


	public Login2(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}



		@FindBy(xpath="//input[@id='email']")WebElement email;
		@FindBy(xpath="//input[@id='pass']")WebElement pass;
		@FindBy(xpath="//button[@value='1']")WebElement loginbutton;
		
		public  void EnterEmail(String email1) {
			email.sendKeys(email1);
		
		}
		public void EnterPassword(String pass1) {
			pass.sendKeys(pass1);
		}
		
		
		public void clickLogin() {
			loginbutton.click();
		}
}
