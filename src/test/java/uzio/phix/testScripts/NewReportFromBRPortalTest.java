package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerClientListingPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.NewReportFromBRPortalPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class NewReportFromBRPortalTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Downloading Coverage Validation Report,Benefit Package, Compensation Statement Completed")
	public void reportDownloadPart1(String Environment) throws InterruptedException   {
		createNode("reportDownloadPart1");
		NewReportFromBRPortalPage reportpage=PageFactory.initElements(driver, NewReportFromBRPortalPage.class);
		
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
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewBRReport","LoginData");
			String er3Name=map.get("ER3username").get(0);
			
			BR_Clients.SearchforClient(er3Name);
			reportpage.clickonERLink(er3Name);
			reportpage.downloadReportPart1(er3Name.replace("employer", "").replace("@mailinator.com", ""));
			
			
		}
				
			
				
			catch(Exception e) {
				getScreenshot("reportDownloadPart1");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to download Coverage Validation Report,Benefit Package, Compensation Statement  ", ExtentColor.RED));

			}
		}
		
		
		
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Downloading Migration Report Benefit change report,Benefit deduction ,Ancillary Billing Report ,Consolidated Billing Report Completed")
	public void reportDownloadPart2(String Environment) throws InterruptedException   {
		createNode("reportDownloadPart2");
		NewReportFromBRPortalPage reportpage=PageFactory.initElements(driver, NewReportFromBRPortalPage.class);
		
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
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NewBRReport","LoginData");
			String er1Name=map.get("ER1username").get(0);
			
			BR_Clients.SearchforClient(er1Name);
			reportpage.clickonERLink(er1Name);
			reportpage.downloadreport2(er1Name.replace("employer", "").replace("@mailinator.com", ""));
			reportpage.downloadreport3(er1Name.replace("employer", "").replace("@mailinator.com", ""));
			
			
		}
				
			
				
			catch(Exception e) {
				getScreenshot("reportDownloadPart2");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to download Coverage Validation Report,Benefit Package, Compensation Statement  ", ExtentColor.RED));

			}
		}
		
		
		



	
}