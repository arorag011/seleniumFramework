package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.DeletePayrollPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.EmployerHomePageObjects;
import uzio.phix.pageObjects.PayrollHistoryPageObjects;
import uzio.phix.pageObjects.PayrollInitializerPageObjects;
import uzio.phix.pageObjects.PayrollSetupPageObjects;
import uzio.phix.pageObjects.ZOHOUATSanityPage;
import uzio.phix.utilities.BaseTestClass;


public class ZOHODataCleanUpTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For cleaning created ZOHO data Completed")
	public void zohoDataCleanup(String Environment) throws InterruptedException   {
		createNode("zohoDataCleanup");
		
		
			try {
				EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

				String userName="uzioemployer81626@mailinator.com";
				String password="Testing@123";
				eepage.openemployerLoginPage(Environment);
				eepage.employeeOREmployerLoginUsingTestData(userName, password);
			   				
				DeletePayrollPage delpayrollpage=PageFactory.initElements(driver, DeletePayrollPage.class);
				delpayrollpage.deletePayroll(Environment);
				ZOHOUATSanityPage zohopage=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
				zohopage.deleteallOnbaordedEE();
				
			}catch(Exception e) {
				getScreenshot("zohoDataCleanup");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to clean ZOHO data ", ExtentColor.RED));

			}
		}
	
	@Test(priority = 2, description = "Entering prior payroll data")
	public void priorPayrollSetup(String Environment) throws InterruptedException {
		createNode("priorPayrollSetupFor");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		   			
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		erHome.navigateToPayrollInitializer();
		PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		startPayroll.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
		paySetup.clickOnPriorPayRollHistoryButton();
		PayrollHistoryPageObjects priorPayroll = PageFactory.initElements(driver, PayrollHistoryPageObjects.class);
		priorPayroll.submit();
	}
		

	@Parameters("Environment")
	@Test(priority = 3 , description = "Execution For deleting ZOHO Candidates is Completed")
	public void deleteCandidates(String Environment) throws InterruptedException   {
		createNode("deleteCandidates");


		try {
			
			ZOHOUATSanityPage page=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			page.loginInZOHO();
			
			page.deleteCandidate();
			
			page.signoutZOHO();
		}catch(Exception e) {
			getScreenshot("deleteCandidates");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to delete Candidates", ExtentColor.RED));

		}
	}
	
}