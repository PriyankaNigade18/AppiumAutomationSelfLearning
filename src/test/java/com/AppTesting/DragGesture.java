package com.AppTesting;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class DragGesture {
  @Test
  public void testDragGesture()
  {
	  
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  
	  //views
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  
	  
	  //drag n drop
	  
	  driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	  
	  
	  //dot3
	  WebElement ele=driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_3"));
	  
	  
	  //gesture
	  driver.executeScript("mobile:dragGesture",ImmutableMap.of(
			  
			  "elementId", ((RemoteWebElement)ele).getId(),
			  "endX",835,
			  "endY",1323
			  
			  ));
	  
	  
	  //validation
	  
	  String expMessage="Dropped!";
	  String actMessage=driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
	  
	  Assert.assertTrue(actMessage.contains(expMessage),"Test Fail!");
	  System.out.println("Test Pass!");
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
