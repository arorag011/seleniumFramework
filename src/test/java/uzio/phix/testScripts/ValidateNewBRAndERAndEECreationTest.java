package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BenefitNewBRAndERAndEELoginPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ValidateNewBRAndERAndEECreationTest extends BaseTestClass {

	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For new Broker Login Completed")
	public void newBrokerLoginTest(String Environment) throws InterruptedException   {
		createNode("newEmployeeCreation");
		
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewBRAndERAndEELoginPage testPage = PageFactory.initElements(driver, BenefitNewBRAndERAndEELoginPage.class);

		
			try {
				
				page.openBrokerLoginPage(Environment);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","BrokerData");
				String userName=map.get("EmailId").get(0);
				String password=map.get("password").get(0);
				page.employeeOREmployerLoginUsingTestData(userName, password);
				testPage.validateLoggedInUser(userName);
			}catch(Exception e) {
				getScreenshot("newEmployeeCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For new Employer Login Completed")
	public void newEmployerLoginTest(String Environment) throws InterruptedException   {
		createNode("newEmployerLoginTest");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewBRAndERAndEELoginPage testPage = PageFactory.initElements(driver, BenefitNewBRAndERAndEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","BrokerData");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			String validateUserDetails="uzio"+map.get("LastName").get(0);

			page.employeeOREmployerLoginUsingTestData(userName, password);
			testPage.validateLoggedInUser(validateUserDetails);
			
		}catch(Exception e) {
				getScreenshot("newEmployerLoginTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Login by employer ", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For new Employee Login Completed")
	public void newEmployeeLoginTest(String Environment) throws InterruptedException   {
		createNode("newEmployeeLoginTest");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewBRAndERAndEELoginPage testPage = PageFactory.initElements(driver, BenefitNewBRAndERAndEELoginPage.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","BrokerData");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			String validateUserDetails="uzio"+map.get("LastName").get(0);
			testPage.validateLoggedInUser(validateUserDetails);
			
		}catch(Exception e) {
				getScreenshot("newEmployeeLoginTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to login by employee", ExtentColor.RED));

			}
		}
		
	
}