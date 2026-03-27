package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadProperties {
	@Test
	public void properties() throws IOException {
		//create object of Properties
		Properties prop = new Properties();
		//create Stream
		FileInputStream fis = new FileInputStream("C:\\workspace\\com.crm.Advance\\src\\test\\resources\\configuration.properties") ;
		//load inside properties
		prop.load(fis);
		//read the data
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		String url = prop.getProperty("url");
		System.out.println(url);

		String username = prop.getProperty("username");
		System.out.println(username);

		String password = prop.getProperty("password");
		System.out.println(password);


		
	}

}
