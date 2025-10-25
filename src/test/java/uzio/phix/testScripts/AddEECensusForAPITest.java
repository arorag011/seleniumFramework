package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.EditAndDeleteEEForAPIPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class AddEECensusForAPITest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For API Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("addEmployeeByCensusUpload");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GETupdatedEmployees","GETSC1");
			String userName=map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		
			try {
				page.uploadcensusForEE("Employee_Census_API_VA.xlsm");
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("APICensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload  Employee by Census ", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For EDIT Employee For API Census Upload Completed")
	public void editEmployeeData(String Environment) throws InterruptedException   {
		createNode("editEmployeeByCensusUpload");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GETupdatedEmployees","GETSC1");
			String userName=map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EditAndDeleteEEForAPIPage page = PageFactory.initElements(driver, EditAndDeleteEEForAPIPage.class);
		
		try {
			page.editEEDetails();
			
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("APICensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload  Employee by Census ", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Delete Employee For API Census Upload Completed")
	public void deleteEmployeeDetails(String Environment) throws InterruptedException   {
		createNode("deleteEmployeeByCensusUpload");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"GETupdatedEmployees","GETSC1");
			String userName=map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EditAndDeleteEEForAPIPage page = PageFactory.initElements(driver, EditAndDeleteEEForAPIPage.class);
		
			try {
				page.deleteEEDetails();
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("deleteEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload  Employee by Census ", ExtentColor.RED));

			}
		}
		


	
}