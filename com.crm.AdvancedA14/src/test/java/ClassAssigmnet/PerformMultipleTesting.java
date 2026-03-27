package ClassAssigmnet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PerformMultipleTesting {
@Test
	public void Test1()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement assignLeave = driver.findElement(By.xpath("//button[@title='Assign Leave']"));
		if (assignLeave.isEnabled()) {
			System.out.println("It Is Enabled");
			
		}else {
			System.out.println("It Is Disabled");
		}
	driver.close();
	}
@Test
public void Test2()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement leaveList = driver.findElement(By.xpath("//button[@title='Leave List']"));
	if (leaveList.isEnabled()) {
		System.out.println("It Is Enabled");
		
	}else {
		System.out.println("It Is Disabled");
	}
driver.close();
}@Test
public void Test3()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement timeSheet = driver.findElement(By.xpath("//button[@title='Timesheets']"));
	if (timeSheet.isEnabled()) {
		System.out.println("It Is Enabled");
		
	}else {
		System.out.println("It Is Disabled");
	}
driver.close();
}@Test
public void Test4()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
	if (applyLeave.isEnabled()) {
		System.out.println("It Is Enabled");
		
	}else {
		System.out.println("It Is Disabled");
	}
driver.close();
}@Test
public void Test5()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement myLeave = driver.findElement(By.xpath("//button[@title='My Leave']"));
	if (myLeave.isEnabled()) {
		System.out.println("It Is Enabled");
		
	}else {
		System.out.println("It Is Disabled");
	}
driver.close();
}@Test
public void Test6()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	WebElement myTimeSheet = driver.findElement(By.xpath("//button[@title='My Timesheet']"));
	if (myTimeSheet.isEnabled()) {
		System.out.println("It Is Enabled");
		
	}else {
		System.out.println("It Is Disabled");
	}
driver.close();
}
}
