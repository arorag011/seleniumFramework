package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BenefitNewEELoginPage;
import uzio.phix.pageObjects.BenefitNewERCreationPage;
import uzio.phix.pageObjects.BenefitSingleFEINNewEELoginPart1Page;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class BenefitMultiFEINNewEELoginDiffEmailTest extends BaseTestClass {
	
	
	
	


		
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login With 10th employer with different EmailId as Benefit Manager Completed")
	public void loginEmployer10Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer10Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(9);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer10Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Setting Role As Payroll Support Completed")
	public void settingNewRolePayrollSupport(String Environment) throws InterruptedException   {
		createNode("settingNewRolePayrollSupport");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
			try {
				
				
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
                page.searchEmployer("BenefitTestData","MultiFEINCensusParentEmployer");
                mainpage.navigateToUserSetting();
                Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
    			String eeName=map.get("EmailId").get(10).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsPayrollSupport(eeName,WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRolePayrollSupport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Login With 11th employer with different EmailId as Benefit Manager Completed")
	public void loginEmployer11Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer11Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(10);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer11Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	

	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Setting Role As Payroll Manager Completed")
	public void settingNewRolePayrollManager(String Environment) throws InterruptedException   {
		createNode("settingNewRolePayrollManager");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
			try {
				
				
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
                page.searchEmployer("BenefitTestData","MultiFEINCensusParentEmployer");
                mainpage.navigateToUserSetting();
                Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
    			String eeName=map.get("EmailId").get(11).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsPayrollManager(eeName,WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRolePayrollManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
	
	

	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Login With 12th employer with Differeent EmailId as Benefit Manager Completed")
	public void loginEmployer12Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer12Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(11);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer12Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	


	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Login With All employee Completed")
	public void loginEmployee13Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee13Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String password=map.get("password").get(0);
			int empCount=map.get("EmailId").size();
			
			for(int i=0;i<empCount;i++)
			{
			page.employeeOREmployerLoginUsingTestData(map.get("EmailId").get(i), password);
			loginpage.clickSkipTour();
			mainpage.checkedLoggedInEmployee(map.get("EmailId").get(i),"MultiFEINCensusParentEmployer");
			loginpage.logoutEmployee();
			}
		}
		catch(Exception e) {
			getScreenshot("loginEmployee13Test");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Logged by employee ", ExtentColor.RED));

		}
	}
	
	
	
	
	

	
}