package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.TaxAndComplianceFormShairingPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class TaxAndComplianceFormShairingTest extends BaseTestClass {





	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For creating Documents And Shairing Form to EE Completed")
	public void createAndshareTaxFormFromERPortal(String Environment) throws InterruptedException   {
		createNode("createAndshareTaxFormFromERPortal");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TaxAndComplianceProdSanity","LoginData");
		String userName=map.get("ER_Email").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			TaxAndComplianceFormShairingPage taxpage = PageFactory.initElements(driver, TaxAndComplianceFormShairingPage.class);
			taxpage.createDocumentsLibrary(Environment);
			taxpage.shareAndAssignAllDocuments();
			taxpage.validateAllAssignedDocuments();
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}


	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Employee to check shairing Form successfully Completed")
	public void validaeTaxAndComplianceFormByEE(String Environment) throws InterruptedException   {
		createNode("validaeTaxAndComplianceFormByEE");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TaxAndComplianceProdSanity","LoginData");
		String userName=map.get("EE1_Email").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			TaxAndComplianceFormShairingPage taxpage = PageFactory.initElements(driver, TaxAndComplianceFormShairingPage.class);
			
			
			taxpage.agreementLetterSignIn();
			taxpage.employeehandbookSignInValidation();
			taxpage.declinecustomDocumentUploadOnlySignIn();
			taxpage.customDocumentUploadAndConfigSignIn();
			taxpage.submitTaxAndComplianceForm();
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}


	}




	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Sign In Documents Form to ER Portal Completed")
	public void signCustomDocumentByERPortal(String Environment) throws InterruptedException   {
		createNode("signCustomDocumentByERPortal");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TaxAndComplianceProdSanity","LoginData");
		String userName=map.get("ER_Email").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			TaxAndComplianceFormShairingPage taxpage = PageFactory.initElements(driver, TaxAndComplianceFormShairingPage.class);
			taxpage.customDocumentUploadAndCOnfigSignInByER();
			taxpage.submitTaxAndComplianceFormByER();
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}


	}
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Employee to check shairing Form successfully Completed")
	public void validaeTaxAndComplianceFormByEE2(String Environment) throws InterruptedException   {
		createNode("validaeTaxAndComplianceFormByEE2");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TaxAndComplianceProdSanity","LoginData");
		String userName=map.get("EE2_Email").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			TaxAndComplianceFormShairingPage taxpage = PageFactory.initElements(driver, TaxAndComplianceFormShairingPage.class);
			taxpage.agreementLetterSignIn();
			taxpage.employeehandbookSignInValidation();
			taxpage.declinecustomDocumentUploadOnlySignIn();
			taxpage.customDocumentUploadAndConfigSignIn();
			taxpage.submitTaxAndComplianceForm();
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}


	}

	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Sign In Documents Form to ER Portal Completed")
	public void signCustomDocument2ByERPortal(String Environment) throws InterruptedException   {
		createNode("signCustomDocument2ByERPortal");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TaxAndComplianceProdSanity","LoginData");
		String userName=map.get("ER_Email").get(0);
		String password=map.get("Password").get(0);
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			TaxAndComplianceFormShairingPage taxpage = PageFactory.initElements(driver, TaxAndComplianceFormShairingPage.class);
			taxpage.customDocument2UploadAndConfigSignInByER();
			taxpage.submitTaxAndComplianceFormByER();
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}


	}
	


}