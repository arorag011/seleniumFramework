package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunForZOHOPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationAKPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunForZOHOTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Running Payroll Completed")
	public void payrollrunForZOHO(String Environment) throws InterruptedException   {
		createNode("payrollrunForZOHO");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		String userName="uzioemployer81626@mailinator.com";
		String password="Testing@123";
		eepage.openemployerLoginPage(Environment);
		eepage.employeeOREmployerLoginUsingTestData(userName, password);

		PayrollRunGridVerificationAKPage page = PageFactory.initElements(driver, PayrollRunGridVerificationAKPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		PayrollRunForZOHOPage payzohopage=PageFactory.initElements(driver, PayrollRunForZOHOPage.class);
		try {
			uipage.payrollDashboard();
			Thread.sleep(3000);
			payzohopage.clickonBiWeeklyLink();
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			payzohopage.selectBiWeeklyEE();
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			Thread.sleep(10000);
			mainpage.clickOnContinueButton();
			lastpage.clickonApprovePayroll();
			lastpage.clickonYesButton();
			Thread.sleep(10000);
			payzohopage.clickonskipfornow();
			payzohopage.clickonWeeklyLink();
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			payzohopage.selectWeeklyEE();
			mainpage.clickOnContinueButton();
			Thread.sleep(10000);
			mainpage.clickOnContinueButton();
			lastpage.clickonApprovePayroll();
			lastpage.clickonYesButton();
			Thread.sleep(10000);
			payzohopage.clickonskipfornow();

		}catch(Exception e) {
			getScreenshot("payrollrunForZOHO");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Run Payroll ", ExtentColor.RED));

		}
	}




}