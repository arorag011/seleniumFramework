package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollRunGridVerificationMNPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollGridDraftTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Payroll Draft Grid Completed")
	public void PayrollDraftGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Grid");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationMNPage page = PageFactory.initElements(driver, PayrollRunGridVerificationMNPage.class);
		
			try {
				
				page.clickOnpayrollMenu();
				page.clickOnStartRegularPayroll();
				page.modifyGridData();
    			page.clickOnContinueButton();
				Thread.sleep(3000);
				page.clickOnContinueButton();

				
			}catch(Exception e) {
				getScreenshot("PayrollDraftGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}