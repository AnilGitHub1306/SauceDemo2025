package listeners;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportGeneration {
	public static ExtentSparkReporter sparkReporter;
	public static ExtentReports extent;

	public static ExtentReports getExtentReport() {

		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + File.separator + "test-output" + File.separator + "ExtentReport.html");
		sparkReporter.config().setDocumentTitle("Automation Test report");
		sparkReporter.config().setReportName("Regression Test report");
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("JAVA Version", System.getProperty("java.version"));
		extent.setSystemInfo("HostName", "LocalHost");
		extent.setSystemInfo("OS", "Windows10");
		extent.setSystemInfo("TesterName", "ANIL");
		//extent.setSystemInfo("BrowseName", "Chrome");
		return extent;
	}
}
