package testCases;

import org.testng.annotations.Test;

import base.BaseClass1;
import pageObject.LoginPage;

public class TC001_Login extends BaseClass1 {
	
@Test	
public void login() {
	
	LoginPage lpage= new LoginPage(driver);
	lpage.EnterEmail();
	lpage.EnterPassword();
	lpage.clickLogin();
	
}


}
