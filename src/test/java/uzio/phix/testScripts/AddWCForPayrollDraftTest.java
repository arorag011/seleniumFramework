package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddWorkerCompensationPage;
import uzio.phix.utilities.BaseTestClass;


public class AddWCForPayrollDraftTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Worker compensation Completed")
	public void addworkerComensationDetails(String Environment) throws InterruptedException   {
		createNode("AddWorkerCompensation");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddWorkerCompensationPage page = PageFactory.initElements(driver, AddWorkerCompensationPage.class);
		
			try {
				page.addWorkerCompCodeForPayrollDraft();
			   	page.addworkerCompForEEAiken(Environment);			
			}catch(Exception e) {
				getScreenshot("AddWorkerCompensation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Enter Data for Worker Compensation Page", ExtentColor.RED));

			}
		}
		


	
}