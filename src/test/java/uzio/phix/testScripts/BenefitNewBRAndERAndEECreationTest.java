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
import uzio.phix.pageObjects.BenefitNewBRCreationPage;
import uzio.phix.pageObjects.BenefitNewERCreationPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class BenefitNewBRAndERAndEECreationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New  Broker Login Completed",enabled = false)
	public void newBrokerCreation(String Environment) throws InterruptedException   {
		createNode("newBrokerCreation");
		BenefitNewBRCreationPage mainpage = PageFactory.initElements(driver, BenefitNewBRCreationPage.class);
		BenefitNewERCreationPage page=PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		try {
			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			CSRLogin.openLoginPage(Environment);
			CSRLogin.CSRLogin(Environment);
			CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
			CSRHome.enterExchange(Environment);
			ApplicationCommonFunction function=new ApplicationCommonFunction();

			int number=function.generateRandomNumber();
			String emailid="uzioemployer"+String.valueOf(number)+"@mailinator.com";
			 System.out.println("Broker "+emailid);
			mainpage.creatingNewBroker(emailid,number);
			mainpage.sendRegistrationBrokerLink();
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "BrokerData");

			page.getregisterBrokerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", map.get("EmailId").get(0),Environment,"BrokerData");
			
			
			}catch(Exception e) {
				getScreenshot("newBrokerCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("newEmployerCreation");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);

		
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
			
			
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				int number=function.generateRandomNumber();
				page.employerCreationForBroker("OH State ER","EmployerCreationData_Part3","BrokerData",number);
				String emailid="uzioemployer"+number+"@mailinator.com";
				System.out.println(emailid);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);          
			   				
			}catch(Exception e) {
				getScreenshot("newEmployerCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Creating New Employee By Broker Login Completed")
	public void newEmployeeCreation(String Environment) throws InterruptedException   {
		createNode("newEmployeeCreation");
		
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		BenefitNewERCreationPage benefitPage=PageFactory.initElements(driver, BenefitNewERCreationPage.class);

		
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
				
				Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "BrokerData");
				String emailid=maptestData.get("EmailId").get(0);
				benefitPage.impersonateEmployeePageByEmail(emailid);
				int size=maptestData.get("EmailId").size();
				System.out.println(size);
				for(int i=0;i<size;i++)
				{
				page.createEEManuallyUsingTestData(i,"BenefitTestData","BrokerData");
				}
				
				String comanyText=benefitPage.getCompanyName();
				for(int i=0;i<size;i++)
				{
					
					benefitPage.sendRegistartionLinkForEE(comanyText);
			           
				}
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				
				//code from logout to csr
				//benefitPage.exitWorkFlow();

				for(int i=0;i<size;i++)
				{
				benefitPage.getregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", maptestData.get("EmailId").get(i), Environment,"BrokerData");
			    
				}
			   				
			}catch(Exception e) {
				getScreenshot("newEmployeeCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		
	
		
}