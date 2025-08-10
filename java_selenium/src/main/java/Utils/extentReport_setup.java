package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReport_setup {
	public static ExtentReports report() {

		ExtentSparkReporter reporter = new ExtentSparkReporter("BStack_ExtentReport1.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
	    extent.setSystemInfo("Project", "bstackdemo Automation");
	      extent.setSystemInfo("Tester", "Chetna");
		
	return extent;

	
}
}
