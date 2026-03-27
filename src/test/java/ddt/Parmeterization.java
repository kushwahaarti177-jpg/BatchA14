package ddt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parmeterization {
	public static WebDriver driver = null;
	@Parameters("browser")
	@Test
	public void main(String browser) throws InterruptedException {
	//String browser ="chrome";
		if(browser.equals(browser)) {
			driver = new ChromeDriver();
			
		}
		else if(browser.equals("safari")) {
			driver = new EdgeDriver();
		}
		else if( browser.equals("edge")) {
			driver= new FirefoxDriver();
			
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(1000);
		driver.get("");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("");
		driver.findElement(By.name("Password")).sendKeys("123456");
		driver.findElement(By.cssSelector("button-1 login-button\"")).click();
	}

}
