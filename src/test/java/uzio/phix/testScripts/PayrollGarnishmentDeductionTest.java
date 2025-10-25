package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollAddDeductionsDraftPage;
import uzio.phix.pageObjects.PayrollCompanyDeductionListingPageObjects;
import uzio.phix.pageObjects.PayrollEEContributionAndDeductionPage;
import uzio.phix.pageObjects.PayrollSetupPageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class PayrollGarnishmentDeductionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Garnishment Deuction  Completed")
	public void garnishmentDeduction(String Environment) throws InterruptedException   {
		createNode("GarnishmentDeduction");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollEEContributionAndDeductionPage page = PageFactory.initElements(driver, PayrollEEContributionAndDeductionPage.class);
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				uipage.payrollSetup();
				PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
				function.clickUsingJavascript(paySetup.companyLevelDeductionLink, "Company Deduction");

				
				  int totalDeductions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData", "GarnishmentDeductions").get("Auto Sync").size(); 
				  for(int i =0;i<totalDeductions;i++)
				  { 
					PayrollCompanyDeductionListingPageObjects  deductionList = PageFactory.initElements(driver, PayrollCompanyDeductionListingPageObjects.class);
					PayrollAddDeductionsDraftPage addDeduction = PageFactory.initElements(driver, PayrollAddDeductionsDraftPage.class);
				  deductionList.addDeduction();
				  addDeduction.addDeductionGarnishment(i); 
				  }
				
				String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				boolean flag=page.addDeductionEELevel(userName);
				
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
				getScreenshot("GarnishmentDeduction");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Add  Garnishment Deuction", ExtentColor.RED));

			}
		}
		


	
}