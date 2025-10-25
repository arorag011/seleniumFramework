package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationVAPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunFirstPaycheckWithNonZeroContForAllCategory extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Deduction and contribution Completed")
	public void testfirstpaycheckContributionAndDeduction(String Environment) throws InterruptedException   {
		createNode("testfirstpaycheckContributionAndDeduction");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationVAPage page = PageFactory.initElements(driver, PayrollRunGridVerificationVAPage.class);
		PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage mainPage = PageFactory.initElements(driver, PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage.class);
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {
			
				mainPage.checkEEProfileDeductionAndContribution();
				uipage.payrollDashboard();
				Thread.sleep(7000);
				page.clickOnStartRegularPayroll();
				mainPage.ValidateEditDeductionAndContributionAmount();
				page.clickOnContinueButton();
				Thread.sleep(5000);
				page.clickOnContinueButton();
				
				mainPage.clickonEELink();
				boolean flag=mainPage.individuallEEgridverification();
				if(flag)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated EE Tax Data ", ExtentColor.GREEN));
	
				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate EE Tax Data", ExtentColor.RED));

				}
				PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				page.clickOnpayrollMenu();

				approvepage.clickonresumeRegularPayrollBtn();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				approvepage.clickonApprovePayroll();
				approvepage.clickonYesButton();
			    				
			}catch(Exception e) {
				getScreenshot("testfirstpaycheckContributionAndDeduction");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Deduction and contribution ", ExtentColor.RED));

			}
		}
		


	
}