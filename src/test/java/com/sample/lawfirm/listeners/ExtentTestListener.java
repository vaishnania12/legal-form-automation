package com.sample.lawfirm.listeners;
import com.aventstack.extentreports.*;import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;import org.testng.*;
import java.io.File;import java.nio.file.*;
public class ExtentTestListener implements ITestListener {
 private static ExtentReports extent;private static final ThreadLocal<ExtentTest> current=new ThreadLocal<>();
 public void onStart(ITestContext c){new File("reports").mkdirs();ExtentSparkReporter r=new ExtentSparkReporter("reports/ExtentReport.html");r.config().setDocumentTitle("Legal Form Automation");r.config().setReportName("Client Intake Validation");extent=new ExtentReports();extent.attachReporter(r);extent.setSystemInfo("Framework","Selenium + TestNG + POM");extent.setSystemInfo("Application","Local fictional training form");}
 public void onTestStart(ITestResult r){current.set(extent.createTest(r.getMethod().getMethodName()));}
 public void onTestSuccess(ITestResult r){current.get().pass("Passed");}
 public void onTestFailure(ITestResult r){current.get().fail(r.getThrowable());Object o=r.getInstance();if(o instanceof com.sample.lawfirm.base.BaseTest b && b.driver!=null){try{byte[] img=((TakesScreenshot)b.driver).getScreenshotAs(OutputType.BYTES);Path p=Path.of("screenshots",r.getMethod().getMethodName()+".png");Files.write(p,img);current.get().addScreenCaptureFromPath(p.toString());}catch(Exception ex){current.get().warning("Screenshot capture unavailable");}}}
 public void onTestSkipped(ITestResult r){current.get().skip(r.getThrowable());}
 public void onFinish(ITestContext c){if(extent!=null)extent.flush();}
}