package Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Utils.WaitMechanism;
import Utils.WebDriverfactory;
import Utils.extentReport_setup;

public class base {
	public WebDriver driver;
	public  static ExtentReports extent;
	public ExtentTest test;
	
	
	@BeforeSuite
	public void setupReport() {
		extent = extentReport_setup.report();
	}
	
	@BeforeMethod
	public void setup() {
		driver = WebDriverfactory.SetUp();
		driver.manage().window().maximize();
		driver.get("https://bstackdemo.com/signin");
				
	}
	
	@AfterMethod
	public void aftermethod() {
		WaitMechanism.sleep();
		driver.quit();
	}
	
	@AfterSuite
	public void aftersuite() {
		extent.flush();
	}

}
