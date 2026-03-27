package AssertionsTypeHard;

import static org.testng.Assert.assertNotNull;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AsserNotNull {
	public static WebDriver driver;
	@Test
	public void main1() {
		
	 driver = new ChromeDriver();
	 assertNotNull(driver, "It contain some value");
		System.out.println("It contain some value");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	
}

}
