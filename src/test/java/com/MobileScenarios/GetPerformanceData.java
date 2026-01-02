package com.MobileScenarios;

import java.util.List;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class GetPerformanceData {
  @Test
  public void testPerformanceData()
  {
	  
	  
	  String appPackage="io.appium.android.apis";
	  
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  
	  //To get performance parameter data types
	 List<String> allDataTypes=((AndroidDriver)driver).getSupportedPerformanceDataTypes();
	 
	 System.out.println(allDataTypes);
	  
	  //[cpuinfo, memoryinfo, batteryinfo, networkinfo]
	 //To get the package name
	 ((AndroidDriver)driver).getCurrentPackage();
	 
	 //To get performance data
	 List<List<Object>> batteryInfo=((AndroidDriver)driver).getPerformanceData(appPackage,"batteryinfo",5);
	 
	 System.out.println("Battery info: "+batteryInfo);
	 
	 System.out.println("*******************************");
	 
	 List<List<Object>> networkInfo=((AndroidDriver)driver).getPerformanceData(appPackage,"networkinfo",5);
	 
	 System.out.println("Network information is: "+networkInfo);
	 
	 System.out.println("*******************************");
	 
	 List<List<Object>> memoryInfo=((AndroidDriver)driver).getPerformanceData(appPackage,"memoryinfo",5);
	 
	 System.out.println("Memory information is: "+memoryInfo);
	 
	 System.out.println("*******************************");
	 
//	 List<List<Object>> cpuInfo=((AndroidDriver)driver).getPerformanceData(appPackage,"cpuinfo",5);
//	 
//	 System.out.println("CPU information is: "+cpuInfo);
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
