package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

    public class AdminOrangeHRMPOM {

    

    @FindBy(xpath = "//span[text()='Admin']")
    public WebElement admin;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    public WebElement add;

    @FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
    public WebElement userrole;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    public WebElement employeename;

    @FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
    public WebElement status;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement username;

    @FindBy(xpath = "(//input[@type='password'])[1]")
    public WebElement password;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    public WebElement confirmpassword;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement save;
	public AdminOrangeHRMPOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement admin()
	{
		return admin;
	}
	public WebElement add()
	{
		return add;
	}
	public WebElement userrole()
	{
		return userrole;
	}
	public WebElement emploeename()
	{
		return employeename;
	}
	public WebElement status()
	{
		return status;
	}
	public WebElement username()
	{
		return username;
	}
	public WebElement password()
	{
		return password;
	}
	public WebElement confirmpassword()
	{
		return confirmpassword;
	}
	public WebElement save ()
	{
		return save;
	}
	
	
	
	

}
