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
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class QBOFunctionalityTest extends BaseTestClass {
	
	@Parameters("Environment")
	@Test
	public void test() throws InterruptedException
	{
		createNode("qboCompany1ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

		qbopage.validateOTPofIntuit();
	}

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Journal entry when Basic mapping without tracking is set Completed")
	public void qboCompany1ValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany1ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_1").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.clickOnQBOLink();
					qbopage.connectQBO(Environment);
					qbopage.selectCompany("Automation_Company_1");
			        qbopage.validateComany1MappingData();
			        qbopage.disconnectCompany();
			}catch(Exception e) {
				getScreenshot("qboCompany1ValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Journal entry when Basic mapping without tracking is set", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Verify Journal entry when Basic mapping with tracking is set Completed")
	public void qboCompany2ValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany2ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_2").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.clickOnQBOLink();
					qbopage.connectQBO(Environment);
					qbopage.selectCompany("Automation_Company_2");
			        qbopage.validateComany2MappingData();
			        qbopage.disconnectCompany();
			}catch(Exception e) {
				getScreenshot("qboCompany2ValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Journal entry when Basic mapping with tracking is set", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Verify Journal entry when Advance mapping without tracking is selected and Employee and EMployer taxes are mapped individually Completed")
	public void qboCompany3ValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany2ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_3").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.clickOnQBOLink();
					qbopage.connectQBO(Environment);
					qbopage.selectCompany("Automation_Company_3");
			        qbopage.validateComany3MappingData();
			        qbopage.disconnectCompany();
			}catch(Exception e) {
				getScreenshot("qboCompany3ValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Verify Journal entry when Advance mapping without tracking is selected and Employee and EMployer taxes are mapped individually", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Verify Journal entry when Advance mapping with tracking selected and employee and employer taxes are mapped collectively Completed")
	public void qboCompany4ValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany4ValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_4").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.clickOnQBOLink();
					qbopage.connectQBO(Environment);
					qbopage.selectCompany("Automation_Company_4");
			        qbopage.validateComany4MappingData();
			        qbopage.disconnectCompany();
			}catch(Exception e) {
				getScreenshot("qboCompany3ValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Journal entry when Advance mapping with tracking selected and employee and employer taxes are mapped collectively", ExtentColor.RED));

			}
		}
		


	
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Verify data for Journal entry when Basic mapping without tracking is set")
	public void qboCompany1TestDataValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany1TestDataValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_1").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.approvePayrollForCompanyoneAndTwo();
					qbopage.syncComany1AndValidate();
					qbopage.validateOTPofIntuit();
					qbopage.setupReportForIntuit("Automation_Company_1");
					qbopage.validateCompany1JournalEntry();
					
			}catch(Exception e) {
				getScreenshot("qboCompany1TestDataValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Data for Journal entry when Basic mapping without tracking is set", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Verify data for Journal entry when Basic mapping with tracking is set Completed")
	public void qboCompany2dataValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany2dataValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_2").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.approvePayrollForCompanyoneAndTwo();
					qbopage.syncComany2AndValidate();
					qbopage.validateOTPofIntuit();
					qbopage.setupReportForIntuit("Automation_Company_2");
					qbopage.validateCompany2JournalEntry();
					
			}catch(Exception e) {
				getScreenshot("qboCompany2dataValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify data for Journal entry when Basic mapping with tracking is set", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Verify data for Journal entry when Advance mapping without tracking is selected and Employee and EMployer taxes are mapped individually Completed")
	public void qboCompany3DataValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany3DataValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_3").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.approvePayrollForCompanythreeAndFour();
					qbopage.syncComany3AndValidate();
					qbopage.validateOTPofIntuit();
					qbopage.setupReportForIntuit("Automation_Company_3");
					qbopage.validateCompany3JournalEntry();
			}catch(Exception e) {
				getScreenshot("qboCompany3DataValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify data for Journal entry when Advance mapping without tracking is selected and Employee and EMployer taxes are mapped individually", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Verify Journal entry when Advance mapping with tracking selected and employee and employer taxes are mapped collectively Completed")
	public void qboCompany4DataValidationTest(String Environment) throws InterruptedException   {
		createNode("qboCompany4DataValidationTest");
		QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
		
			try {
				EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


					page.openemployerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");

					String userName=map.get("Employer_Company_4").get(0);
					String password=map.get("Password").get(0);
					page.employeeOREmployerLoginUsingTestData(userName, password);
					qbopage.approvePayrollForCompanythreeAndFour();
					qbopage.syncComany4AndValidate();
					qbopage.validateOTPofIntuit();
					qbopage.setupReportForIntuit("Automation_Company_4");
					qbopage.validateCompany4JournalEntry();
			}catch(Exception e) {
				getScreenshot("qboCompany4DataValidationTest");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify data for Journal entry when Advance mapping with tracking selected and employee and employer taxes are mapped collectively", ExtentColor.RED));

			}
		}
		

}