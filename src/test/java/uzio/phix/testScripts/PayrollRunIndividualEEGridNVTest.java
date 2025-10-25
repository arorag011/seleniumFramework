package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNVPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollRunIndividualEENVPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollRunIndividualEEGridNVTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify individual EE Payroll Grid Completed")
	public void verifyEEPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Individual Employee Grid");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunIndividualEENVPage page = PageFactory.initElements(driver, PayrollRunIndividualEENVPage.class);
		PayrollRunGridVerificationNVPage page1 = PageFactory.initElements(driver, PayrollRunGridVerificationNVPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {
				
				uipage.payrollSetup();
				Thread.sleep(3000);
				
				String payDate=page1.getPayDateText();
				uipage.payrollSetup();
				page1.clickonPayrollCalendar();
				Thread.sleep(15000);
				page1.clickonPayrollCalendarYear();
				boolean flag=ApplicationCommonFunction.checkQuarterlyTax(payDate);
				
				
				uipage.payrolldashboardLinkOnly();
				Thread.sleep(3000);
				page.clickonresumeRegularPayrollBtn();
				Thread.sleep(3000);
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
				
				if(!flag)
				{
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
				}
			   				
			}catch(Exception e) {
				getScreenshot("PayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}