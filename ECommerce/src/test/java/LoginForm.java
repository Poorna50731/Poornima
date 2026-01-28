import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.basetest.BaseTest;
import com.ecommerce.pageobjects.LoginPAge;

public class LoginForm  extends BaseTest{
	
	
	
	
	
	
	
	
		
	@Test
	public void actions() {
		lp.dologin("","");
	}
	@Test
	public void valid_fields() {
		lp.enteremailtf("admin@gmail.com");
		lp.enterpswtf("admin123");
		
		
	}
	@Test
	public void invalidemail() {
		lp.enteremailtf("admingmail.com");
		lp.enterpswtf("admin123");
	}
	
			
		
		
		
		
	
	
		

	}


