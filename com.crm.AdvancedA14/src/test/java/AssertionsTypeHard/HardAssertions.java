package AssertionsTypeHard;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertions {
	@Test
	public void main1() throws InterruptedException
	{
		String expected_url = "https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_Url = driver.getCurrentUrl();
		assertEquals(actual_Url, expected_url);              // method of Assertions assertEqual
		System.out.println("I am insied DWM page ");
		assertNotEquals(actual_Url, expected_url);    /// method of Assertion  assertNotEqual 
		System.out.println("I am not insied DWM page"); 
		WebElement excellentButton = driver.findElement(By.id("pollanswers-2"));
		excellentButton.click();
		assertTrue(excellentButton.isSelected(),"Excellent Radio Button is  selected");// 
		assertFalse(excellentButton.isSelected(),"Excellent Radio Button is not selected ");
		System.out.println("Excellent Radis button is  not Selected ");
	}

}
