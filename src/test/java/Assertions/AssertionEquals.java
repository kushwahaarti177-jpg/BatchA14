package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertionEquals {
@Test
public void main() {
	String expected = "https://demowebshop.tricentis.com/";
	WebDriver  driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	String actual = driver.getCurrentUrl();
	//assertEquals(actual, expected); 
	//assertNotEquals(expected, actual);
	WebElement execellent = driver.findElement(By.id("pollanswers-1"));
	//execellent.click();
	//assertTrue(execellent.isSelected());
	assertFalse(execellent.isSelected(),"Excellent is selected");
	System.out.println("iam in dws");
}
}
