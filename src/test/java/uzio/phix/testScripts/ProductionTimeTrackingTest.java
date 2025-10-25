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
import uzio.phix.pageObjects.ProductionTimeTrackingPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionTimeTrackingTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Time Tracking Functionality successfully Completed")
	public void timeTrackingByEmployerAdmin(String Environment) throws InterruptedException   {
		createNode("timeTrackingByEmployerAdmin");
		ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
		EmployeeLoginPageObjects erpage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			erpage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeTracking","Employer");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			erpage.employeeOREmployerLoginUsingTestData(userName, password);
			page.addTimeEntry();
			page.modifiedEntry();
			page.deleteTimeEntry();
			page.downloadAndVerifyReport();
			page.approveAllemployeeHours();
			    
			}catch(Exception e) {
				getScreenshot("timeTrackingByEmployerAdmin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Time Off By employer admin ", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Time Tracking Functionality successfully Completed")
	public void approveTimetrackinghours(String Environment) throws InterruptedException   {
		createNode("approveTimetrackinghours");
		ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
		EmployeeLoginPageObjects erpage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			erpage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeTracking","Employer");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			erpage.employeeOREmployerLoginUsingTestData(userName, password);
			
			page.approveHoursAndsyncPayroll();
			    
			}catch(Exception e) {
				getScreenshot("timeTrackingByEmployerAdmin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Time Off By employer admin ", ExtentColor.RED));

			}
		}
		


}