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
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class CPProductionChangePasswordForBRERAndEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  Password Change Completed")
	public void changeexistingBRPassword(String Environment) throws InterruptedException   {
		createNode("changeexistingBRPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeBRPassword(1,password);
			   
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
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exit_BR_UserName").get(0));
			 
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
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeERPassword(3,password);
			
			    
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
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(map.get("Exist_ER_UserName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("loggedInexistingERWithChangePassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(ER) and logged In with Changed Password and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For  Existing  New User EE  Password Change Completed")
	public void changenewEEPassword(String Environment) throws InterruptedException   {
		createNode("changenewEEPassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeEEPassword(5,password);
			
			
			    
			}catch(Exception e) {
				getScreenshot("changenewEEPassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  Password Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For Existing  New User(EE) and logged In with Changed Password and Logout successfully Completed")
	public void loggedInnewEEWithChangePassword(String Environment) throws InterruptedException   {
		createNode("loggedInnewEEWithChangePassword");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("New_EE_UserName").get(0));
			
			ApplicationCommonFunction.copyFile(Environment, "CPProductionSanity.xlsx", "ProdLoginData.xlsx");

			}catch(Exception e) {
				getScreenshot("loggedInnewEEWithChangePassword");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  For Existing  New User(EE) and logged In with Changed Password and Logout ", ExtentColor.RED));

				
			}
		}
	
	
	


}