package DataProviderAnnotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DWSDataProvider {

	@DataProvider(name ="dwslogin")
	public Object [][] sender(){
	Object[][] obj = new Object[3][2];
	obj[0][0]="admin12@gmail.com";
	obj[0][1]="admin1234";
	obj[1][0]="admin13@gmail.com";
	obj[1][1]="admin5678";
	obj[2][0]="admin14@hgmail.com";
	obj[2][1]="admin12098";
	return obj;
	}
	@Test(dataProvider = "dwslogin")
	public void reciever(String username,String password) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.cssSelector("[id='Email']")).sendKeys(username);
		driver.findElement(By.cssSelector("[id='Password']")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		driver.close();
	}
}
