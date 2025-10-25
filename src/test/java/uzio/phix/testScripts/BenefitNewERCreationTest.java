package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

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
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class BenefitNewERCreationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void newParentEmployerCreation(String Environment) throws InterruptedException   {
		createNode("newParentEmployerCreation");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		try {
			System.out.println("Test ==> "+Environment);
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
				page.parentEmployerCreation("VA State ER","EmployerCreationData",number,"MultiFEINCensusParentEmployer",0);
				String emailid="uzioemployer"+number+"@mailinator.com";
				System.out.println(emailid);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);
				page.registerUserAndEnterSecondworkLocation(url,Environment,"Secondary Work Location","EmployerCreationData",number);
          
			   				
			}catch(Exception e) {
				getScreenshot("newParentEmployerCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
		

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void childFirstEmployerCreation(String Environment) throws InterruptedException   {
		createNode("childFirstEmployerCreation");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
			try {
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "MultiFEINCensusParentEmployer");
				
				
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				int number=function.generateRandomNumber();
				page.childEmployerCreation("VA State ER","EmployerCreationData",number,"MultiFEINCensusParentEmployer",1,map.get("EIN").get(0).toString());
				String emailid="uzioemployer"+number+"@mailinator.com";
				System.out.println(emailid);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);
				page.registerUserEmployer(url,Environment,"Secondary Work Location","EmployerCreationData",number);
          
			   				
			}catch(Exception e) {
				getScreenshot("childFirstEmployerCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Creating New Employer By Broker Login Completed")
	public void childSecondEmployerCreation(String Environment) throws InterruptedException   {
		createNode("childSecondEmployerCreation");
		BenefitNewERCreationPage page = PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
			try {
				
				
                Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "MultiFEINCensusParentEmployer");
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				int number=function.generateRandomNumber();
				page.childEmployerCreation("VA State ER","EmployerCreationData",number,"MultiFEINCensusParentEmployer",2,map.get("EIN").get(0).toString());
		
				String emailid="uzioemployer"+number+"@mailinator.com";
				System.out.println(emailid);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				String url=page.getregisterEmployerURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
				System.out.println("URL ==> "+url);
				page.registerUserEmployer(url,Environment,"Secondary Work Location","EmployerCreationData",number);
          
			   				
			}catch(Exception e) {
				getScreenshot("childSecondEmployerCreation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create New Employer!! ", ExtentColor.RED));

			}
		}
		

	
}