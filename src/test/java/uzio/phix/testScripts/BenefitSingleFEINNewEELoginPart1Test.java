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


public class BenefitSingleFEINNewEELoginPart1Test extends BaseTestClass {




	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login As Broker and Impersonated As Employer Completed")
	public void loginimpersonatedERTest(String Environment) throws InterruptedException   {
		createNode("loginimpersonatedERTest");
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		
		try {
			brokerLogin(Environment);

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String erName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			erpage.impersonateEmployeePage(erName);
			loginpage.checkimpersonatedERPage();
		}
		catch(Exception e) {
			getScreenshot("loginimpersonatedERTest");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}



	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Setting EE1 as Benefit Manager Completed")
	public void settingBenefitManager(String Environment) throws InterruptedException   {
		createNode("settingBenefitManager");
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
	    		String eeName=map.get("EmailId").get(0).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				page.impersonateEmployeePage(companyName);
				page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 0);
				
				
				brokerLogin(Environment);

				BR_Home.navigateToEmployersPage();
                page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
                mainpage.navigateToUserSetting();
              	String WL="Headquarters - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsBenefitManagerWithLimitedAccess(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingNewRoleBenefitManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Login Top ER to EE As Benefit Manager Completed")
	public void loginEmployee1Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee1Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(0);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			Thread.sleep(5000);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));
		}
		catch(Exception e) {
			getScreenshot("loginEmployee1Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Donot register EE2 and setting As Benefit Manager Completed")
	public void settingBenefitManagerForEE2(String Environment) throws InterruptedException   {
		createNode("loginEmployee2Test");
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
	    		String eeName=map.get("EmailId").get(1).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				
				   page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
	                mainpage.navigateToUserSetting();
	              	String WL="Headquarters - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
	                mainpage.ChangeRoleAsBenefitManagerWithLimitedAccess(eeName, WL);
	            	page.exitWorkFlow();	
	            	page.logoutFromBrokerPortal();
	            	brokerLogin(Environment);
	            	page.clickOnClientLink();
	            	page.impersonateEmployeePage(companyName);
				   page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 1);
			
				
              
			}catch(Exception e) {
				getScreenshot("settingNewRoleBenefitManager");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Login Top Employer and impersonate EE2 As Benefit Manager Completed")
	public void loginEmployee2Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee2Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(1);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

		}
		catch(Exception e) {
			getScreenshot("loginEmployee2Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Reigister EE as Benefit Support Completed")
	public void settingHRAndBenefitSupport(String Environment) throws InterruptedException   {
		createNode("settingHRAndBenefitSupport");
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
	    		String eeName=map.get("EmailId").get(2).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				page.impersonateEmployeePage(companyName);
				page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 2);
				brokerLogin(Environment);

				BR_Home.navigateToEmployersPage();
				
                page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
                mainpage.navigateToUserSetting();
              	String WL="Headquarters - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

                mainpage.ChangeRoleAsHRAndBenefitSupportWithLimitedAccess(eeName, WL);
			   				
			}catch(Exception e) {
				getScreenshot("settingHRAndBenefitSupport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Login Top employer and impoersonate EE3 As HR and Benefit Support Completed")
	public void loginEmployee3Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee3Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);

		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(2);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

			
		}
		catch(Exception e) {
			getScreenshot("loginEmployee3Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Setting HR And Benefit support for EE4 Completed")
	public void settingHRAndBenefitSupportrForEE4(String Environment) throws InterruptedException   {
		createNode("settingHRAndBenefitSupportrForEE4");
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
	    		String eeName=map.get("EmailId").get(3).replace("uzio", "").replace("@mailinator.com", "");
	    		String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");

				BR_Home.navigateToEmployersPage();
				
				   page.searchEmployer("BenefitTestData","SingleFEINWithLimited");
	                mainpage.navigateToUserSetting();
	              	String WL="Headquarters - "+map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
	                mainpage.ChangeRoleAsHRAndBenefitSupportWithLimitedAccess(eeName, WL);
	            	//page.exitWorkFlow();
	            	page.logoutFromBrokerPortal();
	            	brokerLogin(Environment);
	            	page.clickOnClientLink();
				  page.impersonateEmployeePage(companyName);
				   page.sendRegistartionLinkAndRegisterEE(Environment, "BenefitTestData", "SingleFEINWithLimited", 3);
			
				
              
			}catch(Exception e) {
				getScreenshot("settingHRAndBenefitSupportrForEE4");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

			}
	}


	@Parameters("Environment")
	@Test(priority =9 , description = "Execution For Login Top Employer and impersonate EE4 as HR And Benefit Support Completed")
	public void loginEmployee4Test(String Environment) throws InterruptedException   {
		createNode("loginEmployee4Test");
		EmployeeLoginPageObjects page = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitNewERCreationPage erpage = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		BenefitSingleFEINNewEELoginPart1Page loginpage = PageFactory.initElements(driver, BenefitSingleFEINNewEELoginPart1Page.class);


		try {
			page.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","SingleFEINWithLimited");
			String userName=map.get("EmailId").get(3);
			String password=map.get("password").get(0);
			String erName=map.get("ParentEmployer").get(0);
			page.employeeOREmployerLoginUsingTestData(erName, password);
			erpage.impersonateERToEmployeePage(userName.replace("uzio", "").replace("@mailinator.com", "").toString());
			loginpage.checkemployeePageimpersonatedbyER(userName.replace("uzio", "").replace("@mailinator.com", ""), erName.replace("uzio", "").replace("@mailinator.com", ""));

			
		}
		catch(Exception e) {
			getScreenshot("loginEmployee4Test");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change setting for Employer!! ", ExtentColor.RED));

		}
	}

	
	
	




}