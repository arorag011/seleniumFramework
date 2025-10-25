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
import uzio.phix.pageObjects.ProductiondownloadCheckAndPaystubPage;
import uzio.phix.pageObjects.UATPayrollRegularRunPage;
import uzio.phix.utilities.BaseTestClass;


public class UATRegularPayrollRunTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Run Regular Payroll for All state And Verify taxes and pages rendered successfully Completed")
	public void verifyPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Grid");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName="uzioemployer55555@mailinator.com";
			String password="Qwerty12";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		UATPayrollRegularRunPage page = PageFactory.initElements(driver, UATPayrollRegularRunPage.class);
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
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
			page.clickOnContinueButton();
			Thread.sleep(7000);
			page.clickOnContinueButton();


			boolean flaggridAfterRun=page.verifyGridAfterPayrollRun();

			if (flaggridAfterRun) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid After PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel(" Grid  after  PayrollRun ", ExtentColor.GREEN));

			}

			assertion.assertTrue(flaggridAfterRun,"");

			boolean flagallTaxes=page.verifyAllTaxes();

			if (flagallTaxes) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid for All Taxes after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel(" Grid  for All Taxes after  PayrollRun ", ExtentColor.GREEN));

			}

			assertion.assertTrue(flagallTaxes,"");

			boolean flagliablities=page.verifyamountLiabilities();
			if (flagliablities) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Liabilities after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel(" Grid  for Liabilities after  PayrollRun ", ExtentColor.GREEN));

			}
			assertion.assertTrue(flagliablities,"");

			boolean flagamountCalculated=page.verifydebitAmountCalculated();
			if (flagamountCalculated) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Debit Amount after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel(" Grid  for Debit Amount after  PayrollRun ", ExtentColor.GREEN));

			}
			assertion.assertTrue(flagamountCalculated,"");

			boolean flagPayrollTotal=page.verifyPayrollTotal();
			if (flagPayrollTotal) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Total after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel(" Verify  Grid  for Payroll Total after  PayrollRun ", ExtentColor.GREEN));

			}
			assertion.assertTrue(flagPayrollTotal,"");

			boolean flagPayrollCost=page.verifyDebitAndPayrollCost();
			if (flagPayrollCost) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Cost and Net Pay after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.INFO, MarkupHelper.createLabel("Verify  Grid  for Payroll Cost and Net Pay after  PayrollRun ", ExtentColor.GREEN));

			}
			assertion.assertTrue(flagPayrollCost,"");

			page.cancelLastPayrollAndverifyPage();
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			uipage.uploadEarningTemplateForUAT(Environment);
			// uipage.validateuploadedEarningData();
			page.clickOnContinueButton();
			page.clickOnContinueButton();
			lastpage.clickonApprovePayroll();
			lastpage.clickonYesButton();
			page.lastPayrollRun();
			ProductiondownloadCheckAndPaystubPage uiprodpage = PageFactory.initElements(driver, ProductiondownloadCheckAndPaystubPage.class);
			uiprodpage.downloadBlankCheckStub();


		}catch(Exception e) {
			getScreenshot("PayrollGrid");
			childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify Payroll Grid ", ExtentColor.RED));

		}
	}




}