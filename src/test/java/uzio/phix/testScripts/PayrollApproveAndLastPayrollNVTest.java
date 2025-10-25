package uzio.phix.testScripts;

import java.util.List;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNVPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollApproveAndLastPayrollNVTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = " Approve Payroll  And verify Last Payroll Run")
	public void approvePayroll(String Environment) throws InterruptedException   {
		createNode("Payroll Approve And Last PayrollTest");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		SoftAssert assertion=new SoftAssert();
		PayrollRunGridVerificationNVPage page1 = PageFactory.initElements(driver, PayrollRunGridVerificationNVPage.class);

			try {
				
				 String empName=Reusables.DevPropReader("EmployerUserName", Environment);

				 uipage.payrollSetup();
					
					Thread.sleep(3000);
					uipage.payrolldashboardLinkOnly();
				
				String payDate=page1.getPayDateText();
				page1.clickonPayrollCalendar();
				Thread.sleep(5000);
				page1.clickonPayrollCalendarYear();
				boolean flagQarterly=ApplicationCommonFunction.checkQuarterlyTax(payDate);
				
				uipage.payrolldashboardLinkOnly();
				List<String> list=page.getPayrollDateAndPayDate();
				
				page.clickonresumeRegularPayrollBtn();
				uipage.clickGotItButton();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				page.clickonApprovePayroll();
				page.clickonYesButton();
				
				if(!flagQarterly) {
				boolean flag=page.lastPayrollRunGridVerification(empName,list.get(0).toString(),list.get(1).toString(),"EmployeePayrollGridVerificationNV");
				
				
			    if (flag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Last Payroll run  ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Last Payroll Run  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flag, "");
			    
				}
				else {
					boolean flag=page.lastPayrollRunGridVerification_Quaterly(empName,list.get(0).toString(),list.get(1).toString(),"EmployeePayrollGridVerificationNV");
					
					
				    if (flag) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Last Payroll run  ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Last Payroll Run  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flag, "");
				    
					}
			   				
			}catch(Exception e) {
				getScreenshot("approvePayroll");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Last Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}