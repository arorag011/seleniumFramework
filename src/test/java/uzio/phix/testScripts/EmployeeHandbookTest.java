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
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class EmployeeHandbookTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verifying Onboarding document Completed")
	public void onboardingDocumentskverification(String Environment) throws InterruptedException   {
		createNode("onboardingDocumentskverification");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
 			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			
 			page.validateDocumentsLibrary(Environment);
			
			}catch(Exception e) {
				getScreenshot("onboardingDocumentskverification");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verifying employee handbook!", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For register EE  Completed")
	public void registerEE(String Environment) throws InterruptedException   {
		createNode("registerEE");

		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			
			EmployeeHandbookPage page=PageFactory.initElements(driver, EmployeeHandbookPage.class);
 			page.registernewEE(Environment);
			
			}catch(Exception e) {
				getScreenshot("verifySharedDocument");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify shared document!", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Verifying shared document  Completed")
	public void verifySharedDocument(String Environment) throws InterruptedException   {
		createNode("verifySharedDocument");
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
 			page.verifySharedDocumentByEELogin();
			
			}catch(Exception e) {
				getScreenshot("verifySharedDocument");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify shared document!", ExtentColor.RED));

			}
		}
		


	
}