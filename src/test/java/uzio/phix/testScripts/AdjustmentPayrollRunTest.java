package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AdjustmentPayrollRunPage;
import uzio.phix.pageObjects.BrokerClientListingPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.SpecialPayrollRunPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class AdjustmentPayrollRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Run Adjustment Payroll Completed")
	public void runAdjustmentPayroll(String Environment) throws InterruptedException   {
		createNode("runAdjustmentPayroll");
		try {
			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			try {
				CSRLogin.openLoginPage(Environment);
				CSRLogin.CSRLogin(Environment);
				String csrName=Reusables.DevPropReader("CSRUserId", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));

			}catch(Exception e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
				return;
			}
			String agencyName=Reusables.DevPropReader("BRUserId", Environment);
			String empName=Reusables.DevPropReader("EmployerUserName", Environment);


			
			CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
			CSRHome.enterExchange(Environment);
			CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);
			CSRExchage.navigateToAgencyListing();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Naviagated Agency Page", ExtentColor.GREEN));

			CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
			CSRagencyList.searchAgency(Environment);
			CSRagencyList.impersonatAgency();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Impersonated Agency "+agencyName+"", ExtentColor.GREEN));

			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucesfully Navigated to Employee Page", ExtentColor.GREEN));

			BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
			BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
			BR_Clients.brokerImpersonatingEmployer();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Employer Impersonated "+empName+"", ExtentColor.GREEN));
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
			return;
		}
		AdjustmentPayrollRunPage page = PageFactory.initElements(driver, AdjustmentPayrollRunPage.class);
		SpecialPayrollRunPage sppage = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);


		try {
			uipage.payrollDashboard();
			page.adjustmentPayrollRun();	
			page.verifySpecialPayrollGrid();
			lastpage.clickonApprovePayroll();
			lastpage.clickonYesButton();
			sppage.clickOnSkipNowButton();
			page.lastPayrollRun();
			
		}catch(Exception e) {
			getScreenshot("runAdjustmentPayroll");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Run Adjustment Payroll", ExtentColor.RED));

		}
	}




}