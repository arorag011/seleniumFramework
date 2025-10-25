package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollApproveForFifthPayCheckMAPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollFifthPayCheckMATest extends BaseTestClass {
	
		@Parameters("Environment")
		@Test(priority =1 , description = "Employee FLI tax is displaying For MA state during payroll run when on State taxation page Completed")
		public void verifyFLITaxMAState(String Environment) throws InterruptedException   {
			createNode("Approve Payroll For Third Paycheck");
			try {
				EmployerLogin(Environment);
			}catch(InterruptedException e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
				return;
			}
			PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollApproveForFifthPayCheckMAPage thirdPaycheck=PageFactory.initElements(driver, PayrollApproveForFifthPayCheckMAPage.class);
			PayrollRunGridVerificationPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
	
			try {
	
					page.clickonPayrollMainMenuLink();
					thirdPaycheck.clickonStartRegularPayrollButton();
					runpage.clickOnContinueButton();
					runpage.clickOnContinueButton();
					String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
					thirdPaycheck.clickonFourthUserLink(userName);
					boolean taxesUIData=thirdPaycheck.verifyOnlyMATax();
					  if (taxesUIData) {
							childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Taxes For MA state for  Employee "+userName+" ", ExtentColor.GREEN));
	
						} else {
							childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify All Taxes For MA state for  Employee "+userName+"  ", ExtentColor.RED));
	
						}
					
					   
						thirdPaycheck.clickOnBackButton();
						page.clickonApprovePayroll();
						page.clickonYesButton();
				}catch(Exception e) {
					getScreenshot("verifyFLITaxMAState");
					childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify All Taxes For MA state for  Employee  ", ExtentColor.RED));
	
				}
			}
			
	
	
		
	}


	
