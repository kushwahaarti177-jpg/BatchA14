package assingnmentSoftHardAssert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assign1 extends BaseClass1 {
	@Test
	public void main() {
		SoftAssert soft = new SoftAssert();
		preCondition();
		login();
		 WebElement exe=driver.findElement(By.id("pollanswers-1"));
		 exe.click();
		 soft.assertTrue(exe.isSelected());
		 WebElement good=driver.findElement(By.id("pollanswers-2"));
		 good.click();
		 soft.assertTrue(good.isSelected());

		 WebElement poor=driver.findElement(By.id("pollanswers-3"));
		 poor.click();
		 soft.assertTrue(poor.isSelected());

		 WebElement veryBad=driver.findElement(By.id("pollanswers-4"));
		 veryBad.click();
		 soft.assertTrue(veryBad.isSelected());

		 soft.assertAll();
		 
		 logOut();
		 postCondition();
		 
		
	}
	

}
