package base;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;



public class Base2 {
	public static WebDriver driver;
    public static ResourceBundle rb;
	@BeforeSuite
	public void OPENURL() {
		rb=ResourceBundle.getBundle("config");
		driver=new EdgeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@AfterSuite
	public void CLOSEURL() {
		driver.close();
//		driver.quit();
	}


	public String screenshots(String tname) {
		
		String timestamp=new SimpleDateFormat("yyyy.mm.dd.hh.mm.ss"). format(new Date());
		TakesScreenshot ss= (TakesScreenshot) driver;
	    File src1=	ss.getScreenshotAs(OutputType.FILE);
	    String dest=System.getProperty("user.dir")+"\\ScreenShots\\"+timestamp+tname+"ss1.png";
	    try {
	    	 FileUtils.copyFile(src1,new File(dest));
		} catch (Exception e) {
			e.getMessage();
		}
	   
	  return dest;
	  
	}
}
