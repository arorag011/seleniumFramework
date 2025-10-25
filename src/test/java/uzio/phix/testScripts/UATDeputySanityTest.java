package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNCPage;
import uzio.phix.pageObjects.UATDeputySanityPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class UATDeputySanityTest extends BaseTestClass {






	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For creating Business Completed")
	public void createBusiness(String Environment)   {
		createNode("createBusiness");

		try {

			UATDeputySanityPage page = PageFactory.initElements(driver, UATDeputySanityPage.class);
			page.createBusinessinDeputy();
			page.createArea();



		}catch(Exception e) {
			getScreenshot("createBusiness");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create Business", ExtentColor.RED));

		}


	}




	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For creating deputy connection from ER Completed")
	public void deputyConnection(String Environment)   {
		createNode("deputyConnection");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("DeputyUATSanity","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			//String userName="uzioemployer66085@mailinator.com";
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);


			UATDeputySanityPage page = PageFactory.initElements(driver, UATDeputySanityPage.class);
			page.connectDeputy(Environment);




		}catch(Exception e) {
			getScreenshot("deputyConnection");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to connect deputy", ExtentColor.RED));

		}


	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For setting bulk payrate Completed")
	public void setPayRate(String Environment)   {
		createNode("setPayRate");

		try {

			UATDeputySanityPage page = PageFactory.initElements(driver, UATDeputySanityPage.class);
			page.openDeputyPageandnavigateToBusiness();
			page.setBulkPayRate();



		}catch(Exception e) {
			getScreenshot("uploadingTimesheet");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to set Pay rate", ExtentColor.RED));

		}


	}
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For updating timesheetData Completed")
	public void updateTimeSheetData(String Environment)   {
		createNode("runPayrollwithSyncDeputy");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("DeputyUATSanity","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			UATDeputySanityPage deputypage = PageFactory.initElements(driver, UATDeputySanityPage.class);
            Thread.sleep(5000);
			uipage.payrollDashboard();
			Thread.sleep(3000);
			deputypage.getStartPayrollDateAndUpdateinTimeSheet();
		}catch(Exception e) {
			getScreenshot("runPayrollwithSyncDeputy");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Run Payroll with Sync deputy", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Uploading timesheet from ER Completed")
	public void uploadingTimesheet(String Environment)   {
		createNode("uploadingTimesheet");

		try {

			UATDeputySanityPage page = PageFactory.initElements(driver, UATDeputySanityPage.class);
			page.openDeputyPageandnavigateToBusiness();
			page.uploadTimeSheetFile("DeputySanityuploadTimeSheet1.xlsx");

		}catch(Exception e) {
			getScreenshot("uploadingTimesheet");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to upload TimeSheet", ExtentColor.RED));

		}


	}


	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Running Payroll From ER Completed")
	public void runPayrollwithSyncDeputy(String Environment)   {
		createNode("runPayrollwithSyncDeputy");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("DeputyUATSanity","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			//String userName="uzioemployer66085@mailinator.com";
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			PayrollRunGridVerificationNCPage page = PageFactory.initElements(driver, PayrollRunGridVerificationNCPage.class);

			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			UATDeputySanityPage deputypage = PageFactory.initElements(driver, UATDeputySanityPage.class);

			uipage.payrollDashboard();
			Thread.sleep(3000);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();			
			deputypage.syncTimeSheet();
			page.clickOnContinueButton();
			page.clickOnContinueButton();
			
			
			
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
		}catch(Exception e) {
			getScreenshot("runPayrollwithSyncDeputy");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Run Payroll with Sync deputy", ExtentColor.RED));

		}


	}




}