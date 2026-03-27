package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.pom.AdminOrangeHRMPOM;
import com.crm.pom.LoginOrangeHRM;

public class Admin {

    @Test
    public void main1() {

        String username = "User" + System.currentTimeMillis();
        String password = "Pass@1234";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        LoginOrangeHRM lp = new LoginOrangeHRM(driver);
        lp.username.sendKeys("Admin");
        lp.password.sendKeys("admin123");
        lp.login_Button.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        AdminOrangeHRMPOM ad = new AdminOrangeHRMPOM(driver);
        ad.admin.click();
        ad.add.click();

        driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();

        driver.findElement(By.xpath("//div[@role='option']//span[text()='Admin']")).click();

        driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();

        driver.findElement(By.xpath("//div[@role='option']//span[text()='Enabled']")).click();

  
       WebElement click = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
        click.sendKeys("Peter");

        
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Peter Mac Anderson']")).click();
                

        driver.findElement(By.xpath("(//input[@autocomplete='off'])[1]")).sendKeys(username);

        driver.findElement(By.xpath("(//input[@autocomplete='off'])[2]")).sendKeys(password);

        driver.findElement(By.xpath("(//input[@autocomplete='off'])[3]")).sendKeys(password);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
     
   String userNmae = driver.findElement(By.xpath("//div[text()='Username']")).getText();
		
      if (username.contains(userNmae)) {
    	  System.out.println("Data is created");
		
	}
      else {
		System.out.println("Data is not Created");
	}
		}
       
    }
