package com.ecommerce.basetest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.BrowserManager;
import com.ecommerce.pageobjects.LoginPAge;
import com.ecommerce.utils.AccessPropertyFiles;

public class BaseTest {
	private WebDriver driver;
	protected LoginPAge lp;
	private AccessPropertyFiles propFile; 
	@BeforeMethod
	
	public void precondition() throws IOException {
		
		BrowserManager manager= new BrowserManager();
	 driver=manager.browserInit("chrome");
		 driver.manage().window().maximize();
		 propFile =new AccessPropertyFiles();
		 
		  String wait=propFile.prop.getProperty("minwait");
		  
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(wait)));
		 driver.manage().deleteAllCookies();
		 String url= propFile.prop.getProperty("testUrl");
		 driver.get(url);

		 lp = new LoginPAge(driver);
		  
	}

	@AfterMethod
	public void postcondition() {
		driver.quit();
	}
}
