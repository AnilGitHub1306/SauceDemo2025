package listeners;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.SouceDemo.BasePackage.Base;
import com.SouceDemo.UtilityPackage.Utility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class MyListeners extends Base implements ITestListener {

	public static ExtentTest test;
	public static ExtentReports extent;
	

	@Override
	public void onStart(ITestContext context) {
		log.info("Execution started : " + context.getName());
		extent = ExtentReportGeneration.getExtentReport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		log.info("Test start : " + result.getMethod().getMethodName());
		test = extent.createTest(result.getMethod().getMethodName());
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("Test Pass : " + result.getMethod().getMethodName());
		test.log(Status.PASS, "Test Pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		log.info("Test Fail : " + result.getMethod().getMethodName());
		test.log(Status.FAIL, "Test Fail");
		// Utility.getScreenshot(result.getMethod().getMethodName());
		try {
			Utility.getFullScreenshot(result.getMethod().getMethodName());
		} catch (IOException e) {
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(System.getProperty("user.dir") + File.separator + "screenshot"+File.separator + result.getMethod().getMethodName()+Utility.timeStamp()+".png");
		//test.fail(result.getThrowable().getMessage());
		StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        result.getThrowable().printStackTrace(pw);
        String stackTrace = sw.toString();

        // Log the failure and stack trace in Extent Report
        test.fail(result.getThrowable().getMessage());
        test.fail("<pre>" + stackTrace + "</pre>");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		log.info("Test skipp : " + result.getMethod().getMethodName());
		test.log(Status.SKIP, "Test SKIP");
		test.log(Status.SKIP, "Test Skipped on ");
	}

	@Override
	public void onFinish(ITestContext context) {
		log.info("Execution Finished : " + context.getName());
		extent.flush();
	}

}
