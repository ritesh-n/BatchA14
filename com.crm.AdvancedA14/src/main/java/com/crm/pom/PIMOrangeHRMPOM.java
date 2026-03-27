package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMOrangeHRMPOM {

    @FindBy(xpath = "//span[text()='PIM']")
    public WebElement pim;

    @FindBy(xpath = "//a[text()='Employee List']")
    public WebElement employeeList;

    @FindBy(xpath = "//a[text()='Add Employee']")
    public WebElement addEmployee;

    @FindBy(name = "firstName")
    public WebElement firstName;

    @FindBy(name = "middleName")
    public WebElement middleName;

    @FindBy(name = "lastName")
    public WebElement lastName;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement save;

    public PIMOrangeHRMPOM(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement pim() {
        return pim;
    }

    public WebElement employeeList() {
        return employeeList;
    }

    public WebElement addEmployee() {
        return addEmployee;
    }

    public WebElement firstName() {
        return firstName;
    }

    public WebElement middleName() {
        return middleName;
    }

    public WebElement lastName() {
        return lastName;
    }

    public WebElement save() {
        return save;
    }
}