package Assertions;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftsAsserts {
	
	WebDriver driver = null;
	@Test
	public void main() {
		SoftAssert soft = new SoftAssert();
		soft.assertNull(driver);
		System.out.println("it contains null");
		String expected = "https://demowebshop.tricentis.com/";

		driver = new ChromeDriver();
		assertNotNull(driver);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String actual = driver.getCurrentUrl();
		 soft.assertEquals(actual, expected); 
		soft.assertNotEquals(expected, actual);
		WebElement execellent = driver.findElement(By.id("pollanswers-1"));
		execellent.click();
		soft.assertTrue(execellent.isSelected());
		soft.assertFalse(execellent.isSelected(),"Excellent is selected");
		System.out.println("iam in dws");
		soft.assertAll();
		
	}

}
