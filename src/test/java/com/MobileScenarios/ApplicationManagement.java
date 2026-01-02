package com.MobileScenarios;

import java.time.Duration;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class ApplicationManagement {
  @Test
  public void testApplicationCommands() throws InterruptedException
  {
	  //create driver session
	  
	  AppiumDriver driver=Utility.createDriverSession();
	  
	 String appPackage=((AndroidDriver)driver).getCurrentPackage();	  
	  
	 
	 Thread.sleep(2000);
	 
	 //terminateApp()
	 
	 System.out.println("Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));
	 
	 ((AndroidDriver)driver).terminateApp(appPackage);
	 
	 System.out.println("After terminate Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 Thread.sleep(2000);
	 
	 //activateApp()
	 
	 ((AndroidDriver)driver).activateApp(appPackage);
	 
	 
	 System.out.println("After Activate Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 Thread.sleep(2000);
	 
	 //un-install removeApp()
	 ((AndroidDriver)driver).removeApp(appPackage);
	 
	 
	 System.out.println("After uninstallation Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 Thread.sleep(2000);
	 
	 //installApp()
	 String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug (1).apk";
	 
	 ((AndroidDriver)driver).installApp(path);
	 
	 System.out.println("After installation Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 Thread.sleep(2000);
	 //Activate app
	 ((AndroidDriver)driver).activateApp(appPackage);
	 System.out.println("After Activate Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 Thread.sleep(2000);
	 
	 //runAppInBackground()
	 
	 ((AndroidDriver)driver).runAppInBackground(Duration.ofSeconds(4));
	 
	 
	 System.out.println("After Background execution Current status of application: "+((AndroidDriver)driver).queryAppState(appPackage));

	 
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
