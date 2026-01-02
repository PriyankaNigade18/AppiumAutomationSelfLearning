package com.MobileScenarios;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.MobileUtility;
import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class TestNetWorkConfiguration {
  @Test
  public void testToggleWifiSetup() 
  {
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  //toogleWifi
	  System.out.println("Current status for wifi is: ON");
	  //ON-->Off
	  ((AndroidDriver)driver).toggleWifi();
	  
	  System.out.println("Current status for wifi is: OFF");
	  //OFF--->ON
	  ((AndroidDriver)driver).toggleWifi();
	  
	 	  
  }
  
  
  
  @Test
  public void testToggleData()
  {
	  //create driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  
	  //swipe left
	  WebElement area=driver.findElement(AppiumBy.id("com.android.systemui:id/tile_page"));
	  MobileUtility.swipeLeft(driver,area);
	  
	  System.out.println("Current status of MobileData is: ON");
	  //ON---->OFF
	  
	  ((AndroidDriver)driver).toggleData();
	  
	  System.out.println("Current status of MobileData is: OFF");

	  
	  
  }
  
  
  @Test
  public void testAirplaneMode()
  {
	  
	//create driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  
	  //swipe left
	  WebElement area=driver.findElement(AppiumBy.id("com.android.systemui:id/tile_page"));
	  MobileUtility.swipeLeft(driver,area);
	  
	  System.out.println("Current status for airplaneMode(): OFF");
	  
	  ((AndroidDriver)driver).toggleAirplaneMode();
	  
	  System.out.println("Current status for airplaneMode(): ON");
	  
	  
	  
	  
	  
	  
	  
	  
  }
  
  
  
  
  
  
  
  
  
  
  
  
  
}
