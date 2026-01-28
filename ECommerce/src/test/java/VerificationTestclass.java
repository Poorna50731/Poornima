import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.ecommerce.basetest.BaseTest;

public class VerificationTestclass extends BaseTest{
	@Test
	 public void verifyCart() {
		 String expectedText="Cart";
		 String actualText=lp.fetchCartText(); 
		 Assert.assertEquals(actualText, expectedText);
		 Reporter.log("verification of cart text is done",true);
	 }
	 @Test
	 public void verifyElementDisplayed() {
		boolean flag1=lp.verifywomenelement() ;
		boolean flag2=lp.verifydresselement() ;
		boolean flag3=lp.verifyTShirtsElement() ;
		boolean flag4=lp.verifyBlogElement() ; 
		
		Assert.assertTrue(flag1);
		Assert.assertTrue(flag2);
		Assert.assertTrue(flag3);
		Assert.assertTrue(flag4);
		
	 }
@Test
public void searchButtonValidation() {
	lp.verifysearchbtn();
}
}
