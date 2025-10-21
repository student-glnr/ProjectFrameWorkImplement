package taskOrm;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class OrangeHRM {
public static WebDriver driver;
@Test(priority=1)
public void openurl() {
	driver=new EdgeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
}
@Test(dependsOnMethods= {"openurl"},priority=2)
public void enteridNpass() {
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
}
@Test(dependsOnMethods= {"enteridNpass"},priority=3)
public void submit() {
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
}
@Test(dependsOnMethods= {"submit"},priority=4)
public void clickonadmin() {
	
	driver.findElement(By.xpath("//a[@class='oxd-main-menu-item']")).click();
}
@Test(dependsOnMethods= {"clickonadmin"},priority=5)
public void clickonadduser() {
	driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
}
@Test(priority=6)
public void selectdropdown1() throws InterruptedException {
	Actions ac=new Actions(driver);
	driver.findElement(By.xpath("(//div[text()='-- Select --'])[1]")).click();
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ENTER).perform();
	Thread.sleep(4000);
	driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ENTER).perform();
	
	driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("li");
	Thread.sleep(4000);
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ENTER).perform();
	
	driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("Arjun23");
	driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Arjun@999");
	driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Arjun@999");
	
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	
	
	
   /*  //List <WebElement> we=driver.findElements(By.xpath("(//div[text()='-- Select --'])[1]"));
//int len=we.size();
//System.out.println(len);
//for(int i=1;i<len;i++) {
//	String val=we.get(i).getText();
//	System.out.println(val);
//	if(val.equals("ESS")) {
//		we.get(i).click();
//	}
	
	
}
//Select s=new Select(we);
//System.out.println(we);
////s.selectByVisibleText("ESS");
//s.selectByIndex(0);   */

}
/*   @Test                 // search the user
     public void searchuser() {
	Actions ac=new Actions(driver);
	driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("Arjun23");
	driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ARROW_DOWN).perform();
	ac.sendKeys(Keys.ENTER).perform();
}  */


}


