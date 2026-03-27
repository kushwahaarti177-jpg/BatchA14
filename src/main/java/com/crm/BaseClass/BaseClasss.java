package com.crm.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class BaseClasss {
	protected WebDriver driver = new ChromeDriver();
@Test

	public void login() throws IOException {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		FileInputStream fis = new FileInputStream("C:\\workspace\\com.crm.Advance\\src\\test\\resources\\orangeHrm\\loginconfig.properties");
		Properties prop = new Properties();
		prop.load(fis);
	
		Login log = new Login(driver);
		log.username().sendKeys(prop.getProperty("username"));
		log.password().sendKeys(prop.getProperty("password"));
		log.login().click();
		
	}

}
