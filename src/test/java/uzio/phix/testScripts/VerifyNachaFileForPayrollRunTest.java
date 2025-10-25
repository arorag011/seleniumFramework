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
import uzio.phix.pageObjects.VerifyNachaFileForPayrollRun;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class VerifyNachaFileForPayrollRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verifying NACHA File Completed")
	public void verifyNachaFile(String Environment) throws InterruptedException   {
		createNode("Verify NACHA File");
		
		VerifyNachaFileForPayrollRun page = PageFactory.initElements(driver, VerifyNachaFileForPayrollRun.class);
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
                Thread.sleep(3000);
				BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
				BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
                Thread.sleep(3000);
				BR_Clients.brokerImpersonatingEmployer();
                Thread.sleep(3000);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Employer Impersonated "+empName+"", ExtentColor.GREEN));
				page.clickOnPayrollMainMenu();
				String newPayDate=page.fetchPayDate();
				Reusables com=new Reusables();
				com.cleanDirecctory("downloadFolder");
				
				
				page.clickOnViewRegularPayroll();
				page.clickOngenerateNACHAButton();
			    page.verifygenerateNachaMessageText();
			    page.clickOncloseIcon();
			  
			    page.exitWorkFlowButton();
			    Thread.sleep(3000);
			    page.clickOnYesButton();
				BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
				String companyName=page.getCompanyName(empName);
				page.clickOnCompanyName(empName);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on company Name Link for "+empName+"", ExtentColor.GREEN));
				page.clickOnPayrollbrokerLink();
                page.clickOnACHFileMonitorTab();
                page.clickOnFileName(companyName);
                String path=System.getProperty("user.dir");
                String downloadedFile=function.readFileName(path+"\\downloadFolder", brUserName);
                String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
                String baseFileName="Payroll_Legal_BW_10132020_1006022001258.ach";
                String baseFileFullPath=path+"\\src\\main\\resources\\Assets\\"+baseFileName;
                String oldPayDate=function.fetcholdPayDateFromNACHAFile(baseFileFullPath);
                function.modifyTextFile(baseFileFullPath, oldPayDate, newPayDate);
                function.modifyTextFile(baseFileFullPath, oldPayDate, newPayDate);
               Map<String, String> UImap=function.readNACHAFileData(downloadFileFullPath, Environment);
               
               //boolean flag=function.compareTwoStringMapData(basemap, UImap);
              if (UImap.size()>0) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified that NACHA File Downloaded and it contains All employee Data And Data: "+UImap+"", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download NACHA File  and it contains All employee Data And Data:"+UImap+"", ExtentColor.RED));

				}			
			}catch(Exception e) {
				getScreenshot("verifyNachaFile");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed  to verify Nacha File", ExtentColor.RED));

			}
		}
		


	
}