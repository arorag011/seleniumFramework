package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CRMProjectAndJobPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ProductionTimeTrackingPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class CRMProjectAndJobTest extends BaseTestClass {






	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding time entry and Time Off Completed")
	public void addTimeentryAndTimeOff(String Environment) throws InterruptedException   {
		createNode("addTimeentryAndTimeOff");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobTestData",Environment.toLowerCase().toString());

		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EREmail").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		CRMProjectAndJobPage page = PageFactory.initElements(driver, CRMProjectAndJobPage.class);
		ProductionTimeTrackingPage prodpage=PageFactory.initElements(driver, ProductionTimeTrackingPage.class);

		try {
			page.switchER(map.get("companyName").get(0));
			page.moveToTimeTrackingPage("Adam");
			page.addTimeEntry(Environment,8);
			page.moveToTimeTrackingPage();
			page.approveallEEHours();
			prodpage.syncPayroll();

		}catch(Exception e) {
			getScreenshot("addTimeentryAndTimeOff");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to add Time Entry And Time Off by ER ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Validating added sync time off and Timesheet data and Approve Payroll Completed")
	public void validateDataAndApprovePayroll(String Environment) throws InterruptedException   {
		createNode("validateDataAndApprovePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobTestData",Environment.toLowerCase().toString());

		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EREmail").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		CRMProjectAndJobPage page = PageFactory.initElements(driver, CRMProjectAndJobPage.class);

		try {
			page.switchER(map.get("companyName").get(0));
			List<List<String>> xlsEEData=page.allEEXLSData(Environment,"CRMProjectAndJobTestData");
			page.runRegularPayroll(Environment,"CRMProjectAndJobTestData",xlsEEData);

		}catch(Exception e) {
			getScreenshot("validateDataAndApprovePayroll");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to validate TimeSheet And Time Off Sync Data ", ExtentColor.RED));

		}
	}


	



}