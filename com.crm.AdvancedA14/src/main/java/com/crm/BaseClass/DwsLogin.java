package com.crm.BaseClass;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class DwsLogin {
	 public  static WebDriver  driver =null;
	
	@BeforeClass
	public void preCondition() {
	   driver= new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://demowebshop.tricentis.com");
	}

	@BeforeMethod
	public void login() {
	    driver.findElement(By.className("ico-login")).click();
	    driver.findElement(By.id("Email")).sendKeys("tomjerry1234@gmail.com");
	    driver.findElement(By.id("Password")).sendKeys("TomJerry@1234");
	    driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}

	@AfterMethod
	public void logout() {
	    driver.findElement(By.className("ico-logout")).click();
	}

	@AfterClass
	public void postCondition() {
	    driver.quit();   
	}
}
