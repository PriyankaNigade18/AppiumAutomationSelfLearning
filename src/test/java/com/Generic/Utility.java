package com.Generic;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Utility 
{
	public static AppiumDriver driver;
	
	
	public static AppiumDriver createDriverSession() 
	{
		//set the capability
		UiAutomator2Options option=new UiAutomator2Options();
		String path=System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug (1).apk";
		option.setCapability("appium:app",path);
		
		try {
		//server address
		URL url=new URI("http://0.0.0.0:4723").toURL();
		
		//create driver session
		 driver=new AndroidDriver(url,option);
		 System.out.println("Session id is: "+driver.getSessionId());
		}catch(Exception e)
		{
			
		}
		
		return driver;
	}

}
