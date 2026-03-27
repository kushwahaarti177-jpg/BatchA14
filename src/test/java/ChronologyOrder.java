import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ChronologyOrder {
	@BeforeSuite
	public void beforeSite() {
		System.out.println("BeforSuite");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("Befortest");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("Beforclass");
	}
	@BeforeMethod
	public void beforemethod() {
		System.out.println("Beformethod");
	}
	@Test
	public void main() {
		System.out.println("main");
	}
	@AfterMethod
	public void aftermethod() {
		System.out.println("after mehtod");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("after class");
	}
	
  @AfterTest
  public void afterTest() {
	  System.out.println("After test");
  }
  @AfterSuite
  public void afterSuite() {
	  System.out.println("After suite");
  }
}
