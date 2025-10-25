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


public class UATChangedUserNameForBRERAndEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  UserName Change Completed")
	public void changeexistingBRUserName(String Environment) throws InterruptedException   {
		createNode("changeexistingBRUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");

			String userName=map.get("Valid_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeBRUserName(changemap.get("Change_Exi_BR_ID").get(0),password);
			    
			}catch(Exception e) {
				getScreenshot("changeexistingBRUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Existing  New User(BR) and logged In with Changed UserName and Logout successfully Completed")
	public void loggedInexistingBRWithChangeUserName(String Environment) throws InterruptedException   {
		createNode("loggedInexistingBRWithChangeUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");
			String userName=changemap.get("Change_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(changemap.get("Exit_BR_UserName").get(0));
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingBRWithChangeUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(BR) and logged In with Changed UserName and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Existing  New User ER  UserName Change Completed")
	public void changeexistingERUserName(String Environment) throws InterruptedException   {
		createNode("changexistingeERUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");

			String userName=map.get("Valid_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeERUserName(changemap.get("Change_Exi_ER_ID").get(0),password);
			    
			}catch(Exception e) {
				getScreenshot("changeexistingERUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Existing  New User(ER) and logged In with Changed UserName and Logout successfully Completed")
	public void loggedInexistingERWithChangeUserName(String Environment) throws InterruptedException   {
		createNode("loggedInexistingERWithChangeUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");
			String userName=changemap.get("Change_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(changemap.get("Exist_ER_UserName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingERWithChangeUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(ER) and logged In with Changed UserName and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  Existing  New User EE  UserName Change Completed")
	public void changeexistingEEUserName(String Environment) throws InterruptedException   {
		createNode("changeexistingEEUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");

			String userName=map.get("Valid_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeEEUserName(changemap.get("Change_Exi_EE_ID").get(0),password);
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Existing  New User(EE) and logged In with Changed UserName and Logout successfully Completed")
	public void loggedInexistingEEWithChangeUserName(String Environment) throws InterruptedException   {
		createNode("loggedInexistingEEWithChangeUserName");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","ChangeUserDetails");
			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(changemap.get("Exist_EE_UserName").get(0));
			
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingEEWithChangeUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed UserName and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	

}