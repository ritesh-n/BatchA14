package AssertionClassAssigmnet;

import static org.testng.Assert.assertTrue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.crm.BaseClass.DwsLogin;
public class Task1 extends DwsLogin {
	@Test
	public void main1() throws InterruptedException 
	{
		
		
	WebElement excellentButton1 = driver.findElement(By.id("pollanswers-1"));
	excellentButton1.click();
	assertTrue(excellentButton1.isSelected(), "Button is not click");
	System.out.println("Button is click");
	WebElement excellentButton2 = driver.findElement(By.id("pollanswers-2"));
	excellentButton2.click();
	assertTrue(excellentButton2.isSelected(), "Button is not click");
	System.out.println("Button is click");
	WebElement excellentButton3 = driver.findElement(By.id("pollanswers-3"));
	excellentButton3.click();
	assertTrue(excellentButton3.isSelected(), "Button is not click");
	System.out.println("Button is click");
	WebElement excellentButton4 = driver.findElement(By.id("pollanswers-4"));
	excellentButton4.click();
	assertTrue(excellentButton4.isSelected(), "Button is not click");
	System.out.println("Button is click");
	
	}

}
