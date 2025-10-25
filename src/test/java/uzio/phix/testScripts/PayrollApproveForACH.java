package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.GenerateACHMTSPTSAndRTSPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationAKPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollApproveForACH extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = " Approve Payroll  Completed")
	public void approvePayrollSecondPaycheck(String Environment) throws InterruptedException   {
		createNode("Approve Payroll For Second Paycheck");
		try {
			
			GenerateACHMTSPTSAndRTSPage mainPage = PageFactory.initElements(driver, GenerateACHMTSPTSAndRTSPage.class);
			String employername=mainPage.loginBasedOnEnv(Environment);
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			page.openemployerLoginPage(Environment);
			page.employeeOREmployerLoginUsingTestData(employername, "Testing@123");
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		PayrollRunGridVerificationAKPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationAKPage.class);

		try {

			uipage.payrollDashboard();
			runpage.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			Thread.sleep(9000);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			page.clickonApprovePayroll();
			page.clickonYesButton();

		}catch(Exception e) {
			getScreenshot("approvePayrollSecondPaycheck");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Approve Payroll For Second Paycheck ", ExtentColor.RED));

		}
	}




}