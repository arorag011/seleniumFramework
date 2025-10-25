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
import uzio.phix.pageObjects.PayrollRunIndividualEEPAPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollRunIndividualEEGridPATest extends BaseTestClass {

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
		PayrollRunIndividualEEPAPage page = PageFactory.initElements(driver, PayrollRunIndividualEEPAPage.class);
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
				String ee8=Reusables.DevPropReader("EEUSERNAME_EIGHT", Environment);
				String ee9=Reusables.DevPropReader("EEUSERNAME_NINTH", Environment);
				String ee10=Reusables.DevPropReader("EEUSERNAME_TEN", Environment);
				String ee11=Reusables.DevPropReader("EEUSERNAME_ELEVEN", Environment);
				String ee12=Reusables.DevPropReader("EEUSERNAME_TWELEVE", Environment);
				String ee13=Reusables.DevPropReader("EEUSERNAME_THIRTEEN", Environment);
				String ee14=Reusables.DevPropReader("EEUSERNAME_FOURTEEN", Environment);
				String ee15=Reusables.DevPropReader("EEUSERNAME_FIFTEEN", Environment);
				
				
				
				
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
				page.clickuserNameLink(ee8);				

             boolean flagEE8=page.individuallEE8gridverification();
			    
			    if (flagEE8) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee8+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee8+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE8, "");
			    
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee9);				

            boolean flagEE9=page.individuallEE9gridverification();
			    
			    if (flagEE9) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee9+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee9+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE9, "");
			    
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee10);				

         boolean flagEE10=page.individuallEE10gridverification();
			    
			    if (flagEE10) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee10+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee10+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE10, "");
			    
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee11);				

                  boolean flagEE11=page.individuallEE11gridverification();
			    
			    if (flagEE11) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee11+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee11+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE11, "");
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee12);				

        boolean flagEE12=page.individuallEE12gridverification();
			    
			    if (flagEE12) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee12+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee12+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE12, "");
			    
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee13);				

          boolean flagEE13=page.individuallEE13gridverification();
			    
			    if (flagEE13) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee13+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee13+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE13, "");
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee14);				

         boolean flagEE14=page.individuallEE14gridverification();
			    
			    if (flagEE14) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee14+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee14+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE14, "");
			    uipage.clickOnRegularPayrollSummary();
				page.clickuserNameLink(ee15);				

         boolean flagEE15=page.individuallEE15gridverification();
			    
			    if (flagEE15) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+ee15+" EE ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+ee15+" EE  ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagEE15, "");
			    
			    
			}catch(Exception e) {
				getScreenshot("PayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}