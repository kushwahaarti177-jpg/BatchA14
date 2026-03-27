package Assertions;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertnotNull {
	WebDriver driver = null;
	@Test
	public void main() {
		//assertNull(driver, "it does not contain null");
		//System.out.println("it contains null");
	
		driver = new ChromeDriver();
		assertNotNull(driver);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		
	}

}
