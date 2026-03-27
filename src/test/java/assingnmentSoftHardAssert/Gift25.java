package assingnmentSoftHardAssert;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Gift25  extends BaseClass1{
	@Test
	public void main() throws InterruptedException {

		preCondition();
		login();
		SoftAssert soft = new SoftAssert();
	
	    Thread.sleep(2000);
	         WebElement ele =driver.findElement(By.xpath("//input[@value='Add to cart']"));
	         ele.click();
            Thread.sleep(2000);
         	driver.findElement(By.className("recipient-name")).sendKeys("simi");
			driver.findElement(By.className("recipient-email")).sendKeys("Simi@gmail.com");
			driver.findElement(By.id("add-to-cart-button-2")).click();
			WebElement element=	driver.findElement(By.className("ico-cart"));
                   element.click();
                   
                String product= driver.findElement(By.className("product-name")).getText();
                String exc = "$25 Virtual Gift Card";
			assertEquals(product,exc ,"product not found");
			logOut();
			postCondition();
			
			

}
}