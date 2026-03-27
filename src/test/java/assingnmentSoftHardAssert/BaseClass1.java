package assingnmentSoftHardAssert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass1 {
	 public static ChromeDriver driver = null;
public static void preCondition() {
	 driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
}
public static void login() {
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("arti177@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("123456");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
}
public static void logOut() {
	driver.findElement(By.linkText("Log out")).click();
}
public static void postCondition() {
	 driver.close();
}
}
