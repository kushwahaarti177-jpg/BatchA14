package assingnmentSoftHardAssert;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Assign2 extends BaseClass1 {
	@Test
	public void main() throws InterruptedException {
		preCondition();
		login();
		driver.findElement(By.linkText("Digital downloads")).click();
      List<  WebElement> list = driver.findElements(By.xpath("//input[@value='Add to cart']"));
         for(WebElement ele: list) {
        	 ele.click();
        	 Thread.sleep(1000);
        	 System.out.println("a");    
         }
        
	WebElement element=	driver.findElement(By.className("ico-cart"));
	element.click();
		  List<WebElement> list2 = driver.findElements(By.xpath("//td[@class='unit-price nobr']"));
		  double max=0;
		  WebElement maxEle = null ;
		  for(WebElement ele : list2) {
			  String text = ele.getText();
			  System.out.println(text);
			  Double price = Double.parseDouble(text);
			  if(price>max) { 
				  max=price;
				  maxEle = ele;  
			  }
			  assertTrue(price<=max, "found highest  price product ");
			  }
		  WebElement tr = maxEle.findElement(By.xpath("parent::tr/td"));
		  tr.click();
		  driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		  driver.findElement(By.className("ico-cart")).click();
		  Thread.sleep(1000);
		  logOut();
		  postCondition();
			  
		  }
	    
		  
		  
	}


