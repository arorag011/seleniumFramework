package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.WhiteLabelCommonEREEAndBRLoginPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationAKPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollApproveCafePayTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = " Approve Payroll  And verify Last Payroll Run")
	public void approvePayroll(String Environment)    {
		createNode("CafepayPayrollApprove");
		EmployeeLoginPageObjects epage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			epage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayUATLoginSanity","LoginData");
			String userName=map.get("ERUserName").get(0);
			String password=map.get("ER_Password").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
       PayrollRunGridVerificationAKPage grid=PageFactory.initElements(driver, PayrollRunGridVerificationAKPage.class);
		SoftAssert assertion=new SoftAssert();
			try {

				uipage.payrollDashboard();
				
				
				grid.clickOnStartRegularPayroll();
				uipage.clickGotItButton();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				page.clickonApprovePayroll();
				page.clickonYesButton();
				
				boolean flag=driver.findElement(By.xpath("//span[contains(text(),'Your payroll is successfully approved. We will take it from here to ensure on time direct deposit of salaries, remittance of taxes, and child support payments.')]")).isDisplayed();
				
			    if (flag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Last Payroll run  ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Last Payroll Run  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flag, "");
			    
			    
			   				
			}catch(Exception e) {
				getScreenshot("approvePayroll");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Last Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}