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
import uzio.phix.pageObjects.CPProductionSanityPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class UATERAndEEAndBRLoginTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login to BR With Valid Existing Credential successfully Completed")
	public void existingbrokerlLogin(String Environment) throws InterruptedException   {
		createNode("existingbrokerlLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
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
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =3 , description = "Execution For Login to ER With Valid Existing Credential successfully Completed")
	public void existingERlLogin(String Environment) throws InterruptedException   {
		createNode("existingERlLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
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
	@Test(priority =4 , description = "Execution For Login to ER With In Valid Credential successfully Completed")
	public void inValidERCredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidERCredentialLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =5 , description = "Execution For Login to EE With Valid Existing Credential successfully Completed")
	public void existingEElLogin(String Environment) throws InterruptedException   {
		createNode("existingEElLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=map.get("Valid_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateUserName(map.get("Exist_EE_UserName").get(0));
			
			    
			}catch(Exception e) {
				getScreenshot("existingEElLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By EE with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login to EE With In Valid Credential successfully Completed")
	public void inValidEECredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidEECredentialLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =7 , description = "Execution For Login BR portal with blank Credential successfully Completed")
	public void blankBRCredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankBRCredentialLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =8 , description = "Execution For Login to  ER With blank Credential successfully Completed")
	public void blankERCredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankERCredentialLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =9 , description = "Execution For Login to EE With Blank Credential successfully Completed")
	public void blankEECredentialLogin(String Environment) throws InterruptedException   {
		createNode("blankEECredentialLogin");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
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
	@Test(priority =10 , description = "Execution For uploading Employer successfully Completed")
	public void brokerUploadEmployer(String Environment) throws InterruptedException   {
		createNode("brokerUploadEmployer");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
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