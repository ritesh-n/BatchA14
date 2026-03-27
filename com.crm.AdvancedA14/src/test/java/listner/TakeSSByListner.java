package listner;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

@Listeners(com.crm.Listners.TakeScreenShotListner.class)
public class TakeSSByListner extends DwsLogin {
	
	@Test(priority = 0)
	public void main1()
	{
		System.out.println("I am passed");
	}
	@Test(priority = 1)
	public void main2()
	{
		System.out.println("I am passed");
		fail();
	}
	@Test(priority = 2,dependsOnMethods = "main2")
	public void main3()
	{
		System.out.println("I am passed");
	}

	
}
