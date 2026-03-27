import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class Base1 {
	public static ChromeDriver driver = null;
	
	public static void preCondition() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
	}
	public static void login() throws InterruptedException
	{
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.cssSelector("[id='Email']")).sendKeys("TomJerry1234@gmail.com");
		driver.findElement(By.cssSelector("[id='Password']")).sendKeys("TomJerry@1234");
		Thread.sleep(600);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Thread.sleep(600);
	}
	public static void logout()
	{
		
		driver.findElement(By.linkText("Log out")).click();
	}
	public static void postCondition()throws InterruptedException
	{
		driver.close();
	}

}
