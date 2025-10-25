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


public class CRMProjectAndJobSanityTest extends BaseTestClass {






	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For creating New Customer and New Project Completed")
	public void addNewCustomer(String Environment) throws InterruptedException   {
		createNode("addNewCustomer");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			page.addCustomer();
			page.createNewProject();

		}catch(Exception e) {
			getScreenshot("addNewCustomer");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to create New Customer and New Project Completed", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For assigning Additional Job to EE and Its validation Completed")
	public void assignJobToEEandVerifyData(String Environment) throws InterruptedException   {
		createNode("assignJobToEEandVerifyData");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			page.assignallJobsFromAdditionalJob();

		}catch(Exception e) {
			getScreenshot("assignJobToEEandVerifyData");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to  assigning Additional Job to EE and Its validation", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For clockin via EE impersonation and Data of Project and Job also clockin clockout Data Validation Completed")
	public void clockinClockoutDataValidation(String Environment) throws InterruptedException   {
		createNode("clockinClockoutDataValidation");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			page.switchToEEAccount();
			page.validateProjectAndJobData();
			page.clockinAndClockoutfromEEImper();

		}catch(Exception e) {
			getScreenshot("clockinClockoutDataValidation");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to For clockin via EE impersonation and Data of Project and Job also clockin clockout Data Validation  ", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For clockin via EE Login and Data of Project and Job also clockin clockout Data Validation Completed")
	public void clockinClockoutFromEE(String Environment) throws InterruptedException   {
		createNode("clockinClockoutFromEE");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			String userName=map.get("EEEmail").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employee cannot login", ExtentColor.RED));
			return;
		}
		CRMProjectAndJobPage page = PageFactory.initElements(driver, CRMProjectAndJobPage.class);

		try {
			
			page.clockinAndClockoutfromEEImper();
			page.clockinAndClockoutfromEE();

		}catch(Exception e) {
			getScreenshot("clockinClockoutFromEE");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to For clockin via EE impersonation and Data of Project and Job also clockin clockout Data Validation  ", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Adding time entry and Time Off Completed")
	public void addTimeentryAndTimeOff(String Environment) throws InterruptedException   {
		createNode("addTimeentryAndTimeOff");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			page.moveToTimeTrackingPage("Sam");
			page.addTimeEntry(Environment,3);
			page.moveToTimeTrackingPage();
			page.approveallEEHours();
			prodpage.syncPayroll();

		}catch(Exception e) {
			getScreenshot("addTimeentryAndTimeOff");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to add Time Entry And Time Off by ER ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Validating added sync time off and Timesheet data and Approve Payroll Completed")
	public void validateDataAndApprovePayroll(String Environment) throws InterruptedException   {
		createNode("validateDataAndApprovePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			List<List<String>> xlsEEData=page.allEEXLSanityData(Environment,"CRMProjectAndJobSanityTestData");
			page.runRegularPayroll(Environment,"CRMProjectAndJobSanityTestData",xlsEEData);

		}catch(Exception e) {
			getScreenshot("validateDataAndApprovePayroll");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to validate TimeSheet And Time Off Sync Data ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Delete Project  Completed")
	public void deleteProject(String Environment) throws InterruptedException   {
		createNode("deleteProject");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobSanityTestData",Environment.toLowerCase().toString());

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
			page.deleteProject();
		}catch(Exception e) {
			getScreenshot("deleteProject");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to delete Project Completed", ExtentColor.RED));

		}
	}
	
	
	
}