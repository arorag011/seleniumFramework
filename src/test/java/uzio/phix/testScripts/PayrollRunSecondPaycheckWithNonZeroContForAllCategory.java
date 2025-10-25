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
import uzio.phix.pageObjects.PayrollRunSecondPaycheckWithNonZeroContForAllCategoryPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunSecondPaycheckWithNonZeroContForAllCategory extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Deduction and contribution Completed")
	public void testSecondpaycheckContributionAndDeduction(String Environment) throws InterruptedException   {
		createNode("testsecondpaycheckContributionAndDeduction");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationVAPage page = PageFactory.initElements(driver, PayrollRunGridVerificationVAPage.class);
		PayrollRunSecondPaycheckWithNonZeroContForAllCategoryPage mainPage=PageFactory.initElements(driver, PayrollRunSecondPaycheckWithNonZeroContForAllCategoryPage.class);
		PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage firstpage = PageFactory.initElements(driver, PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage.class);
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {
			
				uipage.payrollDashboard();
				
				page.clickOnStartRegularPayroll();
				mainPage.modifyContributionAndDeduction();
				page.clickOnContinueButton();
				Thread.sleep(5000);
				page.clickOnContinueButton();
				firstpage.clickonEELink();
                firstpage.individuallEESecondPaycheckgridverification();
                PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				page.clickOnpayrollMenu();

				approvepage.clickonresumeRegularPayrollBtn();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				approvepage.clickonApprovePayroll();
				approvepage.clickonYesButton();
			    				
			}catch(Exception e) {
				getScreenshot("testsecondpaycheckContributionAndDeduction");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Deduction and contribution ", ExtentColor.RED));

			}
		}
		


	
}