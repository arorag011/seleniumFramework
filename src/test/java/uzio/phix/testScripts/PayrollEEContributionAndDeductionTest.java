package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollEEContributionAndDeductionPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollEEContributionAndDeductionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Add Deuction And Contribution At EE Level Completed")
	public void deuctionAndContributionAtEE(String Environment) throws InterruptedException   {
		createNode("Add Deuction And Contribution At EE Level");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollEEContributionAndDeductionPage page = PageFactory.initElements(driver, PayrollEEContributionAndDeductionPage.class);
		
			try {
				
				String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				boolean flag=page.addDeductionAndContributionEELevel(userName);
				
				if(flag)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully completed Add Deuction And Contribution At EE Level", ExtentColor.GREEN));

				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Add Deuction And Contribution At EE Level", ExtentColor.RED));
					Assert.assertTrue(false);
				}
				
			}catch(Exception e) {
				getScreenshot("DeductionAndContributionatEELevel");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Add Deuction And Contribution At EE Level", ExtentColor.RED));

			}
		}
		


	
}