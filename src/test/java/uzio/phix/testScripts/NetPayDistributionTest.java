package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NetPayDistributionPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationUTPage;
import uzio.phix.pageObjects.PayrollRunIndividualEEUTPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class NetPayDistributionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For validating net paydistribution Completed")
	public void netpaydistribution(String Environment) throws InterruptedException   {
		createNode("netpaydistribution");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}   
		
		try {
		  NetPayDistributionPage page = PageFactory.initElements(driver, NetPayDistributionPage.class);
		  page.netpaydistributionPaycheckScenario1();
		  page.netpaydistributionPaycheckScenario2();
		  page.netpaydistributionPaycheckScenario3();
		   

		   PayrollRunIndividualEEUTPage nvpage = PageFactory.initElements(driver, PayrollRunIndividualEEUTPage.class);
		   PayrollRunGridVerificationUTPage newUTpage = PageFactory.initElements(driver, PayrollRunGridVerificationUTPage.class);

			nvpage.clickonPayrollMainMenuLink();
			Thread.sleep(9000);
			newUTpage.clickOnpayrollMenu();
			newUTpage.clickOnStartRegularPayroll();
			page.enterAmountForAaron();
			newUTpage.clickOnContinueButton();
			newUTpage.clickOnContinueButton();
			
			String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
			String ee2=Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
			String ee3=Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
			nvpage.clickuserNameLink(ee1);
			Thread.sleep(7000);
			page.adamEE();
			nvpage.clickonBackButton();
			nvpage.clickuserNameLink(ee2);
			Thread.sleep(7000);
			
			page.aikenEE();
			nvpage.clickonBackButton();
			nvpage.clickuserNameLink(ee3);
			Thread.sleep(7000);
		    page.aaronEE();
			
		
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("netpaydistribution");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Change Net Pay", ExtentColor.RED));

			}
		}
		


	
}