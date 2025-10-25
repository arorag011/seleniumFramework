package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class BenefitNewBRAndERAndEELoginPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement eemainMenuLink;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void validateLoggedInUser(String useremail)
	{
		
		try {
			Thread.sleep(7000);
			String userName="uzio "+useremail.replace("uzio", "").replace("@mailinator.com", "");
			WebElement element=driver.findElement(By.xpath("//a[span[contains(.,'Welcome')]][span[contains(.,'"+userName+"')]]"));
			function.isElementPresent(element, "Validated Logged in User "+userName+" ");
			Thread.sleep(3000);
           			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
}
