package testCases;

import org.testng.annotations.*;

import base.Base2;
import pageObject.Login2;



public class TC002_Login extends Base2 {
	 @Test
	public void login1() {
		
		Login2 lpage1= new Login2(driver);
		lpage1.EnterEmail(rb.getString("email1"));
		lpage1.EnterPassword(rb.getString("pass1"));
		lpage1.clickLogin();
		
	}


}
