package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunFirstPaycheckWithZeroContForAllCategoryPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationVAPage;
import uzio.phix.pageObjects.PayrollRunSecondPaycheckWithZeroContForAllCategoryPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunSecondPaycheckWithZeroContForAllCategory extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Deduction and contribution Completed")
	public void testSecondpaycheckContributionAndDeduction(String Environment) throws InterruptedException   {
		createNode("testSecondpaycheckContributionAndDeduction");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationVAPage page = PageFactory.initElements(driver, PayrollRunGridVerificationVAPage.class);
		PayrollRunSecondPaycheckWithZeroContForAllCategoryPage mainPage=PageFactory.initElements(driver, PayrollRunSecondPaycheckWithZeroContForAllCategoryPage.class);
		PayrollRunFirstPaycheckWithZeroContForAllCategoryPage firstpage = PageFactory.initElements(driver, PayrollRunFirstPaycheckWithZeroContForAllCategoryPage.class);
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {

			uipage.payrollDashboard();

			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			mainPage.modifyContributionAndDeduction();
			page.clickOnContinueButton();
			Thread.sleep(5000);
			page.clickOnContinueButton();
			firstpage.clickonEELink();
			firstpage.individuallEESecondPaycheckgridverification();
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			uipage.reachPayrollDashboard();
			approvepage.clickonresumeRegularPayrollBtn();
			uipage.clickGotItButton();
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
		}catch(Exception e) {
			getScreenshot("testSecondpaycheckContributionAndDeduction");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Deduction and contribution ", ExtentColor.RED));

		}
	}




}