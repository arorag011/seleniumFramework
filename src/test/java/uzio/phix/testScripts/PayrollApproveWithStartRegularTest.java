package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollApproveWithStartRegularTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = " Approve Payroll  And verify Last Payroll Run For VA Completed")
	public void approvePayroll(String Environment) throws InterruptedException   {
		createNode("Payroll Approve And Last PayrollTest For VA");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {

				uipage.payrollDashboard();
				
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);

				
				mainpage.clickOnStartRegularPayroll();
				uipage.clickGotItButton();
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				page.clickonApprovePayroll();
				page.clickonYesButton();
				Thread.sleep(15000);
				AddEmployeeByCensusUploadPage eepage = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
				eepage.deleteEE();
			}catch(Exception e) {
				getScreenshot("approvePayroll");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to get EE Alert Message ", ExtentColor.RED));

			}
		}
		


	
}