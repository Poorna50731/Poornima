package com.ecommerce.pageobjects;

import java.security.PrivateKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class LoginPAge {
	 private WebDriver driver;
	final  private By emailTf=By.id("email");
	final private By pswtf=By.id("passwd");
	final private By signBtn= By.id("SubmitLogin");
	
	
	//verification
	final private By cartbtn=By.xpath("//b[.='Cart']");
	final private By womenelement=By.xpath("//a[.='Women']");
	final private By dressElement=By.xpath("(//a[.='Dresses'])[2]");
	final private By TShirtsElement=By.xpath("(//a[.='T-shirts'])[2]");
	final private By BlogElement=By.xpath("(//a[.='Blog'])");
	final private By searchbtn=By.name("submit_search");
	final private By searchelemetxt=By.id("search_query_top");
	
		

		
	
	
	public LoginPAge(WebDriver driver) {
	 this.driver=driver;

}
	public void enteremailtf(String emailValue) {
		driver.findElement(emailTf).sendKeys(emailValue);
	}
	public void enterpswtf(String pswdvalue) {
		driver.findElement(pswtf).sendKeys(pswdvalue);
}
	public void clicksignbtn() {
		driver.findElement(signBtn).click();
	}
	public void dologin(String emailValue,String pswdvalue) {
		driver.findElement(emailTf).sendKeys(emailValue);
		driver.findElement(pswtf).sendKeys(pswdvalue);
		driver.findElement(signBtn).click();
	}
	
	public String fetchCartText() {
		  WebElement cartTextValue = driver.findElement(cartbtn);
				 String value = cartTextValue.getText();
		System.out.println("the text value is:"+value);
		return value;
	}
	
	public boolean verifywomenelement() {
		return driver.findElement(womenelement).isDisplayed();
		
		
	}
	public boolean verifydresselement() {
		return driver.findElement(dressElement).isDisplayed();
	}
	public boolean verifyTShirtsElement() {
		return driver.findElement(TShirtsElement).isDisplayed();
	}

	public boolean verifyBlogElement() {
		return driver.findElement(BlogElement).isDisplayed();
	}
	public void verifysearchbtn() {
		WebElement element = driver.findElement(searchbtn);
		if(element.isDisplayed()){
			System.out.println("the search button is displayed");	
		if(element.isEnabled()){
			System.out.println("the search button is enabled");
		}
		
		else {
			System.out.println("the search is disabled");
		}
		}
		
	
		else {
			System.out.println("the searfch is not displayed");
	
	}
	}
public boolean verifysearchelemetxt() {
	return driver.findElement(searchelemetxt).isDisplayed();
}
	
	
	
	
}
