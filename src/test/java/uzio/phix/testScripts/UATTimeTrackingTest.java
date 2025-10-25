package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.ProductionTimeTrackingPage;
import uzio.phix.pageObjects.TimeTrackingFunctionalPage;
import uzio.phix.utilities.BaseTestClass;


public class UATTimeTrackingTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Time Tracking Functionality successfully Completed")
	public void timeTrackingByEmployerAdmin(String Environment) throws InterruptedException   {
		createNode("timeTrackingByEmployerAdmin");
		
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
		TimeTrackingFunctionalPage timetrackingPage = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);
        NewERCreationPage newERpage=PageFactory.initElements(driver, NewERCreationPage.class);


		try {
			newERpage.addJobCode();
			timetrackingPage.assignedJobCodeToAllEE();
			timetrackingPage.createTimetrackingSetup();
		    page.addTimeEntryUAT();
			page.modifiedEntry();
		    page.deleteTimeEntry();
			page.downloadAndVerifyReport();
			page.approveAllemployeeHoursinUAT();
			page.syncPayroll();
			    
			}catch(Exception e) {
				getScreenshot("timeTrackingByEmployerAdmin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Time Off By employer admin ", ExtentColor.RED));

			}
		}
		


}