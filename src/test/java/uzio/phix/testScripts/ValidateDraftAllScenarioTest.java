package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunIndividualEEAZPage;
import uzio.phix.pageObjects.ValidateDraftTestScenarioPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ValidateDraftAllScenarioTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "verification for Earning,deduction snd contribution After Draft Completed")
	public void verifydeductioncontributionandEarning(String Environment) throws InterruptedException   {
		createNode("verifydeductioncontributionandEarning");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
			try {
				NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
				PayrollRunIndividualEEAZPage pagenew = PageFactory.initElements(driver, PayrollRunIndividualEEAZPage.class);
				ValidateDraftTestScenarioPage page = PageFactory.initElements(driver, ValidateDraftTestScenarioPage.class);
				uipage.payrollDashboard();
				pagenew.clickonresumeRegularPayrollBtn();
				uipage.clickGotItButton();
				
				page.verifyRegularWageForAdamEE();
				page.verifyNewAddedEarning();
				
				
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				
				String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				pagenew.clickuserNameLink(ee1);
				page.validateEditedEEEarinngDeductionAndContribution();
				page.validateAddedDraftDeductionAndContribution();
				
			}catch(Exception e) {
				getScreenshot("verifydeductioncontributionandEarning");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify Deduction Contribution And earning", ExtentColor.RED));

			}
		}
		


	
}