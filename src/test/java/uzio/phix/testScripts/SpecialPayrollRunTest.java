package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.SpecialPayrollRunPage;
import uzio.phix.utilities.BaseTestClass;


public class SpecialPayrollRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Run Special Payroll Completed")
	public void runSpecialPayroll(String Environment) throws InterruptedException   {
		createNode("runSpecialPayroll");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);


		try {
			uipage.payrollDashboard();
			page.specialPayrollRun();	
			page.clickOnContinueButton();
			page.verifySpecialPayrollGrid();
			lastpage.clickonApprovePayroll();
		    lastpage.clickonYesButton();
			page.clickOnSkipNowButton();
			page.lastPayrollRun();
			
		}catch(Exception e) {
			getScreenshot("runSpecialPayroll");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Run Special Payroll", ExtentColor.RED));

		}
	}




}