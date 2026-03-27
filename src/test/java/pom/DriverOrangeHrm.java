package pom;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.BaseClass.BaseClasss;
import com.crm.pom.AdminModule;
import com.crm.pom.DashBoard;
import com.crm.pom.Leave;
import com.crm.pom.Pimmodule;

public class DriverOrangeHrm  {



	@Test
	
	public void main() throws IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.linkText("Admin")).click();
           driver.findElement(By.xpath("(//button[@type='button'])[6]")).click();
           Thread.sleep(2000);
           driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
           Actions act = new Actions(driver);
           
           act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
           int a= (int) Math.random()*1000;
          
      		String str= "Gloory"+a;
      	
             
   		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(str);
   		act.keyDown(Keys.TAB);
   		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
   		act.keyDown(Keys.TAB);
   		
          
   		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("@aishwarya");
   		act.keyDown(Keys.TAB);
   		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("8109@Abcd");
   		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("8109@Abcd");
   		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
   		
   		act.keyDown(Keys.TAB);
   		act.keyDown(Keys.TAB).perform();
   		List<String> list = driver.findElements(null);
   		soft.assertTrue(false, str);
   		
	}

}
