package com.AppTesting;

import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ClickGesture {
  @Test
  public void testClickGesture()
  {
	  
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  //element click action
	  //driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  
	  //using click gesture
	 WebElement ele= driver.findElement(AppiumBy.accessibilityId("Views"));
	 
	 driver.executeScript("mobile:clickGesture",ImmutableMap.of(
			 
			 "elementId",((RemoteWebElement)ele).getId()
			 
			 ));
	 
	 System.out.println("Click Gesture is completed!");
	 
	 
	 
	 
	 
	 
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
