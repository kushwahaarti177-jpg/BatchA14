package ddt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DifferentDataProvider {
	@DataProvider(name="dwsLogin")
	public Object[][] sender(){
		Object [] [] obj  = new Object[3][2];
		obj[0][0] ="admin01@gmail.com";
		obj[0][1]="admin01";
		obj[1][0]="admin02@gmail.com";
		obj[1][1]="admin02";
		obj[2][0]="admin@gmail.com";
		obj[2][1]="123456";
		return obj;
		
	}
@Test(dataProvider ="dwsLogin")
public void reciever(String username,String passward) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(username);
	driver.findElement(By.id("Password")).sendKeys(passward);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(1000);
	driver.close();
}
}
