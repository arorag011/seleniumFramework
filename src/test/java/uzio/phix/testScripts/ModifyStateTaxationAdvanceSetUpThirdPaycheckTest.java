package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.ModifyStateTaxationAdvanceSetUpPage;
import uzio.phix.utilities.BaseTestClass;


public class ModifyStateTaxationAdvanceSetUpThirdPaycheckTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Modifying state taxation  Completed")
	public void modifyStateTaxation(String Environment) throws InterruptedException   {
		createNode("modifyStateTaxation");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ModifyStateTaxationAdvanceSetUpPage page = PageFactory.initElements(driver, ModifyStateTaxationAdvanceSetUpPage.class);
		page.modifyAdvanceSetUpForThirdPaycheck();
		
			try {
			}catch(Exception e) {
				getScreenshot("AddWorkerCompensation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to state taxation Page", ExtentColor.RED));

			}
		}
		


	
}