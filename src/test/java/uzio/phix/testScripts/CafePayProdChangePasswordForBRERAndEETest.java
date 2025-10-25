package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CPProductionSanityPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class CafePayProdChangePasswordForBRERAndEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  Password Change Completed")
	public void changeexistingBRPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingBRPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_BRUserName").get(0);
			String password=map.get("BR_Pasword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeCafepayBRPassword(1,password,"CafePayProdLoginSanity","LoginData");
			   
			}catch(Exception e) {
				getScreenshot("changeexistingBRPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  Password Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Existing  New User(BR) and logged In with Changed Password and Logout successfully Completed")
	public void loggedInexistingBRWithChangePassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingBRWithChangePassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			String userName=changemap.get("Change_BRUserName").get(0);
			String password=map.get("BR_Pasword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Change_BRName").get(0));
			 
			}catch(Exception e) {
				getScreenshot("loggedInexistingBRWithChangePassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(BR) and logged In with Changed Password and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Existing  New User ER  Password Change Completed")
	public void changeexistingERPassword(String Environment) throws InterruptedException   {
		createNode("changexistingERPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_ERUserName").get(0);
			String password=map.get("ER_Pasword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeCafePayERPassword(3,password,"CafePayProdLoginSanity","LoginData");
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingERPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  Password Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Existing  New User(ER) and logged In with Changed Password and Logout successfully Completed")
	public void loggedInexistingERWithChangePassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingERWithChangePassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			String userName=changemap.get("Change_ERUserName").get(0);
			String password=map.get("ER_Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(map.get("Change_ERName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingERWithChangePassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(ER) and logged In with Changed Password and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  Existing  New User EE  Password Change Completed")
	public void changeexistingEEPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingEEPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_EEUserName").get(0);
			String password=map.get("EEPassword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeCafePayEEPassword(5,password,"CafePayProdLoginSanity","LoginData");
			
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  Password Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Existing  New User(EE) and logged In with Changed Password and Logout successfully Completed")
	public void loggedInexistingEEWithChangePassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingEEWithChangePassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			String userName=changemap.get("Change_EEUserName").get(0);
			String password=map.get("EEPassword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Change_EEName").get(0));
			
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingEEWithChangePassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed Password and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}