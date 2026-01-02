package com.MobileScenarios;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class NotificationHandling {
  @Test
  public void testNotification() throws InterruptedException 
  {
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  //Open notification
	  ((AndroidDriver)driver).openNotifications();
	  
	  Thread.sleep(2000);
	  
	  //header for notification 1
	  String header1=driver.findElement(AppiumBy.id("android:id/app_name_text")).getText();
	  System.out.println("Header is: "+header1);
	  
	  //group of titles
	  List<WebElement> allTitle=driver.findElements(AppiumBy.id("android:id/title"));
	  System.out.println("Total Notification Titles: "+allTitle.size());
	  
	  for(WebElement i:allTitle)
	  {
		  System.out.println(i.getText());
	  }
	  
	  
	  //text of notification
	  String text=driver.findElement(AppiumBy.id("android:id/big_text")).getText();
	  System.out.println("Notification text is: "+text);
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
