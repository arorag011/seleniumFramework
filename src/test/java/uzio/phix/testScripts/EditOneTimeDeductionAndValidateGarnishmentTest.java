package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EditOneTimeDeductionPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunIndividualEEAZPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class EditOneTimeDeductionAndValidateGarnishmentTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Add Deuction And Contribution At EE Level Completed")
	public void editOneTimeDeduction(String Environment) throws InterruptedException   {
		createNode("editOneTimeDeduction");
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
				EditOneTimeDeductionPage page = PageFactory.initElements(driver, EditOneTimeDeductionPage.class);

					uipage.payrollDashboard();
					pagenew.clickonresumeRegularPayrollBtn();
					uipage.clickGotItButton();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				
				page.editOneTimeDeductionAndVerify();
				page.verifyGarnishment();
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				
				String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				page.verifyOneTimeDeduction(ee1);
				
				
			}catch(Exception e) {
				getScreenshot("editOneTimeDeduction");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To verify and Edit One time deduction Amount", ExtentColor.RED));

			}
		}
		


	
}