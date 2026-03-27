package AssertTypeSoft;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	public static WebDriver drivber = null;
	@Test
public void main1() throws InterruptedException {
	SoftAssert soft = new SoftAssert();
	
	String expected_url = "https://demowebshop.tricentis.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	String actual_Url = driver.getCurrentUrl();
	soft.assertEquals(actual_Url, expected_url)  ;          // method of Assertions assertEqual
	System.out.println("I am insied DWM page ");
	soft.assertNotEquals(actual_Url, expected_url);    /// method of Assertion  assertNotEqual 
	System.out.println("I am not insied DWM page"); 
	WebElement excellentButton = driver.findElement(By.id("pollanswers-2"));
	excellentButton.click();
	soft.assertTrue(excellentButton.isSelected(),"Excellent Radio Button is  selected");// 
	soft.assertFalse(excellentButton.isSelected(),"Excellent Radio Button is not selected ");
	System.out.println("Excellent Radio button is  not Selected ");
	soft.assertAll();
}

}
