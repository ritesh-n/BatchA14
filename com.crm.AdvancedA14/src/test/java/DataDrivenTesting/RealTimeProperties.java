package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class RealTimeProperties {
	public static WebDriver driver = null;
@Test
public void login() throws IOException {

    Properties pro = new Properties();
    FileInputStream file = new FileInputStream(".//src/test/java/DataDrivenTesting/configuraationfile.properties");
    pro.load(file);

    String browser = pro.getProperty("browser");
    String url = pro.getProperty("url");
    String username = pro.getProperty("username");
    String password = pro.getProperty("password");

    

    if (browser.equalsIgnoreCase("chrome")) {
        driver = new ChromeDriver();
    } 
    else if (browser.equalsIgnoreCase("edge")) {
        driver = new EdgeDriver();
    }
    else if (browser.equalsIgnoreCase("firefox")) {
        driver = new FirefoxDriver();
    }
    else {
        driver = new ChromeDriver();
    }

    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    driver.get(url);

    driver.findElement(By.className("ico-login")).click();
    driver.findElement(By.id("Email")).sendKeys(username);
    driver.findElement(By.id("Password")).sendKeys(password);

    driver.findElement(By.cssSelector(".button-1.login-button")).click();

    driver.close();
}
}