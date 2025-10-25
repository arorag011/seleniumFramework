package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.TerminateEEPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class TerminateMNEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Terminating Single Employee Completed")
	public void terminateEmployee(String Environment) throws InterruptedException   {
		createNode("Terminate Single Employee");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		TerminateEEPage page = PageFactory.initElements(driver, TerminateEEPage.class);
		SoftAssert assertion=new SoftAssert();
			try {
				
				page.clickOnEmployeesMenu();
				String ee3=Reusables.DevPropReader("EEUSERNAME_THIRD", Environment);
				page.clickOnThreeDotActions(ee3);
				page.clickOnTerminate();
				page.enterTerminateDate();
				page.clickOnTerminateReasonRetirement();
				page.clickonYesButton();
				page.clickOnTerminateButton();
				boolean flag=page.verifyTerminateEEName(ee3);
				 if (flag) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Terminated EE "+ee3+" ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Verified Terminated EE "+ee3+" ", ExtentColor.RED));

					}
				    assertion.assertTrue(flag,"");
				page.clickOnpayrollMenu();
				page.verifyEECountMN();
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("terminateEmployee");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Terminate Employee From Grid ", ExtentColor.RED));

			}
		}
		


	
}