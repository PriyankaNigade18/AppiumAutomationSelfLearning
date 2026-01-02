package com.AppTesting;

import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class StartEmulatorAutomatically {
  @Test
  public void testDriverSessionToLaunchEmulator() throws MalformedURLException, URISyntaxException
  {
	  //set the capability
	  UiAutomator2Options option=new UiAutomator2Options();
	  String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug (1).apk";
	  option.setCapability("appium:app",path);
	  	  
	  option.setCapability("appium:avd","Pixel_9_Pro_API_35");
	  option.setCapability("appium:avdLaunchTimeout",240000);
	  
	  //server address
	  URL url=new URI("http://0.0.0.0:4723").toURL();
	  
	  //create driver session
	  AppiumDriver driver=new AndroidDriver(url,option);
	  System.out.println("Session id is: "+driver.getSessionId());
	  
	  
	  
	  
	  
  }
}
