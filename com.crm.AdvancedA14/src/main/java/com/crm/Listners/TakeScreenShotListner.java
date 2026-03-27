package com.crm.Listners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenShotListner extends DwsLogin implements ITestListener  {
	@Override
	public void onFinish(ITestContext context) {
		System.out.println("OnFinish");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("ONStart");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("OnTestFailure");
		 String date = LocalDateTime.now().toString().replaceAll(":", "-");
	        String dynamicName = "BMW_" + date;
	        System.out.println(dynamicName);
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File from = ts.getScreenshotAs(OutputType.FILE);
	        File to = new File(".\\src/main/resources/ScreenShotmain"+ dynamicName + ".png");
	        try {
				FileHandler.copy(from, to);
			} catch (IOException e) {
				
				e.printStackTrace();
			}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	System.out.println("OnTestSkipped");
	}
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("OnTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("OnTestSuccess");
	}

}
