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


public class BenefitSingleFEINNewEELoginPart2Test extends BaseTestClass {
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Register EE5 and Setting As HR Manager  Completed")
	public void settingHRManager(String Environment) throws InterruptedException   {
		createNode("settingHRManager");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(4).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				page.impersonateEmployeePage(companyName);
				page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 4);
				brokerLogin(Environment);

				BR_Home.navigateToEmployersPage();
				
                page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
                mainpage.navigateToUserSetting();
              	String WL="NV - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsHRManagerWithLimitedAccess(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingHRManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Login Top employer and impersonate as EE5 As HR Manager Completed")
	public void loginEmployer5Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee5Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(4);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

			
		}
		catch(Exception e) {
			getScreenshot("loginEmployee5Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Setting HR amanager For EE6 Completed")
	public void settingHRManagerEE6(String Environment) throws InterruptedException   {
		createNode("settingHRManagerEE6");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(5).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				
				   page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
	                mainpage.navigateToUserSetting();
	              	String WL="NV - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
	                mainpage.ChangeRoleAsHRManagerWithLimitedAccess(eeName, WL);
	            	//page.exitWorkFlow();
	            	page.logoutFromBrokerPortal();
	            	brokerLogin(Environment);
	            	page.clickOnClientLink();
				  page.impersonateEmployeePage(companyName);
				 page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 5);
			
				
              
			}catch(Exception e) {
				getScreenshot("settingHRManagerEE6");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Login With Top employer with EE6 as HR Manager Completed")
	public void loginEmployee6Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee6Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(5);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);

			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

			
		}
		catch(Exception e) {
			getScreenshot("loginEmployee6Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Register EE7 and Setting As PAyrollSupport  Completed")
	public void settingPayrollSupportEE7(String Environment) throws InterruptedException   {
		createNode("settingPayrollSupportEE7");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(6).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				page.impersonateEmployeePage(companyName);
				page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 6);
				brokerLogin(Environment);

				BR_Home.navigateToEmployersPage();
				
                page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
                mainpage.navigateToUserSetting();

                mainpage.ChangeRoleAsPayrollSupportWithLimitedAccess(eeName);
			   				
			}catch(Exception e) {
				getScreenshot("settingPayrollSupportEE7");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Login Top employer and impersonate as EE7 As Payroll Support Completed")
	public void loginEmployee7Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee7Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(6);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

		}
		catch(Exception e) {
			getScreenshot("loginEmployee7Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Setting Payroll Support For EE8 Completed")
	public void settingPayrollSupportEE8(String Environment) throws InterruptedException   {
		createNode("settingPayrollSupportEE8");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(7).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				
				   page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
	                mainpage.navigateToUserSetting();
	                mainpage.ChangeRoleAsPayrollSupportWithLimitedAccess(eeName);
	            	//page.exitWorkFlow();	
	            	page.logoutFromBrokerPortal();
	            	brokerLogin(Environment);
	            	page.clickOnClientLink();
				  page.impersonateEmployeePage(companyName);
				   page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 7);
			
				
              
			}catch(Exception e) {
				getScreenshot("settingPayrollSupportEE8");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Login With Top employer with EE7 as Payroll Support Completed")
	public void loginEmployee8Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee8Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(7);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

		}
		catch(Exception e) {
			getScreenshot("loginEmployee8Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}


	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Register EE9 and Setting As Payroll Manager  Completed")
	public void settingPayrollManagerEE9(String Environment) throws InterruptedException   {
		createNode("settingPayrollManagerEE9");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(8).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				page.impersonateEmployeePage(companyName);
				page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 8);
				brokerLogin(Environment);

				BR_Home.navigateToEmployersPage();
				
                page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
                mainpage.navigateToUserSetting();

                mainpage.ChangeRoleAsPayrollManagerWithLimitedAccess(eeName);
			   				
			}catch(Exception e) {
				getScreenshot("settingPayrollManagerEE9");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For Login Top employer and impersonate as EE9 As Payroll Support Completed")
	public void loginEmployee9Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee9Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(8);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

		}
		catch(Exception e) {
			getScreenshot("loginEmployee9Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	
	
	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Setting Payroll Payroll Manager For EE10 Completed")
	public void settingPayrollManagerEE10(String Environment) throws InterruptedException   {
		createNode("settingPayrollSupportEE10");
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
				  Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
	    		String eeName=map.get("EmailId").get(9).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				
				   page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
	                mainpage.navigateToUserSetting();
	                mainpage.ChangeRoleAsPayrollManagerWithLimitedAccess(eeName);
	            //	page.exitWorkFlow();	
	            	page.logoutFromBrokerPortal();
	            	brokerLogin(Environment);
	            	page.clickOnClientLink();
	            	
				  page.impersonateEmployeePage(companyName);
				   page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 9);
			
				
              
			}catch(Exception e) {
				getScreenshot("settingPayrollSupportEE10");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =12 , description = "Execution For Login With Top employer with EE10 as Payroll Support Completed")
	public void loginEmployee10Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee10Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(9);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

		}
		catch(Exception e) {
			getScreenshot("loginEmployee10Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}
	
	
	
	@Parameters("Environment")
	@Test(priority =13 , description = "Execution For Login With All employee Completed")
	public void loginEmployee13Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee13Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		try {
			page.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String password=map.get("password").get(0);
			int empCount=map.get("EmailId").size();
			String erName=map.get("ParentEmployer").get(0);
			for(int i=0;i<empCount;i++)
			{
			page.employeeOREmployerLoginUsingTestData(map.get("EmailId").get(i), password);
			loginpage.clickSkipTour();
			loginpage.checkemployeePage(map.get("EmailId").get(i).replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));
			loginpage.logoutEmployee();
			}
		}
		catch(Exception e) {
			getScreenshot("loginEmployee13Test");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Logged by employee ", ExtentColor.RED));

		}
	}
	
	
	
	
	
	
	
}