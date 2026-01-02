package com.MobileScenarios;

import java.time.Duration;

import org.openqa.selenium.ScreenOrientation;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class AutomateLock_Unlock_RotateDevice {
  @Test
  public void testLock_Unlock_RotateDevice() throws InterruptedException
  {
	  
	  //create appium driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  
	  //lock device
	  //((AndroidDriver)driver).lockDevice(Duration.ofSeconds(2));
	  
	  ((AndroidDriver)driver).lockDevice();
	  
	  Thread.sleep(2000);
	  
	  //unlock device
	  
	  ((AndroidDriver)driver).unlockDevice();
	  
	  
	  Thread.sleep(2000);
	  
	  ((AndroidDriver)driver).rotate(ScreenOrientation.LANDSCAPE);
	  
	  Thread.sleep(2000);
	  
	  
	  ((AndroidDriver)driver).rotate(ScreenOrientation.PORTRAIT);
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
