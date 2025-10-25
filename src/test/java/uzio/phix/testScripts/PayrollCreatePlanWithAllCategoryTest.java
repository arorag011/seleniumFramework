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
import uzio.phix.pageObjects.ManagePlanPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollCreatePlanWithAllCategoryTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating Plan with All Category Completed")
	public void createPlanWithAllCategory(String Environment) throws InterruptedException   {
		createNode("createPlanWithAllCategory");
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
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
		
			try {
				page.managePlanLink(Reusables.DevPropReader("EmployerUserName", Environment));
				
				
				page.createMedicalPlanAndAddRates();
				page.createDentalPlanAndAddRates();		
				page.createVisionPlanAndAddRates();
				page.createCriticalIllinessPlanAndAddRates();
				page.createAccidentInsurancePlanAndAddRates();
				
				page.createCancerInsurancePlanAndAddRates();
				page.createHospitalIndemnityPlanAndAddRates();
				page.createBasicLifePlanAndAddRates();
				page.createVoluntaryLifePlanAndAddRates();
				page.createVoluntaryADandDPlanAndAddRates();
				
				page.createSTDPlanAndAddRates();
				page.createEmployerPaidLongTermDisabilityPlanAndAddRates();
				page.createVoluntarySTDPlanAndAddRates();
				page.createVoluntaryLongTermDisabilityPlanAndAddRates();
				
				
			}catch(Exception e) {
				getScreenshot("createPlanWithAllCategory");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To create Plan", ExtentColor.RED));

			}
		}
		


	
}