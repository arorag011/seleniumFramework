package uzio.phix.testScripts;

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
import uzio.phix.pageObjects.MidYearEnrollmentPage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class MidYearEnrollmentValidationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Mid Year Enrollment Completed")
	public void midyearEnrollment(String Environment) throws InterruptedException   {
		createNode("midyearEnrollment");
		try {
			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			try {
				CSRLogin.openLoginPage(Environment);
				CSRLogin.CSRLogin(Environment);
				String csrName=Reusables.DevPropReader("CSRUserId", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));




				CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
				CSRHome.enterExchange(Environment);
				CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);
				CSRExchage.navigateToAgencyListing();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Naviagated Agency Page", ExtentColor.GREEN));

				CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
				CSRagencyList.searchAgency(Environment);
				CSRagencyList.impersonatAgency();

				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucesfully Navigated to Employee Page", ExtentColor.GREEN));
			}catch(Exception e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
				return;
			}

			MidYearEnrollmentPage midyearpage = PageFactory.initElements(driver, MidYearEnrollmentPage.class);

			ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


			
		  mainpage.validationMidYear(Environment);	
			midyearpage.downloadtemplateforEnrollment(Environment);
			midyearpage.validateviewEnrollmentAndGroupSetup();

		}catch(Exception e) {
			getScreenshot("midyearEnrollment");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create mid year enrollment", ExtentColor.RED));

		}
	}




}