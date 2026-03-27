import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.crm.listeners.Sample.class)
public class Liste {
@Test(priority = 0)
public void csk() {
	 ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("i am csk");

}
@Test(priority = 1)
public void mi() {
	 ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.mumbaiindians.com/");
		fail();
		driver.close();
		System.out.println("i am mi");

}
@Test(dependsOnMethods = "mi")
public void rcb() {
	 ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.royalchallengers.com/");
		driver.close();
		System.out.println("i am rcb");

}
}
