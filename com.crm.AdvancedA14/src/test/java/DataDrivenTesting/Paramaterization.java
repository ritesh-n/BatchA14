package DataDrivenTesting;

import org.testng.annotations.Test;



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class Paramaterization {
	public static  WebDriver  driver;
	@org.testng.annotations.Parameters({"browser","url","username","password"})
    @Test
    public void main1(String browser, String url, String username, String password) throws InterruptedException {

        // Browser setup
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Open URL
        driver.get(url);

        // Login actions
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);

        Thread.sleep(1000);

        driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}

}
