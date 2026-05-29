package listnerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseTest.BaseClass;

public class ListnerImplementation implements ITestListener, ISuiteListener {
	
	ExtentSparkReporter spark;
	ExtentReports report;
	ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		//advanced report 25-05
		Date d = new Date();
		String newDate = d.toString().replace(" ", " ").replace(":", "_");
		
		spark = new ExtentSparkReporter("./AdvancedReports/report/report_" + newDate + ".html");
		spark.config().setDocumentTitle("SauceDemoResults");
		spark.config().setReportName("SauceReports");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows11");
		
		Reporter.log("report config", true);
		
		//Reporter.log("report backup", true); //muting reporter as we are using extend on 25-05
	}
	@Override
	public void onFinish(ISuite suite) {
		
		report.flush();
		Reporter.log("report backup", true);
	}
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		test = report.createTest(testName);
		test.log(Status.INFO,"=====" + testName + "Execution Started=====");
		
		//Reporter.log("==="+testName+"Execution STARTED===", true); //muting this as extent report on 25-05
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		test.log(Status.PASS,"=====" + testName + "Execution Success=====");
		
		//Reporter.log("==="+testName+"Execution SUCCESS===", true); //muting this as using exted report 25-05
	}
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//adding ss for failure for listenr 23-05
		Date d = new Date();
		String newDate = d.toString().replace(" ", " ").replace(":", "_");
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver; //using  sdriver for listner purpose
		//File temp = ts.getScreenshotAs(OutputType.FILE); //commenting this as in extend report we use base64 as op
		String temp = ts.getScreenshotAs(OutputType.BASE64); 
		test.addScreenCaptureFromBase64String(temp);
		/*File perm = new File("./screenshot/takeSS_" + newDate + ".png");
		try {
			FileHandler.copy(temp, perm);
		}
		catch (IOException e) {
			e.printStackTrace();
		}*/ 
		//commenting abv lines on 25-05 for extend report
		//try block if error happen only thn ss else no
		//upto abv line ss code
		//Reporter.log("==="+testName+"Execution FAILED===", true); //commenting this for extend report 25-05
		test.log(Status.FAIL,"=====" + testName + "Execution failed=====");
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//Reporter.log("==="+testName+"Execution SKIPPED===", true); //commenting this for extend report 25-05
		test.log(Status.SKIP,"=====" + testName + "Execution Skipped=====");
	}
	
}
