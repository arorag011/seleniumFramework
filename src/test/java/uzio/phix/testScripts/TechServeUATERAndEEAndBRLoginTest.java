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
import uzio.phix.pageObjects.WhiteLabelCommonEREEAndBRLoginPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class TechServeUATERAndEEAndBRLoginTest extends BaseTestClass {

	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login to BR With Valid Existing Credential successfully Completed")
	public void existingbrokerlLogin(String Environment) throws InterruptedException   {
		createNode("existingbrokerlLogin");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);

		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TechServeUATLoginSanity","LoginData");
			String userName=map.get("BRUserName").get(0);
			String password=map.get("BR_Pasword").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
			cafepay.validateBRHomePageonProd(map.get("BRName").get(0),map.get("header").get(0));
			    
			}catch(Exception e) {
				getScreenshot("existingbrokerlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By BR with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Login to BR With In Valid Credential successfully Completed")
	public void inValidBrokerCredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidBrokerCredentialLogin");

		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);

		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);

		try {
			page.openBrokerLoginPage(Environment);
			String userName="abcd123@harakirimail.com";
			String password="Q123@345";
			cafepay.commonLoginPage(Environment,userName, password);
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
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TechServeUATLoginSanity","LoginData");
			String userName=map.get("ERUserName").get(0);
			String password=map.get("ER_Password").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
			cafepay.validateERHomePageonProd(map.get("header").get(0));
			    
			}catch(Exception e) {
				getScreenshot("existingERlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By ER with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Login to ER With In Valid Credential successfully Completed")
	public void inValidERCredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidERCredentialLogin");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);

		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);

		try {
			page.openemployerLoginPage(Environment);
			String userName="adam9156@harakirimail.com";
			String password="Q123@345";
			cafepay.commonLoginPage(Environment,userName, password);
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
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TechServeUATLoginSanity","LoginData");
			String userName=map.get("EEUserName").get(0);
			String password=map.get("EEPassword").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
			cafepay.validateEEHomePageonProd(map.get("EEName").get(0),map.get("header").get(0));
			
			    
			}catch(Exception e) {
				getScreenshot("existingEElLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By EE with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login to EE With In Valid Credential successfully Completed")
	public void inValidEECredentialLogin(String Environment) throws InterruptedException   {
		createNode("inValidEECredentialLogin");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openemployeeLoginPage(Environment);
			String userName="adamEE@harakirimail.com";
			String password="Q123@345";
			cafepay.commonLoginPage(Environment,userName, password);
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
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openBrokerLoginPage(Environment);
			String userName="";
			String password="";
			cafepay.commonLoginPage(Environment,userName, password);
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
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openemployerLoginPage(Environment);
			String userName="";
			String password="";
			cafepay.commonLoginPage(Environment,userName, password);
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
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openemployeeLoginPage(Environment);
			String userName="";
			String password="";
			cafepay.commonLoginPage(Environment,userName, password);
			cppage.validateloggedInUserWithoutCredential();
			    
			}catch(Exception e) {
				getScreenshot("blankEECredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Able Login with blank EE credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Impersonation From BR Login to ER With Valid Existing Credential successfully Completed")
	public void impersonationERlLogin(String Environment) throws InterruptedException   {
		createNode("impersonationERlLogin");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TechServeUATLoginSanity","LoginData");
			String userName=map.get("BRUserName").get(0);
			String password=map.get("BR_Pasword").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
			cafepay.validateimperdonationERHomePageonProd(map.get("impersonationER").get(0));
			    
			}catch(Exception e) {
				getScreenshot("impersonationERlLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Impersonation Login By ER with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Impersonation From BR Login to ER to EE With Valid Existing Credential successfully Completed")
	public void impesonationEElLogin(String Environment) throws InterruptedException   {
		createNode("impesonationEElLogin");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		WhiteLabelCommonEREEAndBRLoginPage cafepay=PageFactory.initElements(driver, WhiteLabelCommonEREEAndBRLoginPage.class);


		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TechServeUATLoginSanity","LoginData");
			String userName=map.get("BRUserName").get(0);
			String password=map.get("BR_Pasword").get(0);
			cafepay.commonLoginPage(Environment,userName, password);
			cafepay.validateimperdonationERHomePageonProd(map.get("impersonationER").get(0));
			cafepay.validateimperdonationEEHomePageonProd(map.get("impersonationEE").get(0),map.get("impersonationER").get(0));
			    
			}catch(Exception e) {
				getScreenshot("impesonationEElLogin");
				e.printStackTrace();
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Impersonation Login By EE with Existing Valid credential ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	


}