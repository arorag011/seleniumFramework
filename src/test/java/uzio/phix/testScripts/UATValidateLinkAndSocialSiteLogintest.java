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


public class UATValidateLinkAndSocialSiteLogintest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Validate Links - Help/Terms of Use/Privacy link And validating Links on MarkingWrapper section And Support button And Forgot Password link on BR Completed")
	public void validateLinksForBRPortal(String Environment) throws InterruptedException   {
		createNode("validateLinksForBRPortal");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openBrokerLoginPage(Environment);
			cppage.validateForgotpasswordLinkBRPortal();
			cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=map.get("Valid_Exi_BR_ID").get(0);
			String password=map.get("Valid_Exi_BR_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateSupportButton();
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
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployerLoginPage(Environment);
			cppage.validateForgotpasswordLink();
			cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=map.get("Valid_Exi_ER_ID").get(0);
			String password=map.get("Valid_Exi_ER_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.validateSupportButton();
			cppage.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForER();

		}catch(Exception e) {
			getScreenshot("validateLinksForERPortal");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Links - Help/Terms of Use/Privacy  link  on ER ", ExtentColor.RED));


		}
	}



	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Validate Links - Help/Terms of Use/Privacy  validating Links on MarkingWrapper section And Support button And Forgot Password link   on EE Completed")
	public void validateLinksForEEPortal(String Environment) throws InterruptedException   {
		createNode("validateLinksForEEPortal");

		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			page.openemployeeLoginPage(Environment);
			cppage.validateForgotpasswordLink();
			cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
			String userName=map.get("Valid_Exi_EE_ID").get(0);
			String password=map.get("Valid_Exi_EE_password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			cppage.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForEE();

		}catch(Exception e) {
			getScreenshot("validateLinksForEEPortal");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Links - Help/Terms of Use/Privacy link  on EE ", ExtentColor.RED));


		}
	}


/*

	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For  SignIn Through LinkedIn on BR portal Completed")
	public void loginLinkedPortalByBR(String Environment) throws InterruptedException   {
		createNode("loginLinkedPortalByBR");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {
			page.openBrokerLoginPage(Environment);
			String username=map.get("Linkedin_BR").get(0);
			String password=map.get("Linkedin_BR_Password").get(0);
			String userdetails=map.get("LinkdinBRUserName").get(0);
			cppage.linkedinSignInByPortal(username,password);
			//cppage.getOTP(username, password);
			cppage.validateUserName(userdetails);
		//	cppage.validateUserName(map.get("LinkdinUserName").get(0));

		}catch(Exception e) {
			getScreenshot("loginLinkedPortalByBR");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn Through LinkedIn on BR portal ", ExtentColor.RED));


		}
	}







	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  SignIn through Google on BR portal Completed")
	public void loginGooglePortalByBR(String Environment) throws InterruptedException   {
		createNode("loginGooglePortalByBR");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {

			page.openBrokerLoginPage(Environment);
			String username=map.get("Google_BR").get(0);
			String password=map.get("Google_BR_Password").get(0);
			String userdetails=map.get("GoogleBRUserName").get(0);
			cppage.googleSignInByPortal(username, password);
			cppage.validateUserName(userdetails);


		}catch(Exception e) {
			getScreenshot("loginGooglePortalByBR");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn through Google on BR portal ", ExtentColor.RED));


		}
	}
















	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For  Validate MicroSoftLogin  on BR Completed")
	public void validateMicroSoftLoginBRPortal(String Environment) throws InterruptedException   {
		createNode("validateMicroSoftLoginBRPortal");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
		String username=map.get("Microsoft_BR").get(0);
		String password=map.get("Microsoft_BR_Password").get(0);
		String userdetails=map.get("MicrosoftBRUserName").get(0);

		try {
			page.openBrokerLoginPage(Environment);
			cppage.microsoftLogin(username, password,userdetails);
			cppage.validateUserName(userdetails);
		}catch(Exception e) {
			getScreenshot("validateMicroSoftLoginBRPortal");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Execution For  Validate MicroSoftLogin  on BR Completed ", ExtentColor.RED));


		}
	}



	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For  SignIn Through LinkedIn on ER portal Completed")
	public void loginLinkedPortalByER(String Environment) throws InterruptedException   {
		createNode("loginLinkedPortalByER");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {
			page.openemployerLoginPage(Environment);
			String username=map.get("Linkedin_ER").get(0);
			String password=map.get("Linkedin_ER_Password").get(0);
			String userdetails=map.get("LinkdinERUserName").get(0);
			cppage.linkedinSignInByPortal(username,password);
			cppage.validateERUserName(userdetails);

		}catch(Exception e) {
			getScreenshot("loginLinkedPortalByER");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn Through LinkedIn on ER portal ", ExtentColor.RED));


		}
	}







	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For  SignIn through Google on ER portal Completed")
	public void loginGooglePortalByER(String Environment) throws InterruptedException   {
		createNode("loginGooglePortalByER");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {

			page.openemployerLoginPage(Environment);
			String username=map.get("Google_ER").get(0);
			String password=map.get("Google_ER_Password").get(0);
			String userdetails=map.get("GoogleERUserName").get(0);
			cppage.googleSignInByPortal(username, password);
			cppage.validateERUserName(userdetails);


		}catch(Exception e) {
			getScreenshot("loginGooglePortalByER");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn through Google on ER portal ", ExtentColor.RED));


		}
	}














	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For  Validate MicroSoftLogin  on ER Completed")
	public void validateMicrosoftLoginERPortal(String Environment) throws InterruptedException   {
		createNode("validateMicrosoftLoginERPortal");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
		String username=map.get("Microsoft_ER").get(0);
		String password=map.get("Microsoft_ER_Password").get(0);
		String userdetails=map.get("MicrosoftERUserName").get(0);

		try {
			page.openemployerLoginPage(Environment);
			cppage.microsoftLogin(username, password,userdetails);
			cppage.validateERUserName(userdetails);

		}catch(Exception e) {
			getScreenshot("validateMicrosoftLoginERPortal");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Validate Validate MicroSoftLogin  on ER ", ExtentColor.RED));


		}
	}


	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For  SignIn Through LinkedIn on EE portal Completed")
	public void loginLinkedPortalByEE(String Environment) throws InterruptedException   {
		createNode("loginLinkedPortalByEE");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {
			page.openemployeeLoginPage(Environment);
			String username=map.get("Linkedin_EE").get(0);
			String password=map.get("Linkedin_EE_Password").get(0);
			String userdetails=map.get("LinkdinEEUserName").get(0);
			cppage.linkedinSignInByPortal(username,password);
			cppage.validateUserName(userdetails);

		}catch(Exception e) {
			getScreenshot("loginLinkedPortalByEE");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn Through LinkedIn on BR portal ", ExtentColor.RED));


		}
	}







	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For  SignIn through Google on EE portal Completed")
	public void loginGooglePortalByEE(String Environment) throws InterruptedException   {
		createNode("loginGooglePortalByEE");
		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");


		try {

			page.openemployeeLoginPage(Environment);
			String username=map.get("Google_EE").get(0);
			String password=map.get("Google_EE_Password").get(0);
			String userdetails=map.get("GoogleEEUserName").get(0);
			cppage.googleSignInByPortal(username, password);
			cppage.validateUserName(userdetails);


		}catch(Exception e) {
			getScreenshot("loginGooglePortalByEE");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to SignIn through Google on EE portal ", ExtentColor.RED));


		}
	}




	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For  Validate MicroSoftLogin  on EE Completed")
	public void validateMicrosoftLoginEEPortal(String Environment) throws InterruptedException   {
		createNode("validateMicrosoftLoginEEPortal");

		UATLoginSanityPage cppage = PageFactory.initElements(driver, UATLoginSanityPage.class);
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("UATLoginSanity","LoginData");
		String username=map.get("Microsoft_EE").get(0);
		String password=map.get("Microsoft_EE_Password").get(0);
		String userdetails=map.get("MicrosoftEEUserName").get(0);
		try {
			page.openemployeeLoginPage(Environment);
			cppage.microsoftLogin(username, password,userdetails);
			cppage.validateUserName(userdetails);
		}catch(Exception e) {
			getScreenshot("validateMicrosoftLoginEEPortal");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Execution For  Validate MicroSoftLogin  on EE Completed ", ExtentColor.RED));


		}
	}

*/







}