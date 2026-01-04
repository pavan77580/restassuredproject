package api.utilites;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	public static ExtentReports extent;
public static ExtentSparkReporter reporter;
	    public static ExtentReports getReportInstance() {
	        if (extent == null) {
	        reporter =	new ExtentSparkReporter(
	        		    System.getProperty("user.dir") + "/reports/ExtentReport.html"
	        		);

	            reporter.config().setReportName("API Automation Report");
	            reporter.config().setDocumentTitle("Rest Assured Results");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	        }
	        return extent;

	}

}
