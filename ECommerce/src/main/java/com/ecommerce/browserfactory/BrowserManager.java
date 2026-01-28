package com.ecommerce.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserManager {
	 private WebDriver driver;
	
	public WebDriver browserInit(String browserName) {
		browserName=browserName.toLowerCase();
		 switch(browserName) {
		 case"chrome":
		 driver=new ChromeDriver();
		 break;
		 case"firefox":
		 driver=new ChromeDriver();
		 break;
		 case"edge":
		 driver=new ChromeDriver();
		 break;
		 
		 default:
			 System.out.println("=== invalid browser");
		 	
	}
	return driver;
	}
}