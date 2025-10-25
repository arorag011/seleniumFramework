package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ProposalCreationAndApprovePage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class CreateProposalWithAllCategoryAndAprrovebyERAndEETest extends BaseTestClass {


	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For creating New Proposal with All Plan completed")
	public void newProposalCreation(String Environment) throws InterruptedException   {
		createNode("newProposalCreation");
		//ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);



				try {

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
					//BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
					//BR_Home.navigateToEmployersPage();
				//	page.clickOnClientLink();
					Thread.sleep(7000);
					
					ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
					mainpage.createProposalWithAllCategory(Environment,"ProposalCreationData");
			}catch(Exception e) {
				getScreenshot("newProposalCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
	
	@Parameters("Environment")
	@Test(priority =2, description = "Execution For Submitting proposal using ER login Completed")
	public void submitProposalbyERLogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyERLogin");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}

				try {
					ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

					mainpage.verifyProposalbyERLogin();
			}catch(Exception e) {
				getScreenshot("submitProposalbyERLogin");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By ER login!! ", ExtentColor.RED));

			}
		}
	

	
	@Parameters("Environment")
	@Test(priority =3, description = "Execution For Submitting proposal using EE login Completed")
	public void submitProposalbyEELogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyEELogin");
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


				try {
					eepage.openemployeeLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData","LoginData");

					Map<String, List<String>> mapdata=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData","EEData");

					String userName=mapdata.get("EmailId").get(0).toString();

					String password=map.get("Password").get(0);
					eepage.employeeOREmployerLoginUsingTestData(userName, password);
					ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

				    mainpage.submitProposalZeroDatabyEE(userName);
			}catch(Exception e) {
				getScreenshot("submitProposalbyEELogin");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By EE login!! ", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =4, description = "Execution For Submitting Back office data by CSR Completed")
	public void submitdataByBackOfficeByCSR(String Environment) throws InterruptedException   {
		createNode("submitProposalbyEELogin");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		ProposalCreationAndApprovePage proppage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


				try {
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
					page.clickOnClientLink();
					String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
					proppage.searchEmployer(eeName);
					ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
				    mainpage.submitdataByBackOffice();
			}catch(Exception e) {
				getScreenshot("submitProposalbyEELogin");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submitting Back office data by CSR !! ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For changing proposal date Portal Completed")
	public void changeProposalDate(String Environment) throws InterruptedException   {
		createNode("changeProposalDate");
		ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		ProposalCreationAndApprovePage proppage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);



				try {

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
					page.clickOnClientLink();
					String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
					proppage.searchEmployer(eeName);
					proppage.changeproposalBackDate(Environment);
			}catch(Exception e) {
				getScreenshot("changeProposalDate");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}


	
}