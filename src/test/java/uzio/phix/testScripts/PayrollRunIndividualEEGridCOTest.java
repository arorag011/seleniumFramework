package uzio.phix.testScripts;

import java.util.List;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationCOPage;
import uzio.phix.pageObjects.PayrollRunIndividualEECOPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollRunIndividualEEGridCOTest extends BaseTestClass {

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
		PayrollRunIndividualEECOPage page = PageFactory.initElements(driver, PayrollRunIndividualEECOPage.class);
		PayrollRunGridVerificationCOPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationCOPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			try {
				uipage.payrollDashboard();
				 Thread.sleep(9000);
				 uipage.clickonpayrollSetup();
				String paydate= mainpage.currentPayDate();
				List<String> calendarData=ApplicationCommonFunction.getMonthlyTaxCalendar();
				uipage.clickonpayrollDashboardonly();
				
				page.clickonresumeRegularPayrollBtn();
				uipage.clickGotItButton();
				mainpage.clickOnContinueButton();
				mainpage.clickOnContinueButton();
				String ee1=Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
				String ee2=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				String ee3=Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
				String ee4=Reusables.DevPropReader("EEUSERNAME_THIRD", Environment);
				String ee5=Reusables.DevPropReader("EEUSERNAME_FIFTH", Environment);
				SoftAssert assertion=new SoftAssert();
				
				if(!(calendarData.contains(paydate)))
				{
				page.clickuserNameLink(ee1);				
				boolean flagEE1=page.individuallEE1gridverification(paydate,calendarData);
			    
			    if (flagEE1) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee1+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee1+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE1, "");
			    
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee2);
			    
			    
             boolean flagEE2=page.individuallEE2gridverification(paydate,calendarData);
			    
			    if (flagEE2) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee2+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee2+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE2, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee3);
			    
                boolean flagEE3=page.individuallEE3gridverification(paydate,calendarData);
			    
			    if (flagEE3) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee3+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee3+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE3, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee4);
			    
           boolean flagEE4=page.individuallEE4gridverification(paydate,calendarData);
			    
			    if (flagEE4) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee4+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee4+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE4, "");
			    uipage.clickOnRegularPayrollSummary();
			    page.clickuserNameLink(ee5);
			    
			    
          boolean flagEE5=page.individuallEE5gridverification(paydate,calendarData);
			    
			    if (flagEE5) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee5+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee5+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE5, "");
			    
				}
				else
				{
					

					page.clickuserNameLink(ee1);				
					boolean flagEE1=page.individuallMonthlyEE1gridverification(paydate,calendarData);
				    
				    if (flagEE1) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee1+" EE ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee1+" EE  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flagEE1, "");
				    
				    uipage.clickOnRegularPayrollSummary();
				    page.clickuserNameLink(ee2);
				    
				    
	             boolean flagEE2=page.individuallMonthlyEE2gridverification(paydate,calendarData);
				    
				    if (flagEE2) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee2+" EE ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee2+" EE  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flagEE2, "");
				    uipage.clickOnRegularPayrollSummary();
				    page.clickuserNameLink(ee3);
				    
	                boolean flagEE3=page.individuallEE3gridverification(paydate,calendarData);
				    
				    if (flagEE3) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee3+" EE ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee3+" EE  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flagEE3, "");
				    uipage.clickOnRegularPayrollSummary();
				    page.clickuserNameLink(ee4);
				    
	           boolean flagEE4=page.individuallMonthlyEE4gridverification(paydate,calendarData);
				    
				    if (flagEE4) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee4+" EE ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee4+" EE  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flagEE4, "");
				    uipage.clickOnRegularPayrollSummary();
				    page.clickuserNameLink(ee5);
				    
				    
	          boolean flagEE5=page.individuallMonthlyEE5gridverification(paydate,calendarData);
				    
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