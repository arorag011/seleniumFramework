package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.ModifyMAStateTaxationAdvanceSetUpPage;
import uzio.phix.utilities.BaseTestClass;


public class ModifyMAStateTaxationAdvanceSetUpSecondPaycheckTest extends BaseTestClass {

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
		ModifyMAStateTaxationAdvanceSetUpPage page = PageFactory.initElements(driver, ModifyMAStateTaxationAdvanceSetUpPage.class);
		page.modifyAdvanceSetUpForSecondPaycheck();
		
			try {
			}catch(Exception e) {
				getScreenshot("AddWorkerCompensation");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to state taxation Page", ExtentColor.RED));

			}
		}
		


	
}