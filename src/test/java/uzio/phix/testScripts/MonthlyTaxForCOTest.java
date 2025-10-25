package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollRunGridVerificationUTPage;
import uzio.phix.utilities.BaseTestClass;


public class MonthlyTaxForCOTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Payroll Grid Completed")
	public void verifyPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Grid");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationUTPage page = PageFactory.initElements(driver, PayrollRunGridVerificationUTPage.class);
		
			try {
				//code need
				page.clickOnpayrollMenu();
				
								
				
				
				
				
			}catch(Exception e) {
				getScreenshot("PayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}