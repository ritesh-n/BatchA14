package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeaveOrangeHRMPOM {

    @FindBy(xpath = "//span[text()='Leave']")
    public WebElement leave;

    @FindBy(xpath = "//a[text()='Apply']")
    public WebElement apply;

    @FindBy(xpath = "//a[text()='My Leave']")
    public WebElement myLeave;

    @FindBy(xpath = "//a[text()='Entitlements']")
    public WebElement entitlements;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement reports;

    @FindBy(xpath = "//a[text()='Configure']")
    public WebElement configure;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    public WebElement leaveTypeDropdown;

    @FindBy(xpath = "//input[@placeholder='yyyy-dd-mm']")
    public WebElement fromDate;

    @FindBy(xpath = "//input[@placeholder='yyyy-dd-mm']")
    public WebElement toDate;

    @FindBy(xpath = "//textarea")
    public WebElement comment;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement applyButton;

    public LeaveOrangeHRMPOM(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement leave() {
        return leave;
    }

    public WebElement apply() {
        return apply;
    }

    public WebElement myLeave() {
        return myLeave;
    }

    public WebElement entitlements() {
        return entitlements;
    }

    public WebElement reports() {
        return reports;
    }

    public WebElement configure() {
        return configure;
    }

    public WebElement leaveTypeDropdown() {
        return leaveTypeDropdown;
    }

    public WebElement fromDate() {
        return fromDate;
    }

    public WebElement toDate() {
        return toDate;
    }

    public WebElement comment() {
        return comment;
    }

    public WebElement applyButton() {
        return applyButton;
    }
}