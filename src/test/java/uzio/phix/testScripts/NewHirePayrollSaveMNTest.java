package uzio.phix.testScripts;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewHirePayrollSavePage;
import uzio.phix.pageObjects.SupplementFlatRateTaxableWagePage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class NewHirePayrollSaveMNTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For New Hire Payroll Saving Completed")
	public void newHirePayrollDataSaving(String Environment) throws InterruptedException   {
		createNode("New Hire Payroll Saving");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		NewHirePayrollSavePage page = PageFactory.initElements(driver, NewHirePayrollSavePage.class);
		SupplementFlatRateTaxableWagePage flatPage = PageFactory.initElements(driver, SupplementFlatRateTaxableWagePage.class);

			try {
				page.clickOnEmployeesMenu();
				
				String ee6=Reusables.DevPropReader("EEUSERNAME_SIXTH", Environment);
				String ee7=Reusables.DevPropReader("EEUSERNAME_SEVENTH", Environment);
				String ee8=Reusables.DevPropReader("EEUSERNAME_EIGHT", Environment);
				page.changeEEWorkLocation(ee8);
				List<String> emprecord=new ArrayList<String>();
				emprecord.add(ee6);
				emprecord.add(ee7);
				page.clickOnEmployeesMenu();
				for(int i=0;i<emprecord.size();i++)
				{
				page.savePayrollPage(emprecord.get(i), i);
				}
				flatPage.clickOnPayrollMainMenu();
				boolean flag=page.verifyEmployeeTaxWithholdingInfo(ee6,ee7);
				 if (flag) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Warning ,State Tax and Federal Tax  For Employee "+ee6+" and "+ee7+"", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Verified ,State Tax and Federal Tax  For Employee "+ee6+" and "+ee7+"", ExtentColor.RED));

					}
					SoftAssert assertion=new SoftAssert();
				    assertion.assertTrue(flag,"");
			}catch(Exception e) {
				getScreenshot("newHirePayrollDataSaving");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Save New Hire Payroll Save Test ", ExtentColor.RED));

			}
		}
		


	
}