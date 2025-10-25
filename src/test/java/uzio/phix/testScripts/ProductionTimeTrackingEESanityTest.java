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
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionTimeTrackingEESanityTest extends BaseTestClass {





	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For clockin via EE Login also clockin clockout Data Validation Completed")
	public void clockinClockoutFromEE(String Environment) throws InterruptedException   {
		createNode("clockinClockoutFromEE");

		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeTracking","Employer");
			String userName=map.get("EEEmail").get(0);
			String password=map.get("password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employee cannot login", ExtentColor.RED));
			return;
		}
		CRMProjectAndJobPage page = PageFactory.initElements(driver, CRMProjectAndJobPage.class);

		try {
			
			page.clockinAndClockoutfromEEProd();
			page.addtimeentryfromEEProd();
			page.addentryByTimeshet();

		}catch(Exception e) {
			getScreenshot("clockinClockoutFromEE");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to For clockin via EE impersonation and Data of Project and Job also clockin clockout Data Validation  ", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =2 ,description = "Execution For Adding time entry and Time Off Completed")
	public void addTimeentryAndTimeOff(String Environment) throws InterruptedException   {
		createNode("addTimeentryAndTimeOff");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeTracking","Employer");

		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		CRMProjectAndJobPage prodpage=PageFactory.initElements(driver, CRMProjectAndJobPage.class);

		try {
			prodpage.moveToTimeTrackingPage("Adam");
			prodpage.addTimeOffwithTimeEntryForProd();

		}catch(Exception e) {
			getScreenshot("addTimeentryAndTimeOff");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to add Time Entry And Time Off by ER ", ExtentColor.RED));

		}
	}


	
	
}