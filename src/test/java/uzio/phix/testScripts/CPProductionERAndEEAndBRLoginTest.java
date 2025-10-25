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


public class CPProductionERAndEEAndBRLoginTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login to BR With Valid Existing Credential successfully Completed")
	public void existingbrokerlLogin(String Environment) throws InterruptedException   {
		createNode("existingbrokerlLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exit_BR_UserName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("existingbrokerlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By BR with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Login to BR With In Valid Credential successfully Completed")
	public void inValidBrokerCredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidBrokerCredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			String userName="abcd123@harakirimail.com";
			String password="Q123@345";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateInvalidCredentialloggedInUser();
			    
			}catch(Exception e) {
				getScreenshot("inValidBrokerCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login By BR with In Valid credential ", ExtentColor.RED));

				
			}
		}
		
	
	
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Login to ER With Valid Existing Credential successfully Completed")
	public void existingERlLogin(String Environment) throws InterruptedException   {
		createNode("existingERlLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateERUserName(map.get("Exist_ER_UserName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("existingERlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By ER with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login to ER With In Valid Credential successfully Completed")
	public void inValidERCredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidERCredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			String userName="adam9156@harakirimail.com";
			String password="Q123@345";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateInvalidCredentialloggedInUser();
			    
			    
			}catch(Exception e) {
				getScreenshot("inValidERCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login By ER with In Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	

	
	
	
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Login to EE With Valid New Credential successfully Completed")
	public void newEEValidCredentialLogin(String Environment) throws InterruptedException   {
		createNode("newEEValidCredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_New_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("New_EE_UserName").get(0));			
			    
			}catch(Exception e) {
				getScreenshot("newEEValidCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By EE with New Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Login to EE With In Valid Credential successfully Completed")
	public void inValidEECredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidEECredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			String userName="adamEE@harakirimail.com";
			String password="Q123@345";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateInvalidCredentialloggedInUser();
			    
			}catch(Exception e) {
				getScreenshot("inValidEECredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login By EE with In Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Login BR portal with blank Credential successfully Completed")
	public void blankBRCredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankBRCredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			String userName="";
			String password="";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateloggedInUserWithoutCredential();
			
			    
			}catch(Exception e) {
				getScreenshot("blankBRCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login with blank BR credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Login to  ER With blank Credential successfully Completed")
	public void blankERCredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankERCredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			String userName="";
			String password="";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateloggedInUserWithoutCredential();
			    
			}catch(Exception e) {
				getScreenshot("blankERCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login with blank ER credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For Login to EE With Blank Credential successfully Completed")
	public void blankEECredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankEECredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			String userName="";
			String password="";
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateloggedInUserWithoutCredential();
			    
			}catch(Exception e) {
				getScreenshot("blankEECredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login with blank EE credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =14 , description = "Execution For uploading Employer successfully Completed")
	public void brokerUploadEmployer(String Environment) throws InterruptedException   {
		createNode("brokerUploadEmployer");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.uploadERFromBroker("Employer_Upload_Census.xlsm");
			    
			}catch(Exception e) {
				getScreenshot("brokerUploadEmployer");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to upload Employer from broker portal ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	


}