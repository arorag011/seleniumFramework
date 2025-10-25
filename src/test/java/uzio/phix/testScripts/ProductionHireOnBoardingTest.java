package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.HireOnboardingPage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionHireOnBoardingTest extends BaseTestClass {
	

	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("BrokerNewErCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			int number=function.generateRandomNumber();
			page.newEmployerCreation("CA State ER","EmployerCreationData_Part4",number,"LoginData",0);


		}catch(Exception e) {
			getScreenshot("ERCreationByBrokerLogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Register New Employer on Harakiri Portal Completed")
	public void registerNewEmployerCreation(String Environment) throws InterruptedException   {
		createNode("registerNewEmployerCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding", "LoginData");
			page.loginmailinatorEmailandcheckLinks(map.get("ER_Email").get(0).trim());
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			ProposalNewERAndEECreationPage proposalpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			proposalpage.setUpER();

		}catch(Exception e) {
			getScreenshot("HireonBoarding");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	
	@Parameters("Environment")
	@Test(priority =3 ,description = "Execution For Adding Employee For CA State Completed")
	public void addEmployeeByManually(String Environment) throws InterruptedException   {
		createNode("addEmployeeByManually");

		ProposalNewERAndEECreationPage proposalpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			String childcompany=map.get("ER_Email").get(0).replace("employer", "").replace("@mailinator.com", "");
			proposalpage.impersonateEmployeePage(childcompany);

			AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
			proposalpage.addEEByCensus();
			page.uploadcensusForEE("ProposalProductionEEECensus.xlsm");
			proposalpage.sendRegistrationForEE();

		}catch(Exception e) {
			getScreenshot("addEmployeeByManually");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create employee Manually", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Hire Onboarding Completed")
	public void hireonboardingCase(String Environment)   {
		createNode("hireonboardingCase");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");

		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.setupHireOnboarding(Environment);
 			Map<String, List<String>> mapLatest=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
 			page.acceptAndRejectOfferviaMailinator(mapLatest.get("EE_Email").get(0), 1);
 			page.declineOfferOnProd();
			
			}catch(Exception e) {
				getScreenshot("hireonboardingCase");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Complete Hire Onboarding!", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Validating Rejected the offer  Completed")
	public void validateRejectedOffer(String Environment) throws InterruptedException   {
		createNode("validateRejectedOffer");
		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.rejectedOfferValidation();
 			
			
			}catch(Exception e) {
				getScreenshot("validateRejectedOffer");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate The offer!", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Resend Offer And Accept the offer  Completed")
	public void resendAndAcceptOffer(String Environment) throws InterruptedException   {
		createNode("resendAndAcceptOffer");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");

		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.ressendOffer();
 			Map<String, List<String>> mapLatest=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");

 			page.acceptAndRejectOfferviaMailinator(mapLatest.get("EE_Email").get(0), 1);
 			page.acceptOfferOnProd();
			
			}catch(Exception e) {
				getScreenshot("resendAndAcceptOffer");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable Resend Offer And Accept the offer!", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Validating Accpted the offer  Completed")
	public void validateAcceptedOffer(String Environment) throws InterruptedException   {
		createNode("validateAcceptedOffer");
		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.acceptedOfferValidation();
 			
			
			}catch(Exception e) {
				getScreenshot("validateAcceptedOffer");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate The offer!", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Set up Self Onboarding  Completed")
	public void setupSelfOnBoardingTestCase(String Environment) throws InterruptedException   {
		createNode("setupSelfOnBoarding");
		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.setupselfonBoarding();
 			
			
			}catch(Exception e) {
				getScreenshot("setupSelfOnBoarding");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to setup Self OnBoarding!", ExtentColor.RED));

			}
		}


	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Onboarding EE Completed")
	public void OnBoardingEE(String Environment) throws InterruptedException   {
		createNode("OnBoardingEE");
		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			Map<String, List<String>> mapLatest=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");


 			page.selfonboardingByEmailonProd(mapLatest.get("EE_Email").get(0));
 			
			
			}catch(Exception e) {
				getScreenshot("OnBoardingEE");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to  OnBoarding EE!", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =10 , enabled = false,description = "Execution For Accepting documents Onboarding EE Completed")
	public void acceptingonBoardedEEDocuments(String Environment) throws InterruptedException   {
		createNode("acceptingonBoardedEEDocuments");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		HireOnboardingPage hpage=PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionHireOnBoarding","LoginData");
			String userName=map.get("EE_Email").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			
 			
 			hpage.acceptOnBoardedEEDocuments();
 			
			
			}catch(Exception e) {
				getScreenshot("acceptingonBoardedEEDocuments");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to  Accepting documents Onboarding  EE!", ExtentColor.RED));

			}
		}
		
	
}