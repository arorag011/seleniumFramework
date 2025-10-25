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
import uzio.phix.pageObjects.ProductionTaskLibraryPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionTaskLibraryTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Task Libarary and Creation Onboarding offboarding and Ongoing Task Completed")
	public void createTask(String Environment) throws InterruptedException   {
		createNode("createTask");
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
		ProductionTaskLibraryPage page = PageFactory.initElements(driver, ProductionTaskLibraryPage.class);


		try {

			page.reachTaskLibrary();
			page.createOnGoingTask();	
			page.createOnBoardingTask();
			page.createOffBoardingTask();
		}catch(Exception e) {
			getScreenshot("createTask");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create Task ", ExtentColor.RED));

		}
	}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Assigning  Onboarding offboarding Task to EE Completed")
	public void assignTaskToEE(String Environment) throws InterruptedException   {
		createNode("assignTaskToEE");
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
		ProductionTaskLibraryPage page = PageFactory.initElements(driver, ProductionTaskLibraryPage.class);


		try {

			page.assignOnBaordingAndOffBoadingTask();
		}catch(Exception e) {
			getScreenshot("assignTaskToEE");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Assign Task ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Complete Task From EE Portal successfully Completed")
	public void completeTaskbyEE(String Environment) throws InterruptedException   {
		createNode("completeTaskbyEE");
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
		ProductionTaskLibraryPage page = PageFactory.initElements(driver, ProductionTaskLibraryPage.class);

			try {
				page.uploaddoumentAndCompleteFile();
			    
			}catch(Exception e) {
				getScreenshot("completeTaskbyEE");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Complete Task From EE Portal ", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Validaing Task Libarary After Completing Task from One EE Completed")
	public void validateTaskAfterEECompletion(String Environment) throws InterruptedException   {
		createNode("validateTaskAfterEECompletion");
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
		ProductionTaskLibraryPage page = PageFactory.initElements(driver, ProductionTaskLibraryPage.class);


		try {

			page.reachEmployeeTask();
			page.validateAssignedTask();
		}catch(Exception e) {
			getScreenshot("validateTaskAfterEECompletion");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Complete Task ", ExtentColor.RED));

		}
	}
	
}