package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollCLLevelEarningTimeOffPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollCLLevelEarningForTimeOffTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding earning at CL Level Completed")
	public void addearningatCLLevel(String Environment) throws InterruptedException   {
		createNode("Adding earning at CL Level");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollCLLevelEarningTimeOffPage page = PageFactory.initElements(driver, PayrollCLLevelEarningTimeOffPage.class);
		
			try {

				boolean flag=page.addEarningCLLevel();
				if(flag)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("sucessfully completed to add earning For employer", ExtentColor.GREEN));

				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add earning For employer", ExtentColor.RED));
	                Assert.assertTrue(false);
				}
			}
				
			catch(Exception e) {
				getScreenshot("addearningatCLLevel");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add earning For employer", ExtentColor.RED));

			}
		}
		


	
}