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
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class BenefitMultiFEINNewEELoginTest extends BaseTestClass {
	
	
	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login With First  employee with Same EmailId Completed")
	public void loginEmployee1Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee1Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			
			mainpage.verifyEmployerMultiFEIN();
		}
		catch(Exception e) {
			getScreenshot("loginEmployee1Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Login With Second employee with Different EmailId Completed")
	public void loginEmployee2Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee2Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String userName=map.get("EmailId").get(6);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(userName, password);
			
			mainpage.verifyEmployerMultiFEIN();
		}
		catch(Exception e) {
			getScreenshot("loginEmployee2Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	
	
	

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Setting Role As Benefit Manager Completed")
	public void settingNewRoleBenefitManager(String Environment) throws InterruptedException   {
		createNode("settingNewRoleBenefitManager");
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
    			String eeName=map.get("EmailId").get(1).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsBenefitManager(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRoleBenefitManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
		
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Login With Second employer with Same EmailId as Benefit Manager Completed")
	public void loginEmployer3Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer3Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(1);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer3Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	
	

	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Setting Role As HR Manager Completed")
	public void settingNewRoleASHRManager(String Environment) throws InterruptedException   {
		createNode("settingNewRoleASHRManager");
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
    			String eeName=map.get("EmailId").get(2).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsHRManager(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRoleASHRManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
		
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login With Second employer with Same EmailId as Benefit Manager Completed")
	public void loginEmployer4Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer4Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(2);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer4Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Setting Role As HR And Benefit Support Completed")
	public void settingNewRoleHRAndBenefitSupport(String Environment) throws InterruptedException   {
		createNode("settingNewRoleHRAndBenefitSupport");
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
    			String eeName=map.get("EmailId").get(3).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsHRAndBenefitSupport(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRoleHRAndBenefitSupport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
	
		
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Login With Second employer with Same EmailId as Benefit Manager Completed")
	public void loginEmployer5Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer5Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(3);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer5Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Setting Role As Payroll Support Completed")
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
    			String eeName=map.get("EmailId").get(4).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsPayrollSupport(eeName,WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRolePayrollSupport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Login With Second employer with Same EmailId as Benefit Manager Completed")
	public void loginEmployer6Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer6Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(4);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer6Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	

	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Setting Role As Payroll Manager Completed")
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
    			String eeName=map.get("EmailId").get(5).replace("uzio", "").replace("@mailinator.com", "");
    			String WL=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsPayrollManager(eeName,WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRolePayrollManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
		}
	
	

	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For Login With Second employer with Same EmailId as Benefit Manager Completed")
	public void loginEmployer7Test(String Environment) throws InterruptedException   {
		createNode("loginEmployer7Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewEELoginPage mainpage = PageFactory.initElements(driver, BenefitNewEELoginPage.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String employername=map.get("ParentEmployer").get(0);
			String userName=map.get("EmailId").get(5);
			String password=map.get("password").get(0);
			page.employeeOREmployerLoginUsingTestData(employername, password);
			
			mainpage.verifyEmployerMultiFEIN();
			mainpage.verifyMultiEntitybyERLogin(userName);
		}
		catch(Exception e) {
			getScreenshot("loginEmployer7Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	



	
}