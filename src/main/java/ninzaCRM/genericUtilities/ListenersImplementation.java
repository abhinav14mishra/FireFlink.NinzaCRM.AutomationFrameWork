package ninzaCRM.genericUtilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {

	JavaUtility jU = new JavaUtility();
	WebDriverUtility wU = new WebDriverUtility();
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {

		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "-------------Test Execution Started-------------");

		// Intimate Extent Report for @Test start

		test = report.createTest(methodName);

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "-------------Test Execution Succeeded-------------");

		// Log the Status
		test.log(Status.PASS, methodName + "-------------Test Execution Succeeded-------------");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "-------------Test Execution Failed-------------");

		String screenShotName = methodName + jU.getSystemDate();
		try {
			String path = wU.cpatureScreenshot(BaseClass.sDriver, screenShotName);
			// Attach ScreenShot to report
			test.addScreenCaptureFromPath(path);

		} catch (IOException e) {
			e.printStackTrace();
		}

		// Log the Status in the report
		test.log(Status.FAIL, methodName + "-------------Test Execution Failed-------------");

		System.out.println(result.getThrowable());// Capture the Exception

		// log the Exception in the report
		test.log(Status.WARNING, result.getThrowable());

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "-------------Test Execution Skipped-------------");

		String screenShotName = methodName + jU.getSystemDate();
		try {
			wU.cpatureScreenshot(BaseClass.sDriver, screenShotName);
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Log the Status in the report
		test.log(Status.SKIP, methodName + "-------------Test Execution Skipped-------------");

		System.out.println(result.getThrowable());// Capture the Exception

		// Log the Exception in the report
		test.log(Status.WARNING, result.getThrowable());

		// Attach ScreenShot to report
		test.addScreenCaptureFromPath(screenShotName);

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("-----------------------Suite Execution Started-----------------------");

		// Extent Report Configuration

		ExtentSparkReporter esr = new ExtentSparkReporter(".\\ExtentReports\\" + jU.getSystemDate() + ".html");
		esr.config().setTheme(Theme.DARK);
		esr.config().setDocumentTitle("Ninza CRM");
		esr.config().setReportName("Web Automation Execution Report");

		report = new ExtentReports();
		report.attachReporter(esr);
		report.setSystemInfo("Base Browser", "Microsoft Edge");
		report.setSystemInfo("Base Platform", "Windows");
		report.setSystemInfo("Base URL", "Test Environment");
		report.setSystemInfo("Reporter Name", "Abhinav");
	}

	@Override
	public void onFinish(ITestContext context) {

		System.out.println("-----------------------Suite Execution Ended-----------------------");

		// Report Generation
		report.flush();

	}

}
