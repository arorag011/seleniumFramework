package uzio.phix.testScripts;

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
import uzio.phix.pageObjects.ManageAndPayContractorsPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.VerifyNachaFileForPayrollRun;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class GenerateNACHAFileForManageContractorTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verifying NACHA File Completed")
	public void generateNACHAForContractor(String Environment) throws InterruptedException   {
		createNode("generateNACHAForContractor");
		
		VerifyNachaFileForPayrollRun page = PageFactory.initElements(driver, VerifyNachaFileForPayrollRun.class);
		ManageAndPayContractorsPage mainpage = PageFactory.initElements(driver, ManageAndPayContractorsPage.class);

		ApplicationCommonFunction function=new ApplicationCommonFunction();
		
		
		
			try {
				
				CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
				try {
					CSRLogin.openLoginPage(Environment);
					CSRLogin.CSRLogin(Environment);
					String csrName=Reusables.DevPropReader("CSRUserId", Environment);
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));

				}catch(Exception e) {
					getScreenshot("CSRLogin");
					childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
					return;
				}
				String agencyName=Reusables.DevPropReader("BRUserId", Environment);
				String empName=Reusables.DevPropReader("EmployerUserName", Environment);
				String brUserName=Reusables.DevPropReader("BRUserName", Environment);

				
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
				   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
				   Thread.sleep(15000);
                     uipage.payrollDashboard();
                     Thread.sleep(15000);
				function.clickUsingJavascript(mainpage.manageAndPayContractorLink, "Manage and Pay Contractors Link");
                 Map<String, String> mapData=mainpage.generateNACHAFile();
				//Map<String, String> mapData=null;
				Reusables com=new Reusables();
				
				
				
			    page.exitWorkFlowButton();
			    page.clickOnYesButton();
			    Thread.sleep(7000);
				BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
				String companyName=page.getCompanyName(empName);
				//page.clickOnCompanyName(empName);
				//page.clickOnPayrollbrokerLink();
				
               // page.clickOnACHFileMonitorTab();
				VerifyNachaFileForPayrollRun mainpage1 = PageFactory.initElements(driver, VerifyNachaFileForPayrollRun.class);
				  mainpage1.moveToGeneratedFilesTab();
                for(@SuppressWarnings("rawtypes") Map.Entry m : mapData.entrySet())
                {
                	
                	mainpage1.generateNachAFileForContractor(companyName,m.getKey().toString());
                
               // page.clickOnContractorLink(companyName,m.getKey().toString(),m.getValue().toString());
                String path=System.getProperty("user.dir");
                String downloadedFile=function.readFileName(path+"\\downloadFolder", brUserName);
                String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
               Map<String, String> UImap=function.readContractorNACHAFileData(downloadFileFullPath, Environment,m.getKey().toString());
               
              if (UImap.size()>0) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified that NACHA File Downloaded and it contains All employee Data And Data: "+UImap+"", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download NACHA File s and it contains All employee Data And Data:"+UImap+"", ExtentColor.RED));

				}
              com.cleanDirecctory("downloadFolder");
                }	
                
			   				
			}catch(Exception e) {
				getScreenshot("generateNACHAForContractor");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed  to verify Nacha File", ExtentColor.RED));

			}
		}
		


	
}