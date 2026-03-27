package listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

@Listeners(com.crm.listeners.TakeScreenShotWithListener.class)
public class screenshotDws extends DwsLogin {
	@Test(priority = 0)
	public void m1() {
		System.out.println("i am main1");
		}
	@Test(priority = 1)
     public void m2() {
		fail();
		System.out.println("i am main2");

	}
	@Test(priority = 3,dependsOnMethods  = "m2")
public void m3() {
		System.out.println("i am main3");

	
}

}
