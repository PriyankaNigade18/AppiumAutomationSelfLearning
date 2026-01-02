package com.DriverSession;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriversessionUsingAppPackage_Activity {
  @Test
  public void testSession() throws MalformedURLException, URISyntaxException
  {
	  //setup capability
	  UiAutomator2Options option=new UiAutomator2Options();
	  option.setCapability("appium:appPackage","com.google.android.deskclock");
	  option.setCapability("appium:appActivity","com.android.deskclock.DeskClock");
	  
	  //server address
	  URL url=new URI("http://0.0.0.0:4723").toURL();
	  
	  
	  //create driver session
	  AppiumDriver driver=new AndroidDriver(url,option);
	  System.out.println("Session id is: "+driver.getSessionId());
	  
	  
	  
	  
	  
	  
  }
}
