package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.ProductionRedirectionSanityPage;
import uzio.phix.utilities.BaseTestClass;


public class ProductionUZIOERAndEEAndBRRedirectionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Redirecting Broker Portal from UZIO Portal successfully Completed")
	public void redirectingbrokerlLogin(String Environment) throws InterruptedException   {
		createNode("redirectingbrokerlLogin");
		ProductionRedirectionSanityPage page = PageFactory.initElements(driver, ProductionRedirectionSanityPage.class);


		try{
			
			page.checkBrokerPortalRedirection();
			}catch(Exception e) {
				getScreenshot("redirectingbrokerlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Redirecting Broker Portal from UZIO Portal", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 ,description = "Execution For Redirecting Employer Portal from UZIO Portal successfully Completed")
	public void redirectingemployerlLogin(String Environment) throws InterruptedException   {
		createNode("redirectingemployerlLogin");
		ProductionRedirectionSanityPage page = PageFactory.initElements(driver, ProductionRedirectionSanityPage.class);


		try {
			   page.checkemployerPortalRedirection(); 
			}catch(Exception e) {
				getScreenshot("redirectingemployerlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Redirecting Employer Portal from UZIO Portal successfully ", ExtentColor.RED));

				
			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Redirecting Employee Portal from UZIO Portal successfully Completed")
	public void redirectingemployeelLogin(String Environment) throws InterruptedException   {
		createNode("redirectingemployeelLogin");
		ProductionRedirectionSanityPage page = PageFactory.initElements(driver, ProductionRedirectionSanityPage.class);


		try {
			page.checkEmployeePortalRedirection();
			}catch(Exception e) {
				getScreenshot("redirectingemployeelLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Redirecting Employee Portal from UZIO Portal successfully ", ExtentColor.RED));

				
			}
		}
		
	
	

}