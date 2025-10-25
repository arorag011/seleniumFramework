package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollApproveForFourthPayCheckWAPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollFourthPayCheckWATest extends BaseTestClass {
	
		@Parameters("Environment")
		@Test(priority =1 , description = "Employee FLI tax is displaying For WA state during payroll run when on State taxation page Completed")
		public void verifyFLITaxWAState(String Environment) throws InterruptedException   {
			createNode("Approve Payroll For Third Paycheck");
			try {
				EmployerLogin(Environment);
			}catch(InterruptedException e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
				return;
			}
			PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollApproveForFourthPayCheckWAPage thirdPaycheck=PageFactory.initElements(driver, PayrollApproveForFourthPayCheckWAPage.class);
			PayrollRunGridVerificationPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
	
			try {
	
					page.clickonPayrollMainMenuLink();
					thirdPaycheck.clickonStartRegularPayrollButton();
					runpage.clickOnContinueButton();
					runpage.clickOnContinueButton();
					String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
					thirdPaycheck.clickonFourthUserLink(userName);
					boolean taxesUIData=thirdPaycheck.verifyFLITax();
					  if (taxesUIData) {
							childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified FLI Taxes For WA state for  Employee "+userName+" ", ExtentColor.GREEN));
	
						} else {
							childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify FLI Taxes For WA state for  Employee "+userName+"  ", ExtentColor.RED));
	
						}
					
					  page.clickonPayrollMainMenuLink();
						page.clickonresumeRegularPayrollBtn();
						Thread.sleep(9000);
						PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
						mainpage.clickOnContinueButton();
						mainpage.clickOnContinueButton();
						page.clickonApprovePayroll();
						page.clickonYesButton();
				}catch(Exception e) {
					getScreenshot("verifyFLITaxWAState");
					childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify FLI Taxes For WA state for  Employee  ", ExtentColor.RED));
	
				}
			}
			
	
	
		
	}


	
