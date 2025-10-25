package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeHandbookPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.HireOnboardingPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class HireOnBoardingTemplateValidationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating Agrrement Letter,Employee Handbook and Custom Document Completed")
	public void allTemplatecreation(String Environment) throws InterruptedException   {
		createNode("allTemplatecreation");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
 			page.setupHireOnboardingDocument(Environment);
 			
			
			}catch(Exception e) {
				getScreenshot("allTemplatecreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create Agrrement Letter,Employee Handbook and Custom Document!", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Sharing  Agrrement Letter Completed")
	public void shareAgrrementLetter(String Environment) throws InterruptedException   {
		createNode("shareAgrrementLetter");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.shareAgreementLetter();
			
			}catch(Exception e) {
				getScreenshot("shareAgrrementLetter");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sharing  Agrrement Letter!", ExtentColor.RED));

			}
		}

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Verifying  Agrrement Letter  Completed")
	public void verifysharedAgrrementLetter(String Environment) throws InterruptedException   {
		createNode("verifysharedAgrrementLetter");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String password="Testing@123";
			
			eepage.employeeOREmployerLoginUsingTestData(eename,password);
			
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.agreementLetterSignIn();
			
			}catch(Exception e) {
				getScreenshot("verifysharedAgrrementLetter");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify   Agrrement Letter!", ExtentColor.RED));

			}
		}
		

	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Sharing  Employee handbook  Completed")
	public void shareemployeehandbook(String Environment) throws InterruptedException   {
		createNode("shareemployeehandbook");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			
			page.shareemployeehandbook();
			}catch(Exception e) {
				getScreenshot("shareemployeehandbook");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sharing  Employee Handbook!", ExtentColor.RED));

			}
		}

	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Verifying  Employee Handbook Completed")
	public void verifysharedemployeehandbook(String Environment) throws InterruptedException   {
		createNode("verifysharedemployeehandbook");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployeeLoginPage(Environment);
			String password="Testing@123";
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			eepage.employeeOREmployerLoginUsingTestData(eename,password);
			
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.employeehandbookValidation();
			
			}catch(Exception e) {
				getScreenshot("verifysharedemployeehandbook");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify Employee Handbook!", ExtentColor.RED));

			}
		}

	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Sharing  Custom Document Using Upload Only  Completed")
	public void sharecustomDocumentUploadOnly(String Environment) throws InterruptedException   {
		createNode("sharecustomDocumentUploadOnly");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.shareAssignDocuments();
			
			}catch(Exception e) {
				getScreenshot("sharecustomDocumentUploadOnly");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sharing  Custom Document Upload only!", ExtentColor.RED));

			}
		}

	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Verifying  Custom document using upload only Completed")
	public void verifysharedCustomDocumentUploadOnly(String Environment) throws InterruptedException   {
		createNode("verifysharedCustomDocumentUploadOnly");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployeeLoginPage(Environment);
			String password="Testing@123";
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			eepage.employeeOREmployerLoginUsingTestData(eename,password);
			
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.customDocumentUploadOnlySignIn();
			
			}catch(Exception e) {
				getScreenshot("verifysharedCustomDocumentUploadOnly");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify Custom document using upload only!", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Sharing  Custom Document Using Upload Only  Completed")
	public void sharecustomDocumentconfigandUploadOnly(String Environment) throws InterruptedException   {
		createNode("sharecustomDocumentUploadOnly");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.shareAssigncustomDocuments();
			
			}catch(Exception e) {
				getScreenshot("sharecustomDocumentUploadOnly");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sharing  Custom Document Upload only!", ExtentColor.RED));

			}
		}

	
	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Verifying Custom Document using upload and config only Completed")
	public void verifysharecustomDocumentusingUploadandConfig(String Environment) throws InterruptedException   {
		createNode("verifysharecustomDocumentusingUploadandConfig");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployeeLoginPage(Environment);
			String password="Testing@123";
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			eepage.employeeOREmployerLoginUsingTestData(eename,password);
			
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.customDocumentUploadAndCOnfigSignIn();
			
			}catch(Exception e) {
				getScreenshot("verifysharecustomDocumentusingUploadandConfig");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify Custom Document using upload and config only!", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Validating Signed Document By ER Login Completed")
	public void verifySignedDocumentByERLogin(String Environment) throws InterruptedException   {
		createNode("verifySignedDocumentByERLogin");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.validateDocumentsByEmployerLoginAFterSignIn();
 			
			
			}catch(Exception e) {
				getScreenshot("verifySignedDocumentByERLogin");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Validate Signed Document By ER Login", ExtentColor.RED));

			}
		}
		
	
	
}