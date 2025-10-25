package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollAddCompanyEarningPageDraftPage;
import uzio.phix.pageObjects.PayrollAddDeductionsDraftPage;
import uzio.phix.pageObjects.PayrollCompanyContributionListingDraftPage;
import uzio.phix.pageObjects.PayrollCompanyContributionListingPage;
import uzio.phix.pageObjects.PayrollCompanyDeductionListingPageObjects;
import uzio.phix.pageObjects.PayrollCompanyEarningListPageObjects;
import uzio.phix.pageObjects.PayrollRunGridVerificationNYPage;
import uzio.phix.pageObjects.PayrollSetupPageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

/**
 * This class contains all the logic written for employer payroll setup pages
 * 
 * @author anil.mishra
 *
 */

public class AddEEEarningDeductionContributionTest extends BaseTestClass {
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Adding new  earnings, deductions and contributions After Draft Payroll completed")
	public void addearningdeductionContribution(String Environment) throws InterruptedException   {
		createNode("addearningdeductionContribution");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {
			uipage.payrollDashboard();
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
		
			mainpage.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			mainpage.clickOnContinueButton();
			uipage.clickGotItButton();
			mainpage.clickOnContinueButton();
			uipage.payrollSetupDraftOnly();
			function.moveToElement(paySetup.companyLevelEarningLink, "");
			function.clickUsingJavascript(paySetup.companyLevelEarningLink, "Company Earning");
			//Adding company level earnings
			  int totalEarnings = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelEarnings").get("EarningType").size(); 
			  for(int i = 0;i<totalEarnings;i++) {
			  PayrollCompanyEarningListPageObjects compEarning =PageFactory.initElements(driver, PayrollCompanyEarningListPageObjects.class);
			  PayrollAddCompanyEarningPageDraftPage addCompEarning = PageFactory.initElements(driver, PayrollAddCompanyEarningPageDraftPage.class);
			  compEarning.addEarnings(); 
			  addCompEarning.addEarning(i);           
			  }
		

			//Adding company level deduction
			//erHome.navigateToPayrollInitializer();
			Thread.sleep(7000);
			uipage.mouseoverpayrollSetup();
			function.moveToElement(paySetup.companyLevelDeductionLink, "");
			function.clickUsingJavascript(paySetup.companyLevelDeductionLink, "Company Deduction");

			
			  int totalDeductions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData", "CompanyLevelDeductions").get("Auto Sync").size(); 
			  for(int i =0;i<totalDeductions;i++)
			  { 
				PayrollCompanyDeductionListingPageObjects  deductionList = PageFactory.initElements(driver, PayrollCompanyDeductionListingPageObjects.class);
				PayrollAddDeductionsDraftPage addDeduction = PageFactory.initElements(driver, PayrollAddDeductionsDraftPage.class);
			  deductionList.addDeduction();
			  addDeduction.addDeduction(i); 
			  }
			
			//Adding company level contribution
			// erHome.navigateToPayrollInitializer();
				uipage.mouseoverpayrollSetup();
			 function.moveToElement(paySetup.companyLevelContributionLink, "");

			 function.clickUsingJavascript(paySetup.companyLevelContributionLink, "Company Contribution");

			int totalContributions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelContributions").get("ContributionName").size();
			PayrollCompanyContributionListingPage contributionList = PageFactory.initElements(driver, PayrollCompanyContributionListingPage.class);

			for(int j =0;j<totalContributions;j++) {
				
				contributionList.addContribution();
				PayrollCompanyContributionListingDraftPage addContributions = PageFactory.initElements(driver, PayrollCompanyContributionListingDraftPage.class);
				addContributions.addContribution(j);
			}
		} catch(Exception e) {
			getScreenshot("addearningdeductionContribution");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Add Earning, Deuction,Contributiontion After Draft Payroll", ExtentColor.RED));

		}

	

	}
	}