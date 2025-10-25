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
import uzio.phix.pageObjects.ProductionTimeOffPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionTimeOffTest extends BaseTestClass {
	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Time Off Policy Set Up andPolicy deletion Completed")
	public void setupPolicy(String Environment) throws InterruptedException   {
		createNode("setupPolicy");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EREmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);
		
			try {
				page.createLeavePolicy();
			    
			}catch(Exception e) {
				getScreenshot("setupPolicy");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to set up new policy employer admin ", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Apply leave by Employee and Approve by  Employer Admin successfully Completed")
	public void leaveApplybyEE(String Environment) throws InterruptedException   {
		createNode("leaveApplybyEE");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EEEmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);

			try {
				page.applyLeaveFromEEForERAdmin();
			    
			}catch(Exception e) {
				getScreenshot("leaveApplybyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by Reporting Manager on EE Portal ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Approve Leave by Employer Admin through Email Sucessfully Completed")
	public void approveLeaveviaEmailByERAdmin(String Environment) throws InterruptedException   {
		createNode("approveLeaveviaEmailByERAdmin");
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EREmail").get(0);
		String password=map.get("Password").get(0);
			try {
				page.approverequestviaERAdminEmail(userName);
				
				eepage.employeeOREmployerLoginUsingTestData(userName, password);
				page.ApproveByReportingManagerorByERAdmin();
			}catch(Exception e) {
				getScreenshot("approveLeaveviaEmailByERAdmin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by email ", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Time Off Functionality successfully Completed")
	public void timeOffByEmployerAdmin(String Environment) throws InterruptedException   {
		createNode("timeOffByEmployerAdmin");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EREmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("timeOffByEmployerAdmin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);
		
			try {
				page.applyLeaveByEmployerAdmin();
				page.adjustLeaveBalance();
			    
			}catch(Exception e) {
				getScreenshot("timeOffByEmployerAdmin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Time Off By employer admin ", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Apply leave by Employee and Approve by Reporting Manager on EE Portal successfully Completed")
	public void timeOffApplybyEE(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEE");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EEEmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);

			try {
				page.applyLeaveByEmployee();
			    
			}catch(Exception e) {
				getScreenshot("timeOffApplybyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by Reporting Manager on EE Portal ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Approve Leave by Reporting Manager portal Completed")
	public void timeOffApproveByReportingManager(String Environment) throws InterruptedException   {
		createNode("timeOffApproveByReportingManager");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("RMEmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);

			try {
				page.leaveApproveByReportingManager();
			    
			}catch(Exception e) {
				getScreenshot("timeOffApproveByReportingManager");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Approve leave ByReporting Manager ", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Apply leave by Employee and Approve by Reporting Manager through Email Sucessfully Completed")
	public void timeOffApplybyEEForEmailApproval(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEEForEmailApproval");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EEEmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);;
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);

			try {
				page.applyLeaveByEmployeeForEmail();
			    
			}catch(Exception e) {
				getScreenshot("timeOffApplybyEEForEmailApproval");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by email ", ExtentColor.RED));

			}
		}
	
		
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Approve leave by email by reporting Manager Sucessfully Completed")
	public void approveByEmail(String Environment) throws InterruptedException   {
		createNode("approveByEmail");
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("RMEmail").get(0);
		String password=map.get("Password").get(0);
			try {
				page.approverequestbyReportingManagerEmail(userName);
				
				eepage.employeeOREmployerLoginUsingTestData(userName, password);
				page.ApproveByReportingManagerorByERAdmin();
			}catch(Exception e) {
				getScreenshot("approveByEmail");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Approve Leave by email by reporting Manager ", ExtentColor.RED));

			}
		}
	
		
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Download Time Off Report successfully Completed")
	public void downloadTimeOffReport(String Environment) throws InterruptedException   {
		createNode("downloadTimeOffReport");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProducionTimeOffSanity","LoginData");
		String userName=map.get("EREmail").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);

			try {
				page.downloadAndVerifyTimeOffReport();
			}catch(Exception e) {
				getScreenshot("downloadTimeOffReport");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Download Time Off Report ", ExtentColor.RED));

			}
		}

}