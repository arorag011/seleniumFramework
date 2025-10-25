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


public class CPProductionForgotPasswordTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  ForgotPassword Change Completed")
	public void changeexistingBRForgotPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingBRForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

		try {
			page.openBrokerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_BR_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_Exi_BR_ID").get(0), 1);
			
			}catch(Exception e) {
				getScreenshot("changeexistingBRForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Existing  New User(BR) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingBRWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingBRWithChangeForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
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
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openemployerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_ER_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_Exi_ER_ID").get(0), 5);
			
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingERForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Existing  New User(ER) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingERWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingERWithChangeForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");



		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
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
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");



		try {
			page.openemployeeLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_Exi_EE_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_Exi_EE_ID").get(0), 9);
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInexistingEEWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInexistingEEWithChangeForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");



		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exist_EE_UserName").get(0));
			
			    
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingEEWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For  Existing  New User BR  ForgotPassword Change Completed")
	public void changenewBRForgotPassword(String Environment) throws InterruptedException   {
		createNode("changenewBRForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openBrokerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_New_BR_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_New_BR_ID").get(0), 3);
			
			    
			}catch(Exception e) {
				getScreenshot("changenewBRForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Existing  New User(BR) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInnewBRWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInnewBRWithChangeForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_New_BR_ID").get(0);
			String password=map.get("Valid_New_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("New_BR_UserName").get(0));
			
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInnewBRWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(BR) and logged In with Changed ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For  Existing  New User ER  ForgotPassword Change Completed")
	public void changenewERForgotPassword(String Environment) throws InterruptedException   {
		createNode("changenewERForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

		try {
			page.openemployerLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_New_ER_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_New_ER_ID").get(0), 7);
			
			
			    
			}catch(Exception e) {
				getScreenshot("changenewERForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Existing  New User(ER) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInnewERWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInnewERWithChangeForgotPassword");


		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_New_ER_ID").get(0);
			String password=map.get("Valid_New_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(map.get("New_ER_UserName").get(0));
			       
			}catch(Exception e) {
				getScreenshot("loggedInnewERWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(ER) and logged In with Changed by ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For  Existing  New User EE  ForgotPassword Change Completed")
	public void changenewEEForgotPassword(String Environment) throws InterruptedException   {
		createNode("changenewEEForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openemployeeLoginPage(Environment);
			cppage.changeForgotPassword(changemap.get("Change_New_EE_ID").get(0));
			cppage.loginmailinatormailEmailAndChangePassword(changemap.get("Change_New_EE_ID").get(0), 11);
			
			
			    
			}catch(Exception e) {
				getScreenshot("changenewEEForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  ForgotPassword Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout successfully Completed")
	public void loggedInnewEEWithChangeForgotPassword(String Environment) throws InterruptedException   {
		createNode("loggedInnewEEWithChangeForgotPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_New_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("New_EE_UserName").get(0));			
			    
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInnewEEWithChangeForgotPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed by ForgotPassword and Logout ", ExtentColor.RED));

				
			}
		}
	
	


}