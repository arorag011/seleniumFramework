package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.ProductionPayrollRegularRunPage;
import uzio.phix.pageObjects.ProductiondownloadCheckAndPaystubPage;
import uzio.phix.utilities.BaseTestClass;


public class ProductionRegularPayrollRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Run Regular Payroll for All state And Verify taxes and pages rendered successfully Completed")
	public void verifyPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Grid");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionPayrollRegularRunPage page = PageFactory.initElements(driver, ProductionPayrollRegularRunPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			try {
				SoftAssert assertion=new SoftAssert();
				uipage.payrollDashboard();
				Thread.sleep(3000);
				page.clickOnStartRegularPayroll();
				uipage.clickGotItButton();
				page.cancelPayrollAndverifyPage();
				page.clickOnStartRegularPayroll();
				uipage.clickGotItButton();
				/*
			    boolean flaggridBeforeValue=page.verifyCapturedGridBeforePayrollRun();
			    
			    if (flaggridBeforeValue) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid Before PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify Captured Grid Before PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flaggridBeforeValue, "");
			    */
				uipage.uploadEarningTemplate(Environment);
				 uipage.validateuploadedEarningData();
				 page.clickOnContinueButton();
				 Thread.sleep(3000);
				 page.clickOnContinueButton();

			    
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

			    boolean flagliablities=page.verifyamountLiabilities();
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

			    boolean flagPayrollCost=page.verifyDebitAndPayrollCost();
			    if (flagPayrollCost) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Cost and Net Pay after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Cost and Net Pay after  PayrollRun ", ExtentColor.GREEN));

				}
			    assertion.assertTrue(flagPayrollCost,"");
			    
			    page.cancelLastPayrollAndverifyPage();
				page.clickOnStartRegularPayroll();
				uipage.clickGotItButton();
				 page.clickOnContinueButton();
				 page.clickOnContinueButton();
				 
				lastpage.clickonApprovePayroll();
    			 lastpage.clickonYesButton();
    			 ProductiondownloadCheckAndPaystubPage uiprodpage = PageFactory.initElements(driver, ProductiondownloadCheckAndPaystubPage.class);
				 uiprodpage.downloadBlankCheckStub();
				 page.lastPayrollRun();
					
				
			   
			    
				
			}catch(Exception e) {
				getScreenshot("PayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Payroll Grid ", ExtentColor.RED));

			}
		}
		


	
}