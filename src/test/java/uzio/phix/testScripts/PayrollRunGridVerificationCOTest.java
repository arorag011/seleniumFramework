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
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunGridVerificationCOTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Payroll Grid Completed")
	public void verifyPayrollGrid(String Environment) throws InterruptedException   {
		createNode("Verify Payroll Grid");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollRunGridVerificationCOPage page = PageFactory.initElements(driver, PayrollRunGridVerificationCOPage.class);
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {
			SoftAssert assertion=new SoftAssert();
			//Clicking on payroll from menu bar
			uipage.payrollDashboard();
			 Thread.sleep(9000);
			//Clicking on start regular payroll
			String paydate= page.currentPayDate();
			uipage.clickonpayrollSetup();
			List<String> calendarData=ApplicationCommonFunction.getMonthlyTaxCalendar();
			System.out.println((calendarData.contains(paydate)));
				
			uipage.clickonpayrollDashboardonly();
			 page.clickOnStartRegularPayroll();
			 uipage.clickGotItButton();
			
			//Verifying if the grid appeared just after clicking the start regular payroll is showing correct values or not.
			boolean flaggridBeforeValue=page.verifyCapturedGridBeforePayrollRun();
			if (flaggridBeforeValue) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid Before PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Captured Grid Before PayrollRun ", ExtentColor.RED));

			}
			assertion.assertTrue(flaggridBeforeValue, "");


			uipage.updategridEarningUiData();
			

			boolean flagchangedGridValue=page.verifyCapturedGridafterGridValueChanged();

			if (flagchangedGridValue) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid PayrollRun after changed the value on Grid ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Captured Grid PayrollRun after changed the value on Grid ", ExtentColor.RED));

			}
			assertion.assertTrue(flagchangedGridValue,"");
			page.clickOnContinueButton();
			page.clickOnContinueButton();
			
			
			
			if(!(calendarData.contains(paydate)))
			{

			boolean flaggridAfterRun=page.verifyGridAfterPayrollRun();
			if (flaggridAfterRun) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid After PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  after  PayrollRun ", ExtentColor.RED));

			}

			assertion.assertTrue(flaggridAfterRun,"");

			boolean flagallTaxes=page.verifyAllTaxes(paydate,calendarData);

			if (flagallTaxes) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid for All Taxes after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for All Taxes after  PayrollRun ", ExtentColor.RED));

			}

			assertion.assertTrue(flagallTaxes,"");

			boolean flagliablities=page.verifyamountLiabilities();
			if (flagliablities) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Liabilities after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Liabilities after  PayrollRun ", ExtentColor.RED));

			}
			assertion.assertTrue(flagliablities,"");

			boolean flagamountCalculated=page.verifydebitAmountCalculated();
			if (flagamountCalculated) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Debit Amount after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Debit Amount after  PayrollRun ", ExtentColor.RED));

			}
			assertion.assertTrue(flagamountCalculated,"");

			boolean flagPayrollTotal=page.verifyPayrollTotal();
			if (flagPayrollTotal) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Total after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Total after  PayrollRun ", ExtentColor.RED));

			}
			assertion.assertTrue(flagPayrollTotal,"");

			boolean flagPayrollCost=page.verifyDebitAndPayrollCost();
			if (flagPayrollCost) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Cost and Net Pay after PayrollRun ", ExtentColor.GREEN));

			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Cost and Net Pay after  PayrollRun ", ExtentColor.RED));

			}
			assertion.assertTrue(flagPayrollCost,"");
			}
			else
			{
				


				boolean flaggridAfterRun=page.verifyMonthlyGridAfterPayrollRun();
				if (flaggridAfterRun) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid After PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  after  PayrollRun ", ExtentColor.RED));

				}

				assertion.assertTrue(flaggridAfterRun,"");

				boolean flagallTaxes=page.verifyMonthlyAllTaxes(paydate,calendarData);

				if (flagallTaxes) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid for All Taxes after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for All Taxes after  PayrollRun ", ExtentColor.RED));

				}

				assertion.assertTrue(flagallTaxes,"");

				boolean flagliablities=page.verifyamountLiabilities();
				if (flagliablities) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Liabilities after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Liabilities after  PayrollRun ", ExtentColor.RED));

				}
				assertion.assertTrue(flagliablities,"");

				boolean flagamountCalculated=page.verifyMonthlydebitAmountCalculated();
				if (flagamountCalculated) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Debit Amount after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Debit Amount after  PayrollRun ", ExtentColor.RED));

				}
				assertion.assertTrue(flagamountCalculated,"");

				boolean flagPayrollTotal=page.verifyMonthlyPayrollTotal();
				if (flagPayrollTotal) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Total after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Total after  PayrollRun ", ExtentColor.RED));

				}
				assertion.assertTrue(flagPayrollTotal,"");

				boolean flagPayrollCost=page.verifyDebitAndPayrollCost();
				if (flagPayrollCost) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Cost and Net Pay after PayrollRun ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Cost and Net Pay after  PayrollRun ", ExtentColor.RED));

				}
				assertion.assertTrue(flagPayrollCost,"");
								
			}
		}catch(Exception e) {
			getScreenshot("PayrollGrid");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Verify Payroll Grid ", ExtentColor.RED));

		}
	}




}