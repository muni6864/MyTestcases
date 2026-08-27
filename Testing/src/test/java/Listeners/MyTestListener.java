package Listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import BaseTest.BaseAmazontest;

public class MyTestListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // 1. Generate a unique timestamp pattern (YearMonthDay_HourMinuteSecond)
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        
        // 2. Append the timestamp dynamically to your report file name
        String reportFilePath = "Reports/TestReport_" + timestamp + ".html";
        
        // 3. Pass the dynamic file path to the reporter
        ExtentSparkReporter spark = new ExtentSparkReporter(reportFilePath);
        
        spark.config().setReportName("Amazon Automation Suite Results");
        spark.config().setDocumentTitle("Final Automation Test Execution Report");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
        
        extent = new ExtentReports();
        extent.attachReporter(spark);
        
        extent.setSystemInfo("Project Name", "Amazon Web Automation");
        extent.setSystemInfo("Tester", "Automation Engineer");
        extent.setSystemInfo("Environment", "QA Pipeline");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getTestClass().getRealClass().getSimpleName() + " : " + result.getMethod().getMethodName();
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
        test.get().log(Status.INFO, "Execution started for: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Finished Successfully at Step Completion.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed on Core Assertion / Exception Block.");
        test.get().fail(result.getThrowable());

        try {
            Object currentClass = result.getInstance();
            WebDriver driver = ((BaseAmazontest) currentClass).getDriver();

            if (driver != null) {
                String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                test.get().addScreenCaptureFromBase64String(screenshot, "Failure Screen Capture Trace");
            }
        } catch (Exception e) {
            System.out.println("Listener warning: Could not compile verification screenshot -> " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (test.get() != null) {
            test.get().log(Status.SKIP, "Test Execution Bypassed / Skipped.");
            test.get().skip(result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            System.out.println("Flushing unique test execution summary metrics into the Reports directory...");
            extent.flush(); 
        }
    }
}