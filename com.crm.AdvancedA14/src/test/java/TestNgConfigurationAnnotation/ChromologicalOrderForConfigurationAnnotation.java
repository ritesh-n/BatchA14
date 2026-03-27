package TestNgConfigurationAnnotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ChromologicalOrderForConfigurationAnnotation {
     @BeforeSuite
	public void beforeSute()
	{
		System.out.println("Before Suite");
	}@BeforeTest
	public void beforeTest()
	{
		System.out.println("Before Test");
	}@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before Class");
	}@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before Method");
	}@Test
	public void beforeTest1()
	{
		System.out.println("Before Test1");
	}
	@Test
	public void beforeTest2()
	{
		System.out.println("Before Test2");
	}@Test
	public void beforeTest3()
	{
		System.out.println("Before Test3");
	}
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After Method");
	}@AfterClass
	public void afterClass()
	{
		System.out.println("After Class");
	}@AfterTest
	public void afterTest()
	{
		System.out.println("After Test");
	}@AfterSuite
	public void afterSuite()
	{
		System.out.println("After Suite");
	}
}
