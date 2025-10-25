package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.HireOnboardingPage;
import uzio.phix.utilities.BaseTestClass;


public class HireOnBoardingTest extends BaseTestClass {
	


	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Hire Onboarding Completed")
	public void hireonboardingCase(String Environment) throws InterruptedException   {
		createNode("hireonboardingCase");
		try {
			EmployerLogin(Environment);
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.setupHireOnboarding(Environment);
 			page.checkofferLinkAndDecineOffer(Environment);
			
			}catch(Exception e) {
				getScreenshot("hireonboardingCase");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Complete Hire Onboarding!", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Validating Rejected the offer  Completed")
	public void validateRejectedOffer(String Environment) throws InterruptedException   {
		createNode("validateRejectedOffer");
		try {
			EmployerLogin(Environment);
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
	@Test(priority =3 , description = "Execution For Resend Offer And Accept the offer  Completed")
	public void resendAndAcceptOffer(String Environment) throws InterruptedException   {
		createNode("resendAndAcceptOffer");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.ressendOffer();
 			
 			page.checkofferLinkAndAcceptOffer(Environment);
			
			}catch(Exception e) {
				getScreenshot("resendAndAcceptOffer");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable Resend Offer And Accept the offer!", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Validating Accpted the offer  Completed")
	public void validateAcceptedOffer(String Environment) throws InterruptedException   {
		createNode("validateAcceptedOffer");
		try {
			EmployerLogin(Environment);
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
	@Test(priority =5 , description = "Execution For Set up Self Onboarding  Completed")
	public void setupSelfOnBoardingTestCase(String Environment) throws InterruptedException   {
		createNode("setupSelfOnBoarding");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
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
	@Test(priority =6 , description = "Execution For Onboarding EE Completed")
	public void OnBoardingEE(String Environment) throws InterruptedException   {
		createNode("OnBoardingEE");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			
 			page.selfonboardingByEmail(Environment);
 			
			
			}catch(Exception e) {
				getScreenshot("OnBoardingEE");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to  OnBoarding EE!", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Accepting documents Onboarding EE Completed")
	public void acceptingonBoardedEEDocuments(String Environment) throws InterruptedException   {
		createNode("acceptingonBoardedEEDocuments");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		HireOnboardingPage hpage=PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			page.openemployeeLoginPage(Environment);
			String userName=HireOnboardingPage.eeemail;
			System.out.println("EMail ===========> "+userName);
			String password="Testing@123";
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