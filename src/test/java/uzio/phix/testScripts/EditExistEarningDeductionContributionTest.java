package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollEEContributionAndDeductionPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;

/**
 * This class contains all the logic written for employer payroll setup pages
 * 
 * @author anil.mishra
 *
 */

public class EditExistEarningDeductionContributionTest extends BaseTestClass {
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Edit existing earnings, deductions and contributions is Completed")
	public void editExistEarningDeductionContr(String Environment) throws InterruptedException   {
		createNode("editExistEarningDeductionContribution");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		try {
			PayrollEEContributionAndDeductionPage page = PageFactory.initElements(driver, PayrollEEContributionAndDeductionPage.class);
			String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
			page.EditEarningDeductioncontributionEELevel(ee1);
			page.validateDeleteEaringSceanrio(ee1);
			page.addEarningDeductioncontributionEELevel(ee1);
		}catch(Exception e) {
			getScreenshot("editExistEarningDeductionContribution");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Edit Earning, Deuction,Contributiontion After Draft Payroll", ExtentColor.RED));

		}
		
	}
	

}