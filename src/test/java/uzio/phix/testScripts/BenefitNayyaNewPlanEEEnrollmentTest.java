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
import uzio.phix.pageObjects.BenefitPlanCreationPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class BenefitNayyaNewPlanEEEnrollmentTest extends BaseTestClass {

	
	
	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer  Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("newEmployerCreation");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eePage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("BR_Email").get(0);
			String password=map.get("BR_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			int number=function.generateRandomNumber();
			page.newEmployerCreation("CA State ER","EmployerCreationData_Part4",number,"LoginData",0);
            page.updateERDetailsTestData("NewLoginNayyaFlowSanityTestData", Environment.toLowerCase(), 1, 0, String.valueOf(number));

    		NewERCreationPage newERCreationPage = PageFactory.initElements(driver, NewERCreationPage.class);

			String emailid="uzioemployer"+number+"@mailinator.com";
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			String url=newERCreationPage.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST",emailid,Environment);
			page.registerERUser(url,Environment,"Secondary Work Location","EmployerCreationData",number);
            
		}catch(Exception e) {
			getScreenshot("newEmployerCreation");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

		}
	}

	
	
	
	@Parameters("Environment")
	@Test(priority =2 ,description = "Execution For Adding Employee Completed")
	public void addEmployee(String Environment) throws InterruptedException   {
		createNode("addEmployee");

		ProposalNewERAndEECreationPage proposalpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eePage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("BR_Email").get(0);
			String password=map.get("BR_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			String childcompany=map.get("ER_Email").get(0).replace("employer", "").replace("@mailinator.com", "");
			proposalpage.impersonateEmployeePage(childcompany);

			AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
			proposalpage.addEEByCensus();
			page.uploadcensusForEE("ProposalProductionEEECensus.xlsm");
			proposalpage.sendRegistrationForEE();
			proposalpage.updateERDetailsTestData("NewLoginNayyaFlowSanityTestData", Environment.toLowerCase(), 1, 1, "");
		}catch(Exception e) {
			getScreenshot("addEmployee");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add New employee ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Register New Employee Completed")
	public void registerNewEmployee(String Environment) throws InterruptedException   {
		createNode("registerNewEmployee");


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData", Environment.toLowerCase());
			NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);

			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", map.get("EE_Email").get(0),Environment);

		}catch(Exception e) {
			getScreenshot("registerNewEmployee");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Register New Employee!! ", ExtentColor.RED));

		}
	}



	
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Creating New Plan and adding Rates sucessfully Completed")
	public void createNewPlansAndAddRates(String Environment) throws InterruptedException   {
		createNode("managePlan");
		BenefitPlanCreationPage page = PageFactory.initElements(driver, BenefitPlanCreationPage.class);
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


				try {
					eePage.openBrokerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
					String userName=map.get("BR_Email").get(0);
					String password=map.get("BR_Password").get(0);
					eePage.employeeOREmployerLoginUsingTestData(userName, password);
					String erName=map.get("ER_Email").get(0);
					String todaydate=ApplicationCommonFunction.getCurrentSystemDate();
					page.reachManagePlanPage(erName);
					page.createMedicalPlan(todaydate);
				    page.createDentalPlan(todaydate);
				    page.createVisionPlan(todaydate);
				    page.createCriticalIllinessPlan(todaydate);
				    page.createAccidentInsurancePlan(todaydate);
				    page.createCancerInsurancePlan(todaydate);
				    page.createHospitalIndemnityPlan(todaydate);
				    page.createBasicLifePlan(todaydate);
				    page.createVoluntaryLifePlan(todaydate);
				    page.createVoluntaryLifeandDPlan(todaydate);
				    page.createemployerPaidSTDPlan(todaydate);
				    page.createSTDbuyupPlan(todaydate);
				    page.createemployerPaidLTDPlan(todaydate);
				    page.createLTDbuyupPlan(todaydate);
				    page.createIdentityProtectionPlan(todaydate);
				    page.createLegalPlan(todaydate);
				    
			}catch(Exception e) {
				getScreenshot("managePlan");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Plan and add Rate!! ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For creating Proposal sucessfully Completed")
	public void createProposal(String Environment) throws InterruptedException   {
		createNode("createProposal");
		BenefitPlanCreationPage page = PageFactory.initElements(driver, BenefitPlanCreationPage.class);
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


				try {
					eePage.openBrokerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
					String userName=map.get("BR_Email").get(0);
					String password=map.get("BR_Password").get(0);
					eePage.employeeOREmployerLoginUsingTestData(userName, password);
					page.createProposalForNayya();
				
				    
			}catch(Exception e) {
				getScreenshot("createProposal");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create Proposal!! ", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =6, description = "Execution For Submitting proposal using ER login Completed")
	public void submitProposalbyERLogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyERLogin");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eePage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("ER_Email").get(0);
			String password=map.get("ER_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			page.verifyProposalbyERLogin();
		}catch(Exception e) {
			getScreenshot("submitProposalbyERLogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By ER login!! ", ExtentColor.RED));

		}
	}

	
	@Parameters("Environment")
	@Test(priority =7, description = "Execution of EE enrollment till review Page Completed")
	public void submitProposalbyEELogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyEELogin");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewLoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE_Email").get(0);
			String password=map.get("ER_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			BenefitPlanCreationPage nayyapage = PageFactory.initElements(driver, BenefitPlanCreationPage.class);
			nayyapage.submitNayyaProposalbyEELogin();
		}catch(Exception e) {
			getScreenshot("submitProposalbyEELogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By EE login!! ", ExtentColor.RED));

		}
	}



}