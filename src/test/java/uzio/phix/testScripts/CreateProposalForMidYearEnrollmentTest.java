package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.BaseTestClass;


public class CreateProposalForMidYearEnrollmentTest extends BaseTestClass {


	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For creating New Proposal with All Plan completed")
	public void newProposalCreation(String Environment) throws InterruptedException   {
		createNode("newProposalCreation");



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
					Thread.sleep(7000);
					ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
					mainpage.createProposalWithAllCategory(Environment,"ProposalCreationData");
			}catch(Exception e) {
				getScreenshot("newProposalCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}


	
}