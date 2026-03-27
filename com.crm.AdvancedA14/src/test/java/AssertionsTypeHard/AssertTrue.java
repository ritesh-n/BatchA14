package AssertionsTypeHard;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertTrue {
	@Test
	public void main() throws InterruptedException {
		String expected_url = "https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_Url = driver.getCurrentUrl();
		assertEquals(actual_Url, expected_url);              
		System.out.println("I am insied DWM page ");
		WebElement excellentButton = driver.findElement(By.id("pollanswers-2"));
		excellentButton.click();
		assertTrue(excellentButton.isSelected(),"Excellence is Click");
		System.out.println("Excellence is Button is  click");
	}
	

}
