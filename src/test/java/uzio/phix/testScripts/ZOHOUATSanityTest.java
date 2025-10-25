package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ZOHOUATSanityPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ZOHOUATSanityTest extends BaseTestClass {



	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Login In ZOHO System and creating Candidates is Completed")
	public void createCandidates(String Environment) throws InterruptedException   {
		createNode("createCandidates");


		try {
			
			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			page.loginInZOHO();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			for(int i=0;i<map.get("Mobile").size();i++)
			{
			page.createCandidates(i);
			}
			for(int i=0;i<map.get("Mobile").size();i++)
			{
			page.validatesAllCandidates(i);
			}
			
			page.signoutZOHO();
		}catch(Exception e) {
			getScreenshot("createCandidates");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify For Login In ZOHO System and creating Candidates", ExtentColor.RED));

		}
	}




	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For validating all Prospect EE is Completed")
	public void valididatesAllProspectEE(String Environment) throws InterruptedException   {
		createNode("valididatesAllProspectEE");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			page.ProspectTab();
			for(int i=0;i<map.get("Mobile").size();i++)
			{
			   page.validateallProspectEE(i,Environment);
			}
			
		}catch(Exception e) {
			getScreenshot("valididatesAllProspectEE");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify For ALl Hired candidates in Prospect EE", ExtentColor.RED));

		}
	}

	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Set up complete hiring without offer for Prospect EE is Completed")
	public void setupCompleteHiringWithoutOfferCase1(String Environment) throws InterruptedException   {
		createNode("valididatesAllProspectEECase1");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.reachProspectTab();
			for(int i=0;i<1;i++)
			{
				page.clickOnCompleteHiring(i);
				page.setupcompletehiringCase1(i);
			}
			page.clickonactBehalfpropspectEE(0);
			page.validatePropspectEEdataonBehalf(0);
			
			
		}catch(Exception e) {
			getScreenshot("valididatesAllProspectEECase1");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to For Set up complete hiring without offer for Prospect EE", ExtentColor.RED));

		}
	}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Set up complete hiring without offer for Prospect EE is Completed")
	public void setupCompleteHiringWithoutOfferCase1_1(String Environment) throws InterruptedException   {
		createNode("valididatesAllProspectEECase2");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			//Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			page.reachProspectTab();
			for(int i=1;i<2;i++)
			{
				page.clickOnCompleteHiring(i);
				page.setupcompletehiringCase1(i);
			}
			page.clickonactBehalfpropspectEE(1);
			page.validatePropspectEEdataonBehalf(1);
			
			
		}catch(Exception e) {
			getScreenshot("valididatesAllProspectEECase2");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to For Set up complete hiring without offer for Prospect EE", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Setup complete hiring with Onboard for Prospect EE is Completed")
	public void setupCompleteHiringWithoutOfferCase2(String Environment) throws InterruptedException   {
		createNode("setupCompleteHiringWithoutOfferCase2");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.reachProspectTab();
			//Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			for(int i=2;i<3;i++)
			{
				page.clickOnCompleteHiring(i);
				page.setupcompletehiringCase2(i);
			}
			
		}catch(Exception e) {
			getScreenshot("setupCompleteHiringWithoutOfferCase2");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify setup complete hiring with onbaord now for Prospect EE", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For Setup complete hiring with Onboard for Prospect EE is Completed")
	public void setupCompleteHiringWithoutOfferCase2_2(String Environment) throws InterruptedException   {
		createNode("setupCompleteHiringWithoutOfferCase2_2");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.reachProspectTab();
			for(int i=3;i<4;i++)
			{
				page.clickOnCompleteHiring(i);
				page.setupcompletehiringCase2(i);
			}
			
		}catch(Exception e) {
			getScreenshot("setupCompleteHiringWithoutOfferCase2_2");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify setup complete hiring with onbaord now for Prospect EE", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For setup complete hiring with i will do it later option for Prospect EE is Completed")
	public void setupCompleteHiringWithoutOfferCase3(String Environment) throws InterruptedException   {
		createNode("setupCompleteHiringWithoutOfferCase3");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			//Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			page.reachProspectTab();
			for(int i=4;i<5;i++)
			{
				page.clickOnCompleteHiring(i);
				page.setupcompletehiringCase3(i);
			}
			
		}catch(Exception e) {
			getScreenshot("setupCompleteHiringWithoutOfferCase3");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify setup complete hiring with i will do it later option for Prospect EE", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =7 , description = "Execution For Set up direct Onboard Prospect EE is Completed")
	public void setupDirectOnBoard(String Environment) throws InterruptedException   {
		createNode("setupDirectOnBoard");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.reachProspectTab();
			for(int i=5;i<9;i++)
			{
			  page.clickOnOnBaord(i);
				page.onboardTestCase4(i);
			}
			
		}catch(Exception e) {
			getScreenshot("setupDirectOnBoard");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Direct Onboard a Prospect EE", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For Set up direct Onboard Prospect EE is Completed")
	public void setupDirectOnBoard_1(String Environment) throws InterruptedException   {
		createNode("setupDirectOnBoard2");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			
			page.reachProspectTab();
			for(int i=9;i<10;i++)
			{
			  page.clickOnOnBaord(i);
				page.onboardTestCase5(i);
			}
			
			
		}catch(Exception e) {
			getScreenshot("setupDirectOnBoard");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Direct Onboard a Prospect EE", ExtentColor.RED));

		}
	}
	


}