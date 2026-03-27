package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.LoginOrangeHRM;

public class Login {
	@Test
	public void main1()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LoginOrangeHRM log = new LoginOrangeHRM(driver);
		log.username.sendKeys("Admin");
		log.password.sendKeys("admin123");
		log.login_Button.click();
	}

}
   