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


public class CPProductionValidateLinkAndSocialSiteLogintest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Validate Links - Help/Terms of Use/Privacy link And validating Links on MarkingWrapper section And Support button And Forgot Password link on BR Completed")
	public void validateLinksForBRPortal(String Environment) throws InterruptedException   {
		createNode("validateLinksForBRPortal");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			cppage.validateForgotpasswordLink();
			//cppage.validateMarketingLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			//cppage.validateSupportButton();
			cppage.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForBRAndER();
			    
			}catch(Exception e) {
				getScreenshot("validateLinksForBRPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Links - Help/Terms of Use/Privacy  link  on  BR ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For  Validate Links - Help/Terms of Use/Privacy  validating Links on MarkingWrapper section And Support button And Forgot Password link  on ER Completed")
	public void validateLinksForERPortal(String Environment) throws InterruptedException   {
		createNode("validateLinksForERPortal");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			cppage.validateNeedHelpLogginginLink();
			//cppage.validateMarketingLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			//cppage.validateSupportButton();
			cppage.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForBRAndER();
			    
			}catch(Exception e) {
				getScreenshot("validateLinksForERPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Links - Help/Terms of Use/Privacy  link  on ER ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Validate Links - Help/Terms of Use/Privacy  validating Links on MarkingWrapper section And Support button And Forgot Password link   on EE Completed")
	public void validateLinksForEEPortal(String Environment) throws InterruptedException   {
		createNode("validateLinksForEEPortal");

		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			cppage.validateNeedHelpLogginginLink();
			//cppage.validateMarketingLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Valid_New_EE_ID").get(0);
			String password=map.get("Valid_New_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForEE();
			    
			}catch(Exception e) {
				getScreenshot("validateLinksForEEPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Links - Help/Terms of Use/Privacy link  on EE ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For  SignIn Through LinkedIn on BR portal Completed")
	public void loginLinkedPortalByBR(String Environment) throws InterruptedException   {
		createNode("loginLinkedPortalByBR");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");


		try {
			page.openBrokerLoginPage(Environment);
			cppage.linkedinSignInByBRPortal();
			cppage.validateUserName(map.get("LinkdinUserName").get(0));
			    
			}catch(Exception e) {
				getScreenshot("loginLinkedPortalByBR");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn Through LinkedIn on BR portal ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  SignIn through Google on BR portal Completed",enabled = false)
	public void loginGooglePortalByBR(String Environment) throws InterruptedException   {
		createNode("loginGooglePortalByBR");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");


		try {
			
			page.openBrokerLoginPage(Environment);
			cppage.googleSignInByBRPortal();
			cppage.validateUserName(map.get("GoogleUserName").get(0));

			    
			}catch(Exception e) {
				getScreenshot("loginGooglePortalByBR");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn through Google on BR portal ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 ,enabled = false, description = "Execution For  Enterprise login to ER portal Completed")
	public void loginEnterprisePortalByBR(String Environment) throws InterruptedException   {
		createNode("loginEnterprisePortalByBR");

		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
			String userName=map.get("Enterprise_ER").get(0);
			cppage.enterUserNameAndPressTabKey(userName);
			cppage.loginEnterpriseApplication();
			cppage.validateERUserName(map.get("EnterpriseApplication").get(0));

			    
			}catch(Exception e) {
				getScreenshot("loginEnterprisePortalByBR");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Enterprise login to ER portal ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For  Validate MicroSoftLogin  on BR Completed",enabled = false)
	public void validateMicroSoftLoginBRPortal(String Environment) throws InterruptedException   {
		createNode("validateMicroSoftLoginBRPortal");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
		   String username=map.get("BRUserName").get(0);
		   String password=map.get("BRPassword").get(0);

		try {
			page.openBrokerLoginPage(Environment);
			    cppage.microsoftLogin(username, password,"");
			}catch(Exception e) {
				getScreenshot("validateMicroSoftLoginBRPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Execution For  Validate MicroSoftLogin  on BR Completed ", ExtentColor.RED));

				
			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For  Validate MicroSoftLogin  on ER Completed",enabled = false)
	public void validateMicrosoftLoginERPortal(String Environment) throws InterruptedException   {
		createNode("validateMicrosoftLoginERPortal");
		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
   String username=map.get("ERUserName").get(0);
   String password=map.get("ERPassword").get(0);

		try {
			page.openemployerLoginPage(Environment);
			 cppage.microsoftLogin(username, password,"");
			    
			}catch(Exception e) {
				getScreenshot("validateMicrosoftLoginERPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Validate MicroSoftLogin  on ER ", ExtentColor.RED));

				
			}
		}
	
/*	
	
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For  Validate MicroSoftLogin  on EE Completed")
	public void validateMicrosoftLoginEEPortal(String Environment) throws InterruptedException   {
		createNode("validateMicrosoftLoginEEPortal");

		CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");
		   String username=map.get("MicrosoftEEUserName").get(0);
		   String password=map.get("MicrosoftEEPassword").get(0);
		   String userdetails=map.get("EEuserNameData").get(0);
		try {
			page.openemployeeLoginPage(Environment);
			 cppage.microsoftLogin(username, password,userdetails);
			    
			}catch(Exception e) {
				getScreenshot("validateMicrosoftLoginEEPortal");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Execution For  Validate MicroSoftLogin  on EE Completed ", ExtentColor.RED));

				
			}
		}
	
	
	
	
	
	*/
	
	

}