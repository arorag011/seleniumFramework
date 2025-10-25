package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BenefitNewERCreationPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class BenefitNewERCreationSingleFEINLTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void newEmployerCreation(String Environment) throws InterruptedException   {
		createNode("BrokerNewErCreation");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
			try {
				
				
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				int number=function.generateRandomNumber();
				page.EmployerCreationForSingleFEIN("CA State ER","EmployerCreationData_Part4",number,"SingleFEINWithLimited",0);
				String emailid="uzioemployer"+number+"@mailinator.com";
				System.out.println(emailid);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);
				page.registerUserAndEnterSecondworkLocation(url,Environment,"NV Secondary Work Location","EmployerCreationData_Part4",number);
          
			   				
			}catch(Exception e) {
				getScreenshot("ERCreationByBrokerLogin");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
		

	
	
}