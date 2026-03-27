package TesttingFeatures;

import org.openqa.selenium.By;

import com.crm.BaseClass.DwsLogin;

public class TestCase1 extends DwsLogin {
 
	public void tc_001()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}
	  
}
