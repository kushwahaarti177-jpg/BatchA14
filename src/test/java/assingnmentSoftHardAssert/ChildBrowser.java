package assingnmentSoftHardAssert;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ChildBrowser extends BaseClass1 {
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		preCondition();
		String parent = driver.getWindowHandle();
		login();
		List<WebElement >list = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
	
	//	wait.until(ExpectedConditions.elementToBeClickable(ele));
		for(WebElement ele : list) {
		 if(ele.getText().equals("RSS") ) continue;	
           ele.click();
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.numberOfWindowsToBe(5));
			 Set<String>child= driver.getWindowHandles();
			 
			 List<String> expectedTitle = Arrays.asList("google workspace","nopcommerce - youtube","nopcommerce (@nopcommerce) / x","nopcommerce | facebook");
			 
			 
	    for(String windows:child) {
	    	if(windows.equals(parent))
	    		continue;
	        driver.switchTo().window(windows);
	        String currentTitle = driver.getTitle().toLowerCase();
	        System.out.println("title :"+currentTitle);
	        assertTrue(expectedTitle.stream().anyMatch( title->currentTitle.contains(title)), " this is not verify "+currentTitle);
	        
	       }
	
		   driver.close();
		   
	}

}
