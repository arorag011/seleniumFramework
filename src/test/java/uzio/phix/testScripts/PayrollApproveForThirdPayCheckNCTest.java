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
import uzio.phix.pageObjects.PayrollApproveForThirdPayCheckNCPage;
import uzio.phix.pageObjects.PayrollReportDownloadWAPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;



	public class PayrollApproveForThirdPayCheckNCTest extends BaseTestClass {
	
		@Parameters("Environment")
		@Test(priority =1 , description = " Approve Payroll  For Third Paycheck Completed")
		public void approvePayrollThirdPaycheck(String Environment) throws InterruptedException   {
			createNode("Approve Payroll For Third Paycheck");
			try {
				EmployerLogin(Environment);
			}catch(InterruptedException e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
				return;
			}
			PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollApproveForThirdPayCheckNCPage thirdPaycheck=PageFactory.initElements(driver, PayrollApproveForThirdPayCheckNCPage.class);
			PayrollRunGridVerificationPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
			PayrollReportDownloadWAPage reportpage = PageFactory.initElements(driver, PayrollReportDownloadWAPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			try {
				   String userNameSix=Reusables.DevPropReader("EEUSERNAME_SIXTH", Environment);
	               reportpage.setPaymentMethodCheck(userNameSix);
					uipage.payrollDashboard();
					thirdPaycheck.clickonStartRegularPayrollButton();
					Thread.sleep(3000);
					runpage.clickOnContinueButton();
					Thread.sleep(3000);
					runpage.clickOnContinueButton();
					Thread.sleep(5000);
					String userName=Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
					thirdPaycheck.clickonFourthUserLink(userName.split(" ")[0].toString());
					boolean taxesUIData=thirdPaycheck.verifyERAndEETaxesUI();
					  if (taxesUIData) {
							childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid for Earning Deduction and Taxes For Employee "+userName+" ", ExtentColor.GREEN));
	
					  } else {
							childTest.log(Status.INFO, MarkupHelper.createLabel("Grid for Earning Deduction and Taxes For Employee "+userName+"  ", ExtentColor.GREY));
	
						}
					  boolean flagEE1=thirdPaycheck.individuallEE1gridverification();
					    
					    if (flagEE1) {
							childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+userName+" EE ", ExtentColor.GREEN));
	
						} else {
							childTest.log(Status.INFO, MarkupHelper.createLabel("Captured Grid After PayrollRun For "+userName+" EE  ", ExtentColor.GREY));
	
						}
					    SoftAssert assertion=new SoftAssert();
					    assertion.assertTrue(flagEE1, "");
					    
					   
					 uipage.clickOnRegularPayrollSummary();
					page.clickonApprovePayroll();
					page.clickonYesButton();
					
				}catch(Exception e) {
					getScreenshot("approvePayrollThirdPaycheck");
					childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Approve Payroll For Third Paycheck ", ExtentColor.RED));
	
				}
			}
			
	
	
		
	}


	
