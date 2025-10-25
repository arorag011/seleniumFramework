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


public class CafePayProdCleanupUserNameForBRERAndEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Existing  New User BR  UserName Change Completed")
	public void changeexistingBRUserName(String Environment) throws InterruptedException   {
		createNode("changeexistingBRUserName");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_BRUserName").get(0);
			String password=changemap.get("Change_BR_Pasword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeBRUserName(map.get("BRUserName").get(0),password);
			    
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
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_ERUserName").get(0);
			String password=changemap.get("Change_ER_Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeERUserName(map.get("ERUserName").get(0),password);
			    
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
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","LoginData");
			Map<String, List<String>> changemap=ExcelUtils.getMultipleRowsFromExcel("CafePayProdLoginSanity","ChangeUserDetails");

			String userName=changemap.get("Change_EEUserName").get(0);
			String password=changemap.get("Change_EEPassword").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.changeEEUserName(map.get("EEUserName").get(0),password);
			ApplicationCommonFunction.copyFile(Environment, "CafePayProdLoginSanity.xlsx", "CafePayProddata.xlsx");
			    
			}catch(Exception e) {
				getScreenshot("changeexistingEEUserName");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Existing  New User EE  UserName Change ", ExtentColor.RED));

				
			}
		}
	
	

	
	
	
	
}