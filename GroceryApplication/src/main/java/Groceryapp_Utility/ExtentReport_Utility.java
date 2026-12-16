package Groceryapp_Utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport_Utility {

	public static final ExtentReports extentReports = new ExtentReports();// static instance of extent reports that can
	// be shared across the application

	public synchronized static ExtentReports createExtentReports() 
	{

		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");
		reporter.config().setReportName("7RMartSupermarketProject");
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("Organization", "Obsqura");
		extentReports.setSystemInfo("Name", " Madhurima"); 
		extentReports.setSystemInfo("member", "IT Quality assurance Tester");// provides context of the report
		return extentReports;
	}
}
