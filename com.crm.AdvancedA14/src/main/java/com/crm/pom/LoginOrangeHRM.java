package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginOrangeHRM {
@FindBy(name ="username")
public WebElement username;
@FindBy(css = "input[type='password']")
public WebElement password;
@FindBy(xpath = "//button[@type='submit']")
public WebElement login_Button;

public LoginOrangeHRM(WebDriver driver)
{
PageFactory.initElements(driver, this);	

}
public WebElement username()
{
	return username;
}
public WebElement password()
{
	return password;
	}
public WebElement login_Button()
{
	return login_Button;
	}
}

