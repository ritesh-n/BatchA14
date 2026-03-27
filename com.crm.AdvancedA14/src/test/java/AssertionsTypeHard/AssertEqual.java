package AssertionsTypeHard;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertEqual {
	@Test
public void main1() throws InterruptedException {
	String expected_url = "https://demowebshop.tricentis.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	String actual_Url = driver.getCurrentUrl();
	assertEquals(actual_Url, expected_url);              // method of Assertions assertEqual
	System.out.println("I am insied DWM page ");
}


}
