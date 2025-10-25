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
import uzio.phix.utilities.CommonFunctionRestAPI;
import uzio.phix.utilities.ExcelUtils;


public class CPProductionRenamedChangedUserNameForBRERAndEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  UserName Change Completed")
	public void changeexistingBRUserName(String Environment) throws InterruptedException   {
		createNode("changeexistingBRUserName");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeBRUserName(map.get("Valid_Exi_BR_ID").get(0),password);
			    
			}catch(Exception e) {
				getScreenshot("changeexistingBRUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User BR  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For  Existing  New User ER  UserName Change Completed")
	public void changeexistingERUserName(String Environment) throws InterruptedException   {
		createNode("changexistingeERUserName");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeERUserName(map.get("Valid_Exi_ER_ID").get(0),password);
			    
			}catch(Exception e) {
				getScreenshot("changeexistingERUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User ER  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Existing  New User EE  UserName Change Completed")
	public void changeexistingEEUserName(String Environment) throws InterruptedException   {
		createNode("changeexistingEEUserName");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","ChangeUserDetails");

			String userName=changemap.get("Change_Exi_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeEEUserName(map.get("Valid_New_EE_ID").get(0),password);
			
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For  copy backup data Completed")
	public void copyData(String Environment) throws InterruptedException   {
		createNode("copyData");


		try {
			    
			CommonFunctionRestAPI.copyTestDataFile(Environment,"CPProductionSanity.xlsx", "LoginBackupData.xlsx");

			}catch(Exception e) {
				getScreenshot("copyData");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to copy backup data  ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	


}