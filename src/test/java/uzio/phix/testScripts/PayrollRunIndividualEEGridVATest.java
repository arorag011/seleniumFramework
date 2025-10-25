package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunIndividualEEVAPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollRunIndividualEEGridVATest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify individual EE Payroll Grid For VA Completed")
	public void verifyEEPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Individual Employee Grid For VA");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunIndividualEEVAPage page = PageFactory.initElements(driver, PayrollRunIndividualEEVAPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {
				uipage.payrollDashboard();
				page.clickonresumeRegularPayrollBtn();
				uipage.clickGotItButton();
				PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				String ee1=Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
				String ee2=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				String ee3=Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
				String ee4=Reusables.DevPropReader("EEUSERNAME_THIRD", Environment);
				String ee5=Reusables.DevPropReader("EEUSERNAME_FIFTH", Environment);
				SoftAssert assertion=new SoftAssert();
				page.clickuserNameLink(ee1);				
				boolean flagEE1=page.individuallEE1gridverification();
			    
			    if (flagEE1) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee1+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee1+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE1, "");
			    
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee2);
			    
			    
             boolean flagEE2=page.individuallEE2gridverification();
			    
			    if (flagEE2) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee2+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee2+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE2, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee3);
			    
                boolean flagEE3=page.individuallEE3gridverification();
			    
			    if (flagEE3) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee3+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee3+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE3, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee4);
			    
           boolean flagEE4=page.individuallEE4gridverification();
			    
			    if (flagEE4) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee4+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee4+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE4, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee5);
			    
			    
          boolean flagEE5=page.individuallEE5gridverification();
			    
			    if (flagEE5) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee5+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee5+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE5, "");
			    
			    uipage.clickOnRegularPayrollSummary();
			    page.clickonNextLink();
			    page.clickuserNameLink("Steve Smith");
              boolean flagEE6=page.individuallEE6gridverification();
			    
			    if (flagEE6) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For Steve Smith ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For Steve Smith  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE5, "");
			    
			   				
			}catch(Exception e) {
				getScreenshot("verifyEEPayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Payroll Grid For VA", ExtentColor.RED));

			}
		}
		


	
}