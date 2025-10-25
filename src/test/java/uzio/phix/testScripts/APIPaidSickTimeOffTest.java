package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.APITimeOffPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class APIPaidSickTimeOffTest extends BaseTestClass {

	
		

	
	@Parameters("Environment")
	@Test(priority =1, description = "Execution For Apply leave by Employee successfully Completed")
	public void timeOffApplybyEE(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			String userName=map.get("EEEmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				String date=ApplicationCommonFunction.getCurrentSystemDate();
				page.applyLeaveByEmployee("Paid Sick",date);
			    
			}catch(Exception e) {
				getScreenshot("timeOffApplybyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by Reporting Manager on EE Portal ", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Deny leave Completed")
	public void denyLeavebyER(String Environment) throws InterruptedException   {
		createNode("denyLeavebyER");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EREmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				String firstdate=ApplicationCommonFunction.getCurrentSystemDate();
				page.LeaveDenyByER("Aldrich",firstdate);
			    
			}catch(Exception e) {
				getScreenshot("denyLeavebyER");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to deny leave by ER ", ExtentColor.RED));

			}
		}
	
	
	

	@Parameters("Environment")
	@Test(priority =3, description = "Execution For Apply leave by Employee successfully Completed")
	public void timeOffApplybyEEForApprove(String Environment) throws InterruptedException   {
		createNode("timeOffApplybyEEForApprove");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			String userName=map.get("EEEmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				String date=function.cuurrentDatePlusOneDays();
				page.applyLeaveByEmployee("Paid Sick",date);
			    
			}catch(Exception e) {
				getScreenshot("timeOffApplybyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by Reporting Manager on EE Portal ", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Deny leave Completed")
	public void approveLeavebyER(String Environment) throws InterruptedException   {
		createNode("approveLeavebyER");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EREmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				String date=function.cuurrentDatePlusOneDays();
				page.leaveApproveByER("Aldrich",date);
			    
			}catch(Exception e) {
				getScreenshot("approveLeavebyER");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Approve leave by ER ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =5, description = "Execution For Apply leave by Employee successfully Completed")
	public void timeOffApplyCancelbyEE(String Environment) throws InterruptedException   {
		createNode("timeOffApplyCancelbyEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			String userName=map.get("EEEmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				String date=function.cuurrentDatePlusthreeDays();
				page.applyLeaveByEmployee("Paid Sick",date);
			    
			}catch(Exception e) {
				getScreenshot("timeOffApplybyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Apply leave by Employee and Approve by Reporting Manager on EE Portal ", ExtentColor.RED));

			}
		}
	
	

	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Deny leave Completed")
	public void cancelLeavebyEE(String Environment) throws InterruptedException   {
		createNode("cancelLeavebyEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GetTimeOffRequest","GETSC1");

			eepage.openemployeeLoginPage(Environment);
			String userName=map.get("EEEmail").get(1);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		APITimeOffPage page = PageFactory.initElements(driver, APITimeOffPage.class);

			try {
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				String date=function.cuurrentDatePlusthreeDays();
				page.LeaveCancelByEE(date);
			    
			}catch(Exception e) {
				getScreenshot("cancelLeavebyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Cancel leave by EE ", ExtentColor.RED));

			}
		}
	
	

	
}