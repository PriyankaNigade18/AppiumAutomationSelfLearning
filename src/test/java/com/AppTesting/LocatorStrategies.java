package com.AppTesting;

import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LocatorStrategies {
  @Test
  public void testLocators() throws InterruptedException 
  {
	  
	  //create a Appium driver session
	  
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  //locator1: AccessibilityId
	  WebElement ele1=driver.findElement(AppiumBy.accessibilityId("Accessibility"));
	  System.out.println("Text of element1: "+ele1.getText());
	  //click
	  ele1.click();
	  
	  Thread.sleep(2000);
	  //back
	  driver.navigate().back();
	  
	  //Locator2: xpath
	  WebElement ele2=driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Animation\"]"));
	  System.out.println("Text of element2: "+ele2.getText());
	  //click
	  ele2.click();
	  
	  Thread.sleep(2000);
	  driver.navigate().back();
	  
	  
	  //Locator3: -android uiautomator
	  WebElement ele3=driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"App\")"));
	  System.out.println("Text of element3: "+ele3.getText());
	  //click
	  ele3.click();
	  
	  Thread.sleep(2000);
	  driver.navigate().back();
	  
	  //locator4: className
	  WebElement ele4=driver.findElements(AppiumBy.className("android.widget.TextView")).get(5);
	  System.out.println("Text of element4: "+ele4.getText());
	  //click
	  ele4.click();
	  
	  Thread.sleep(2000);
	  driver.navigate().back();
	  
	  
	  //locator5: resource-id(id)
	  WebElement ele5=driver.findElements(AppiumBy.id("android:id/text1")).get(11);
	  System.out.println("Text of element5: "+ele5.getText());
	  //click
	  ele5.click();
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
  }
}
