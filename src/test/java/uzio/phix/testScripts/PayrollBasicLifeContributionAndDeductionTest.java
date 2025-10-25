package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollEEContributionAndDeductionPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollBasicLifeContributionAndDeductionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Add Deuction And Contribution For Basic Life proposal Completed")
	public void deuctionAndContributionAtCompanyLevel(String Environment) throws InterruptedException   {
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
				
				page.adddeductionAndContributionBasicLife();
				
			}catch(Exception e) {
				getScreenshot("deuctionAndContributionAtCompanyLevel");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Add Deuction And Contribution At Company Level", ExtentColor.RED));

			}
		}
		


	
}