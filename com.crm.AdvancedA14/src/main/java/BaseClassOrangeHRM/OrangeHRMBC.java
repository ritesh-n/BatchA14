package BaseClassOrangeHRM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class OrangeHRMBC {
	public WebDriver driver =null;
	
	@BeforeClass
	public void preCondition() throws IOException
	{ Properties file = new Properties();
	 FileInputStream data = new FileInputStream(".//src/test/java/configurationonly/ConfigurationData.properties");
		file.load(data);
		 
		    String url = file.getProperty("url");
		   

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	@BeforeMethod
	public void login() throws IOException {
		 Properties file = new Properties();
		 FileInputStream data = new FileInputStream(".//src/test/java/configurationonly/ConfigurationData.properties");
		file.load(data);
	
		    String url = file.getProperty("url");
		    String username = file.getProperty("username");
		    String password = file.getProperty("password");

		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
			}
	@AfterMethod
	public void logout() throws InterruptedException
	{
		
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@class='oxd-userdropdown-name']"))).click();
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']"))).click();
	}
	@AfterClass
	public void postCondition()
	{
		
 		 driver.close();
	}
	

}
