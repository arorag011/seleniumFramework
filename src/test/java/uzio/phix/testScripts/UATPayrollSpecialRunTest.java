package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.UATSpecialPayrollRunPage;
import uzio.phix.utilities.BaseTestClass;


public class UATPayrollSpecialRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Run Special Payroll Completed")
	public void runSpecialPayroll(String Environment) throws InterruptedException   {
		createNode("runSpecialPayroll");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName="uzioemployer55555@mailinator.com";
			String password="Qwerty12";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.INFO, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		UATSpecialPayrollRunPage page = PageFactory.initElements(driver, UATSpecialPayrollRunPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
        NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		
			try {
				uipage.payrollDashboard();
				page.specialPayrollRun();	
				SoftAssert assertion=new SoftAssert();

				
				/*
			    boolean flaggridBeforeValue=page.verifyCapturedGridBeforePayrollRun();
			    
			    if (flaggridBeforeValue) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid Before PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify Captured Grid Before PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flaggridBeforeValue, "");
			    */
			    
				 page.clickOnContinueButton();
                Thread.sleep(5000);
			    
			    boolean flaggridAfterRun=page.verifyGridAfterPayrollRun();
			    
			    if (flaggridAfterRun) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid After PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  after  PayrollRun ", ExtentColor.GREEN));

				}
			    
			    assertion.assertTrue(flaggridAfterRun,"");

			    boolean flagallTaxes=page.verifyAllTaxes();
			    
			    if (flagallTaxes) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid for All Taxes after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for All Taxes after  PayrollRun ", ExtentColor.GREEN));

				}
			    
			    assertion.assertTrue(flagallTaxes,"");

			    boolean flagliablities=page.verifyamountLiabilities_Special();
			    if (flagliablities) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Liabilities after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Liabilities after  PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flagliablities,"");

			    boolean flagamountCalculated=page.verifydebitAmountCalculated();
			    if (flagamountCalculated) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Debit Amount after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Debit Amount after  PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flagamountCalculated,"");

			    boolean flagPayrollTotal=page.verifyPayrollTotal();
			    if (flagPayrollTotal) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Total after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Total after  PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flagPayrollTotal,"");

			    boolean flagPayrollCost=page.verifyDebit_SpecialAndPayrollCost();
			    if (flagPayrollCost) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Cost and Net Pay after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Cost and Net Pay after  PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flagPayrollCost,"");
			    


				 
				lastpage.clickonApprovePayroll();
    			 lastpage.clickonYesButton();
					Thread.sleep(7000);
				  page.lastPayrollRun();
			}catch(Exception e) {
				getScreenshot("runSpecialPayroll");
				childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Download and verify Payroll report", ExtentColor.RED));

			}
		}
		


	
}