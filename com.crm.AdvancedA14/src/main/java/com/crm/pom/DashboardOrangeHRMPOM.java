package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardOrangeHRMPOM {

    @FindBy(xpath = "//span[text()='Dashboard']")
    public WebElement dashboard;

    @FindBy(xpath = "//p[text()='Time at Work']")
    public WebElement timeAtWork;

    @FindBy(xpath = "//p[text()='My Actions']")
    public WebElement myActions;

    @FindBy(xpath = "//p[text()='Quick Launch']")
    public WebElement quickLaunch;

    @FindBy(xpath = "//p[text()='Buzz Latest Posts']")
    public WebElement buzzLatestPosts;

    @FindBy(xpath = "//p[text()='Employees on Leave Today']")
    public WebElement employeesOnLeave;
    
    public  DashboardOrangeHRMPOM(WebDriver driver)
    {
    	PageFactory.initElements(driver, this);	

    }
    
    public WebElement dashboard()
    {
    	return dashboard;
    }
    public WebElement timeAWork()
    {
    	return timeAtWork;
    }
    public WebElement myActions()
    {
    	return myActions;
    }
    public WebElement quickLaunch()
    {
    	return quickLaunch;
    } 
    public WebElement buzzLatestPosts()
    {
    	return buzzLatestPosts;
    }
    public WebElement employeesOnLeave()
    {
    	return employeesOnLeave;
    }
}