package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.TimeTrackingFunctionalPage;
import uzio.phix.utilities.BaseTestClass;


public class TimeTrackingFunctionalTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Job Code sucessfully Completed")
	public void addingjobCode(String Environment) throws InterruptedException   {
		createNode("addingjobCode");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		NewERCreationPage newERpage = PageFactory.initElements(driver, NewERCreationPage.class);


				try {
					newERpage.addJobCode();
					
			   				
			}catch(Exception e) {
				getScreenshot("addingjobCode");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Add Job Code!! ", ExtentColor.RED));

			}
		}

	
	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Assign JOb Code To Alll EE sucessfully Completed")
	public void assignJobCodeToAllEE(String Environment) throws InterruptedException   {
		createNode("assignJobCodeToAllEE");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
					page.assignedJobCodeToAllEE();
					
				
			   				
			}catch(Exception e) {
				getScreenshot("assignJobCodeToAllEE");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Assign Job Code To All EE! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	
	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Time Tracking Setup OT Creation,Updation and Deletetion sucessfully Completed")
	public void timeTrackingSetup(String Environment) throws InterruptedException   {
		createNode("timeTrackingSetup");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
					page.timetrackingSetupCreateDeleteAndUpdateOTRule();
					
			   				
			}catch(Exception e) {
				getScreenshot("timeTrackingSetup");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create timetracking Setup!! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Setting time Entry  sucessfully Completed")
	public void addTimeEntry(String Environment) throws InterruptedException   {
		createNode("addTimeEntry");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
					page.addTimeEntry();
				   
				
			   				
			}catch(Exception e) {
				getScreenshot("addTimeEntry");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add time entry!! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	
	
	
	
	

	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For check time entry and payroll hours sucessfully Completed")
	public void testTimeEntryAndHours(String Environment) throws InterruptedException   {
		createNode("testTimeEntryAndHours");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
				    page.checkTimeEntryAndShowPayrollHouurs();
				
			   				
			}catch(Exception e) {
				getScreenshot("testTimeEntryAndHours");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to check time entry and payroll hours! ", ExtentColor.RED));

			}
		}
	
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For checking validation message sucessfully Completed")
	public void checkAllValidationAndErrorMessage(String Environment) throws InterruptedException   {
		createNode("checkAllValidationAndErrorMessage");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
					page.checkAllValidationMessage();
				
			   				
			}catch(Exception e) {
				getScreenshot("checkAllValidationAndErrorMessage");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Checking validation message!! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For checking OT And DOT Effect sucessfully Completed")
	public void validateOTAndDOTTimeTrackingEffect(String Environment) throws InterruptedException   {
		createNode("validateOTAndDOTTimeTrackingEffect");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		TimeTrackingFunctionalPage page = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);


				try {
					page.validateOTAndDOTEffect();
				
			   				
			}catch(Exception e) {
				getScreenshot("validateOTAndDOTTimeTrackingEffect");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Check OT And DOT Effect! ", ExtentColor.RED));

			}
		}
	
	
	
	
	
	
	

}