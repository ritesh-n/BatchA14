package AssertionsTypeHard;

import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertNull {
	public static WebDriver driver = null;

	@Test
	public void main1() {
		assertNull(driver, "It not contain null");
		System.out.println("It contain null");
	String expected_url = "https://demowebshop.tricentis.com/";
	 driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	
}
}