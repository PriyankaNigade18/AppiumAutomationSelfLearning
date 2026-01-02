package com.AppTesting;

import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class AlertHandling {
  @Test
  public void testAlert() throws InterruptedException 
  {
	  //create driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  
	  //app
	  driver.findElement(AppiumBy.accessibilityId("App")).click();
	  
	  //alert dialog
	  driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
	  
	  //alert1
	  driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
	  
	  Thread.sleep(1000);
	  
	  //alert handling
	  Alert alt1=driver.switchTo().alert();
	  System.out.println("Alert text is: "+alt1.getText());
	  
	  //ok
	  alt1.accept();
	  
	  
	  
	  
	  
	  
	  
  }
}
