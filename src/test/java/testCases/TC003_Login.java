package testCases;

import java.io.IOException;

import org.testng.annotations.*;

import base.BaseClass1;
import pageObject.Login2;
import pageObject.LoginPage;
import utils.XLUtils;

public class TC003_Login extends BaseClass1{

	@Test
	public void Login3() throws IOException, InterruptedException {
		Login2 lpage= new Login2(driver);
		String file=System.getProperty("user.dir")+"\\XLFILES\\"+"Writeexm.xlsx";
		int xlrows=XLUtils.rowcount(file,"Sheet1");
		for(int r=0;r<xlrows;r++) {
			String email1=XLUtils.celldata(file,"Sheet1", r, 1);
			String pass1=XLUtils.celldata(file, "Sheet1", r, 0);
			Thread.sleep(4000);
		
		lpage.EnterEmail(email1);
		lpage.EnterPassword(pass1);
		lpage.clickLogin();
	String ac=driver.getTitle();
	System.out.println(ac);
	String exp="Log in to Facebook";
	if(ac.equals(exp)) {
		XLUtils.setcelldata(file,"Sheet1", r, 2,"pass");	
		XLUtils.greencolor(file,"Sheet1", r,2);
	
	}else {
		XLUtils.setcelldata(file,"Sheet1", r, 2, "fail");
		XLUtils.redcolor(file,"Sheet1", r, 2);
	}
	
	
		}
	}
}
