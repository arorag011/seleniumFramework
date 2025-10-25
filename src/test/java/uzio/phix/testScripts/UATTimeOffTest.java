package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ProductionTimeOffPage;
import uzio.phix.utilities.BaseTestClass;


public class UATTimeOffTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Time Off Functionality successfully Completed")
	public void timeOffByEmployerAdmin(String Environment) throws InterruptedException   {
		createNode("timeOffByEmployerAdmin");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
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
	@Test(priority =2 , description = "Execution For Apply leave by Employee and Approve by Reporting Manager on EE Portal successfully Completed")
	public void timeOffApplybyEE(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			String userName="adam@mailinator.com";
			String password="Testing@123";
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
	@Test(priority =3 , description = "Execution For Approve Leave by Reporting Manager portal Completed")
	public void timeOffApproveByReportingManager(String Environment) throws InterruptedException   {
		createNode("timeOffApproveByReportingManager");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			String userName="aikenemp987@mailinator.com";
			String password="Testing@123";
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
	@Test(priority =4 , description = "Execution For Apply leave by Employee and Approve by Reporting Manager through Email Sucessfully Completed")
	public void timeOffApplybyEEForEmailApproval(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEEForEmailApproval");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			String userName="adam@mailinator.com";
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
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
	@Test(priority =5 , description = "Execution For Approve leave by email by reporting Manager Sucessfully Completed")
	public void approveByEmail(String Environment) throws InterruptedException   {
		createNode("approveByEmail");
		ProductionTimeOffPage page = PageFactory.initElements(driver, ProductionTimeOffPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			try {
			
				String userName="aikenemp987@mailinator.com";
				String password="Testing@123";
				eepage.employeeOREmployerLoginUsingTestData(userName, password);
				page.ApproveByReportingManagerorByERAdmin();
			}catch(Exception e) {
				getScreenshot("approveByEmail");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Approve Leave by email by reporting Manager ", ExtentColor.RED));

			}
		}
	
		
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Download Time Off Report successfully Completed")
	public void downloadTimeOffReport(String Environment) throws InterruptedException   {
		createNode("downloadTimeOffReport");
		try {
			EmployerLogin(Environment);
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