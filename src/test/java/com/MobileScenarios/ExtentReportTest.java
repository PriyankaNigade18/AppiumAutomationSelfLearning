package com.MobileScenarios;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportTest {
  @Test
  public void ReportTest()
  {
	  //create ExtentReport instance
	  ExtentReports extent=new ExtentReports();
	  
	  
	  //add path
	  ExtentSparkReporter spark=new ExtentSparkReporter(System.getProperty("user.dir")+"//Reports//Automation.html");
	  
	  //add configuration
	  spark.config().setDocumentTitle("AppiumAutomationReport");
	  spark.config().setReportName("TestReport");
	  spark.config().setTheme(Theme.DARK);
	  
	  //attached report
	  extent.attachReporter(spark);
	  
	  //create test
	  ExtentTest test=extent.createTest("AppiumTest");
	  
	  
	  //log
	  test.log(Status.PASS,"Test Pass");
	  test.log(Status.FAIL,"Test Fail");
	  test.log(Status.INFO,"Test information");
	  
	  //flush the report
	  extent.flush();
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
