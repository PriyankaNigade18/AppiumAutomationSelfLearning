package com.AppTesting;

import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.ScreenshotUtil;
import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LongClickGestureTest {
  @Test
  public void testLongClickGesture() throws InterruptedException 
  {
	  
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  ScreenshotUtil.getScreenshot(driver,"HomePage");
	  
	  //views
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  Thread.sleep(1000);
	  
	  ScreenshotUtil.getScreenshot(driver,"ViewPage");
	  //drag n drop
	  driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	  Thread.sleep(1000);
	  
	  ScreenshotUtil.getScreenshot(driver,"DotPage");
	  
	  
	  //dot1
	  WebElement ele=driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));
	  
	  //mobile:longClickGesture
	  
	  driver.executeScript("mobile: longClickGesture",ImmutableMap.of(
			  
			  "elementId",((RemoteWebElement)ele).getId(),
			  "duration",4000
			  
			  
			  ));
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
