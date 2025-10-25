package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.UATLoginSanityPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class UATForgotPasswordTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  ForgotPassword Change Completed")
	public void changeexistingBRForgotPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingBRForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");

		try {
			page.openBrokerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_BR_ID").get(0));
			cppage.loginMailtrapForChangePassword(changemap.get("Change_Exi_BR_ID").get(0), 1);
			
			}catch(Exception e) {
				getScreenshot("changeexistingBRForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Existing  New User(BR) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingBRWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingBRWithChangeForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=changemap.get("Change_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exit_BR_UserName").get(0));
			    
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingBRWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(BR) and logged In with Changed ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Existing  New User ER  by ForgotPassword Change Completed")
	public void changeexistingERForgotPassword(String Environment) throws InterruptedException   {
		createNode("changexistingERForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");


		try {
			page.openemployerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_ER_ID").get(0));
			cppage.loginMailtrapForChangePassword(changemap.get("Change_Exi_ER_ID").get(0), 3);
			
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingERForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Existing  New User(ER) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingERWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingERWithChangeForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");



		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=changemap.get("Change_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(map.get("Exist_ER_UserName").get(0));
			    
			
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingERWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(ER) and logged In with Changed ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  Existing  New User EE  ForgotPassword Change Completed")
	public void changeexistingEEForgotPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingEEForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");



		try {
			page.openemployeeLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_EE_ID").get(0));
			cppage.loginMailtrapForChangePassword(changemap.get("Change_Exi_EE_ID").get(0), 5);
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingEEWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingEEWithChangeForgotPassword");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");



		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exist_EE_UserName").get(0));
			
			    
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingEEWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	

}