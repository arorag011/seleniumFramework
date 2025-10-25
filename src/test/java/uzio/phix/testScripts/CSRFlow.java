package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerClientListingPageObjects;
import uzio.phix.pageObjects.BrokerEmployerDashboardPageObjects;
import uzio.phix.pageObjects.BrokerEmployerManageModulesPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.EmployerEmployeesPageObjects;
import uzio.phix.pageObjects.EmployerHomePageObjects;
import uzio.phix.pageObjects.PayrollCompanyBankInfoPageObjects;
import uzio.phix.pageObjects.PayrollInitializerPageObjects;
import uzio.phix.pageObjects.PayrollSetupPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;

public class CSRFlow extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority = 1, description = "CSR providing payroll access to employer")
	public void CSREmployerPayrollAccess(String Environment) throws InterruptedException {
		createNode("CSREmployerPayrollAccess");
		CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
		CSRLogin.openLoginPage(Environment);
		CSRLogin.CSRLogin(Environment);
		try {
			Assert.assertTrue(CSRLogin.LoggedInuserName.contains(Reusables.DevPropReader("CSRUserName", Environment)));
		}catch(AssertionError e) {
			getScreenshot("CSRHomePage");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("The username is not correct", ExtentColor.RED));
		}catch (Exception n) {
			getScreenshot("CSRHomePage");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("The user is not logged in or there is some error on the page", ExtentColor.RED));
		}
		CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
		CSRHome.enterExchange(Environment);
		CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);

		CSRExchage.navigateToAgencyListing();
		CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
		CSRagencyList.searchAgency(Environment);
		CSRagencyList.impersonatAgency();
		BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
		BR_Home.navigateToEmployersPage();
		BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
		BR_Clients.SearchforClient(Reusables.EmployerEmail);
		BR_Clients.BrokerNavigatingEmployerDetails();
		BrokerEmployerDashboardPageObjects BR_ERDashboard = PageFactory.initElements(driver, BrokerEmployerDashboardPageObjects.class);
		BR_ERDashboard.navigateToManageModules();
		BrokerEmployerManageModulesPageObjects BR_ERManageModules = PageFactory.initElements(driver, BrokerEmployerManageModulesPageObjects.class);
		BR_ERManageModules.providePayrollAccess();
		BR_ERDashboard.navigateToEmployeeListing();
		EmployerEmployeesPageObjects Er_Employees = PageFactory.initElements(driver, EmployerEmployeesPageObjects.class);
		try {
			Er_Employees.AddEmployees();
			Assert.assertTrue(Er_Employees.successMessageOnCensusUpload.contains("The employee census has been successfully uploaded and is available in the File Center."));
		}catch(AssertionError e) {
			getScreenshot("CensusUploadMessage");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Success message is showing "+Er_Employees.successMessageOnCensusUpload, ExtentColor.ORANGE));
		}
		driver.navigate().back();
		BR_ERDashboard.navigateBackToClientListing();
		BR_Clients.SearchforClient(Reusables.EmployerEmail);
		BR_Clients.brokerImpersonatingEmployer();
		EmployerHomePageObjects  employerHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		employerHome.navigateToPayrollInitializer();
		PayrollInitializerPageObjects payInitialize = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		payInitialize.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
		paySetup.clickOnSetupCompanyBankAccountButton();
		PayrollCompanyBankInfoPageObjects companyBankAccount = PageFactory.initElements(driver, PayrollCompanyBankInfoPageObjects.class);
		companyBankAccount.addCompanyAccountInfo();
		try {
			Assert.assertTrue(paySetup.checkTickMarkClassName("Set up Company Bank Account"));
		}catch(AssertionError e){
			getScreenshot("CompanyInfo");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("employee bank info is not ticked", ExtentColor.RED));
		}
		EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		paySetup.closeMessage();
		erHome.exit();
		BR_ERDashboard.ExitFlow();
		CSRHome.csrLogout();
	}
	@Parameters("Environment")
	@Test(priority = 2, description="Editing company bank account")
	public void csrApprovingBankAccount(String Environment) throws InterruptedException {
		createNode("csrApprovingBankAccount");
		CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
		CSRLogin.openLoginPage(Environment);
		CSRLogin.CSRLogin(Environment);
		CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
		CSRHome.enterExchange(Environment);
		CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);

		CSRExchage.navigateToAgencyListing();
		CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
		CSRagencyList.searchAgency(Environment);
		CSRagencyList.impersonatAgency();
		BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
		BR_Home.navigateToEmployersPage();
		BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
		BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
		Thread.sleep(3000);
		BR_Clients.brokerImpersonatingEmployer();
		Thread.sleep(7000);
		EmployerHomePageObjects  employerHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		employerHome.navigateToPayrollInitializer();
		
		PayrollInitializerPageObjects payInitialize = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		payInitialize.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
		paySetup.clickOnSetupCompanyBankAccountButton();
		PayrollCompanyBankInfoPageObjects companyBankAccount = PageFactory.initElements(driver, PayrollCompanyBankInfoPageObjects.class);
		companyBankAccount.approveBankAccountDetails();
		Thread.sleep(10000);
		try {
			Assert.assertTrue(paySetup.checkTickMarkClassName("Bank information has been set up successfully."));
		}catch(AssertionError e){
			getScreenshot("CompanyInfo");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("employee bank info is not ticked", ExtentColor.RED));
		}
		//EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		//paySetup.closeMessage();
		//erHome.exit();
		//BrokerEmployerDashboardPageObjects erDashboard = PageFactory.initElements(driver, BrokerEmployerDashboardPageObjects.class);
		//erDashboard.ExitFlow();
		//CSRHome.csrLogout();
	}
	
}
