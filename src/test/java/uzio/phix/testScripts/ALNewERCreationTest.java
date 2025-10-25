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
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ALNewERCreationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer For AL Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("NewEmployerCreationAL");
		NewERCreationPage page = PageFactory.initElements(driver, NewERCreationPage.class);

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
				page.employerCreation("AL State ER","EmployerCreationData_Part4",number,"GA Secondary Work Location");
				String emailid="uzioemployer"+number+"@mailinator.com";
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);
				page.registerUserAndEnterSecondworkLocation(url,Environment,"GA Secondary Work Location","EmployerCreationData_Part4",number);
          
			   				
			}catch(Exception e) {
				getScreenshot("NewEmployerCreationAL");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
		


	
}