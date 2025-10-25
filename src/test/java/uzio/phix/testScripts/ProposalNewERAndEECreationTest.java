package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ManagePlanPage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProposalNewERAndEECreationTest extends BaseTestClass {


	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("BrokerNewErCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			int number=function.generateRandomNumber();
			page.newEmployerCreation("CA State ER","EmployerCreationData_Part4",number,"LoginData",0);


		}catch(Exception e) {
			getScreenshot("ERCreationByBrokerLogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Register New Employer on Harakiri Portal Completed")
	public void registerNewEmployerCreation(String Environment) throws InterruptedException   {
		createNode("registerNewEmployerCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");
			page.loginmailinatorEmailandcheckLinks(map.get("ER_Email").get(0).trim());
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			ProposalNewERAndEECreationPage proposalpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			proposalpage.setUpER();

		}catch(Exception e) {
			getScreenshot("registerNewEmployerCreation");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For creating Class A sucessfully Completed")
	public void manageclass(String Environment) throws InterruptedException   {
		createNode("manageclass");
		ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			String eeName=map.get("ER_Email").get(0);
			page.createClass(eeName);


		}catch(Exception e) {
			getScreenshot("manageclass");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create class ", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =4 ,description = "Execution For Adding Employee For CA State Completed")
	public void addEmployeeByManually(String Environment) throws InterruptedException   {
		createNode("addEmployeeByManually");

		ProposalNewERAndEECreationPage proposalpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			String childcompany=map.get("ER_Email").get(0).replace("employer", "").replace("@mailinator.com", "");
			proposalpage.impersonateEmployeePage(childcompany);

			//proposalpage.createEEManually(0,"ProposalCreationTestData","LoginData",1);
			AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
			proposalpage.addEEByCensus();
			page.uploadcensusForEE("ProposalProductionEEECensus.xlsm");
			proposalpage.sendRegistrationForEE();

		}catch(Exception e) {
			getScreenshot("addEmployeeByManually");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create employee Manually", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Register New Employee on Harakiri Portal Completed")
	public void registerNewEmployeeCreation(String Environment) throws InterruptedException   {
		createNode("registerNewEmployerCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");
			page.loginmailinatorEmailAndChangePassword(map.get("EE_Email").get(0));

		}catch(Exception e) {
			getScreenshot("registerNewEmployerCreation");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}



	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For Manage Plan and adding rates sucessfully Completed")
	public void managePlan(String Environment) throws InterruptedException   {
		createNode("managePlan");
		ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			String eeName=map.get("ER_Email").get(0);
			String planName="Automation";
			page.managePlanScenario(eeName,planName);
			getScreenshot("Manageplan");

		}catch(Exception e) {
			getScreenshot("managePlan");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add rate in shelf plan!! ", ExtentColor.RED));

		}
	}

	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For creating proposal Portal Completed")
	public void newProposalCreation(String Environment) throws InterruptedException   {
		createNode("newProposalCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.createProposal();	
		}catch(Exception e) {
			getScreenshot("newProposalCreation");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =8, description = "Execution For checking proposal status Published")
	public void checkProposalStatus(String Environment) throws InterruptedException   {
		createNode("checkProposalStatus");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.validatesentforApprovalStatus();


		}catch(Exception e) {
			getScreenshot("checkProposalStatus");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify Proposal Status!! ", ExtentColor.RED));

		}
	}
	@Parameters("Environment")
	@Test(priority =9, description = "Execution For Submitting proposal using ER login Completed")
	public void submitProposalbyERLogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyERLogin");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.verifyProposalbyERLogin();
		}catch(Exception e) {
			getScreenshot("submitProposalbyERLogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By ER login!! ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =10 , description = "Execution For checking proposal status Published")
	public void checkProposalPublishedStatus(String Environment) throws InterruptedException   {
		createNode("checkProposalStatus");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.validatePublishedStatus();


		}catch(Exception e) {
			getScreenshot("checkProposalStatus");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to verify Proposal Status!! ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =11 , description = "Execution For Submitting proposal using EE login Completed")
	public void submitProposalbyEELogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyEELogin");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			Thread.sleep(60000);
			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
			String userName=map.get("EE_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.verifyProposalbyEE();
		}catch(Exception e) {
			getScreenshot("submitProposalbyEELogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By EE login!! ", ExtentColor.RED));

		}
	}

}