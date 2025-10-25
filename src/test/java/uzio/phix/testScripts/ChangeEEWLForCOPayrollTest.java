package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.ChangeCoWLForEEPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationCOPage;
import uzio.phix.pageObjects.PayrollRunIndividualEECOPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ChangeEEWLForCOPayrollTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Changing EE6 WL For CO State Completed")
	public void changeEE6ELForCO(String Environment) throws InterruptedException   {
		createNode("changeEE6ELForCO");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ChangeCoWLForEEPage page = PageFactory.initElements(driver, ChangeCoWLForEEPage.class);
		PayrollRunGridVerificationCOPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationCOPage.class);
		PayrollRunIndividualEECOPage indivdualpage = PageFactory.initElements(driver, PayrollRunIndividualEECOPage.class);

			try {
				
				page.cancelPayroll();
				page.clickOnEmployeesMenu();
				page.changeWLForEE6(Environment);
				page.PayrollAndStartRegularPayroll();
				page.deslectAllHeaderCheckbox();
				String ee6=Reusables.DevPropReader("EEUSERNAME_EIGHT", Environment);
				page.selectEmployeeCheckbox(ee6);
				page.modifyEmployee6RegularPayType();
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				indivdualpage.clickuserNameLink(ee6);
				page.validateFirstIterationOPTTaxForERAndEE();
				indivdualpage.clickonBackButton();
				indivdualpage.clickonBackButton();
               page.modifyseconditerationEmployee6RegularPayType();
             	mainpage.clickOnContinueButton();
			    mainpage.clickOnContinueButton();
				indivdualpage.clickuserNameLink(ee6);
			   	page.validateSecondIterationOPTTaxForERAndEE();		
			}catch(Exception e) {
				getScreenshot("changeEE6ELForCO");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee census  ", ExtentColor.RED));

			}
		}
		


	
}