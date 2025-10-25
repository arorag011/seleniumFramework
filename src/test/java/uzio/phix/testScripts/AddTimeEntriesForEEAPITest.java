package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddTimeEntriesAPIPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class AddTimeEntriesForEEAPITest extends BaseTestClass {
	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Validating API time Entry  sucessfully Completed")
	public void validateAPITimeEntry(String Environment) throws InterruptedException   {
		createNode("validateAPITimeEntry");
		
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc1");
			String userName=map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		AddTimeEntriesAPIPage page = PageFactory.initElements(driver, AddTimeEntriesAPIPage.class);


				try {
					page.clickonTimeTracking();
					page.biweeklyDataValidation();
					page.monthlyDataValidation();
					page.weeklyDataValidation();
				   
				
			   				
			}catch(Exception e) {
				getScreenshot("addTimeEntry");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add time entry!! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	
	
	
	
	

	
	
	

}