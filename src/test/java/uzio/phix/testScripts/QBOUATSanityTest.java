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
import uzio.phix.pageObjects.QBOFunctionalityPage;
import uzio.phix.pageObjects.QBOUATSanityPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class QBOUATSanityTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(enabled = false)
	public void test() throws InterruptedException
	{
		createNode("qboCompany1ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

		qbopage.validateOTPofIntuit();
	}

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify QBO Connection With Basic Settings and settings and Mapping page and data for same Completed")
	public void qboBasicSettingsValidationTest(String Environment) throws InterruptedException   {
		createNode("qboBasicSettingsValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		QBOUATSanityPage qbosanitypage = PageFactory.initElements(driver, QBOUATSanityPage.class);

		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","LoginData");

			String userName=map.get("Employer_Company_1").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			qbopage.clickOnQBOLink();
			Thread.sleep(7000);
			qbopage.disconnectCompany();
			qbopage.connectQBO(Environment);
			
			qbopage.selectCompany("Automation_Basic");
			qbosanitypage.validateComany1MappingData();
			qbosanitypage.runSpecialPayroll();
			qbosanitypage.validateSyncingQBO();
			qbosanitypage.basicCompanyJournalEntryValidation();
			
		}catch(Exception e) {
			getScreenshot("qboBasicSettingsValidationTest");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify QBO Connection With Basic Settings and settings and Mapping page and data for same", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Verify QBO Connection With Advanced Settings & settings and Mapping page and data for same  Completed")
	public void qboadvancedSettingsValidationTest(String Environment) throws InterruptedException   {
		createNode("qboadvancedSettingsValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		QBOUATSanityPage qbosanitypage = PageFactory.initElements(driver, QBOUATSanityPage.class);

		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","LoginData");

			String userName=map.get("Employer_Company_2").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			qbopage.clickOnQBOLink();
			qbopage.disconnectCompany();
			qbopage.connectQBO(Environment);
			qbopage.selectCompany("Automation_Advanced");
			qbosanitypage.validateComany2MappingData();
			qbosanitypage.runSpecialPayroll();
			qbosanitypage.clickonSyncQBO();
			qbosanitypage.validateSyncingQBO();
			qbosanitypage.advancedCompanyJournalEntryValidation();
		}catch(Exception e) {
			getScreenshot("qboadvancedSettingsValidationTest");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify QBO Connection With Advanced Settings & settings and Mapping page and data for same", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Verify QBO Connection With Basic Settings For Contractor & settings and Mapping page and data for same Completed")
	public void qbobasicwithcontractorSettingsValidationTest(String Environment) throws InterruptedException   {
		createNode("qbobasicwithcontractorSettingsValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

		try {
			EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","LoginData");
			QBOUATSanityPage qbosanitypage = PageFactory.initElements(driver, QBOUATSanityPage.class);

			String userName=map.get("Employer_Company_1").get(0);
			String password=map.get("Password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			qbopage.clickOnQBOLink();
			qbopage.disconnectCompany();
			qbopage.connectQBO(Environment);
			qbopage.selectCompany("Automation_Basic");
			qbosanitypage.runManageContractorPay();
			qbosanitypage.checkBasicContractorJoournalEntry();
			
		}catch(Exception e) {
			getScreenshot("qbobasicwithcontractorSettingsValidationTest");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify QBO Connection With Basic Settings For Contractor & settings and Mapping page and data for same", ExtentColor.RED));

		}
	}


}