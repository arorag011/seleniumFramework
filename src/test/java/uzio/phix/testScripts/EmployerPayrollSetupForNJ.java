package uzio.phix.testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployerHomePageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollAddCompanyEarningPageObjects;
import uzio.phix.pageObjects.PayrollAddContributionPageObjects;
import uzio.phix.pageObjects.PayrollAddDeductionsPageObjects;
import uzio.phix.pageObjects.PayrollCompanyBankInfoPageObjects;
import uzio.phix.pageObjects.PayrollCompanyContributionListingPage;
import uzio.phix.pageObjects.PayrollCompanyDeductionListingPageObjects;
import uzio.phix.pageObjects.PayrollCompanyEarningListPageObjects;
import uzio.phix.pageObjects.PayrollCompanyInfoPageObjects;
import uzio.phix.pageObjects.PayrollEEStateTaxWithHoldingPage;
import uzio.phix.pageObjects.PayrollERCalendarSetupPage;
import uzio.phix.pageObjects.PayrollEmployeeDirectdepPageObjects;
import uzio.phix.pageObjects.PayrollEmployeeListingPageObject;
import uzio.phix.pageObjects.PayrollFederalCompanySetupPageObject;
import uzio.phix.pageObjects.PayrollHistoryPageObjects;
import uzio.phix.pageObjects.PayrollInitializerPageObjects;
import uzio.phix.pageObjects.PayrollNJStateTaxInfoPageObjects;
import uzio.phix.pageObjects.PayrollSetupPageObjects;
import uzio.phix.pageObjects.PayrollWithHoldingInformationPageObjects;
import uzio.phix.pageObjects.PayrollWorkersCompensationPageObjects;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

/**
 * This class contains all the logic written for employer payroll setup pages
 * 
 * @author anil.mishra
 *
 */

public class EmployerPayrollSetupForNJ extends BaseTestClass {
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Setting up company level earnings, deductions and contributions.")
	public void PayrollCompanyLevelSetup(String Environment) throws InterruptedException   {
		createNode("PayrollCompanyLevelSetupForNJ");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		erHome.navigateToPayrollInitializer();
		PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		startPayroll.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
		//Adding company level earnings
		  paySetup.clickOnEnterCompanyLevelEarningButton(); 
		  int totalEarnings = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelEarnings").get("EarningType").size(); 
		  for(int i = 0;i<totalEarnings;i++) {
		  PayrollCompanyEarningListPageObjects compEarning =PageFactory.initElements(driver, PayrollCompanyEarningListPageObjects.class);
		  PayrollAddCompanyEarningPageObjects addCompEarning = PageFactory.initElements(driver, PayrollAddCompanyEarningPageObjects.class);
		  compEarning.addEarnings(); 
		  addCompEarning.addEarning(i);           
		  try {
		  Assert.assertEquals(compEarning.successMessage(), "Company earning saved successfully."); 
		  }
		  catch(AssertionError e) {
		  getScreenshot("SuccessMessageEarnings"); childTest.log(Status.WARNING, MarkupHelper.createLabel("Success Message is incorrect in earnings list",ExtentColor.RED));
		  
		  }
		  }
		  PayrollCompanyEarningListPageObjects compEarning = PageFactory.initElements(driver, PayrollCompanyEarningListPageObjects.class);
		 compEarning.doneWithTheSetup(); 

		paySetup.clickOnEnterCompanyLevelDeductionButton();
		
		
		  int totalDeductions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData", "CompanyLevelDeductions").get("Auto Sync").size(); 
		  for(int i =0;i<totalDeductions;i++)
		  { 
			PayrollCompanyDeductionListingPageObjects  deductionList = PageFactory.initElements(driver, PayrollCompanyDeductionListingPageObjects.class);
		  PayrollAddDeductionsPageObjects addDeduction = PageFactory.initElements(driver, PayrollAddDeductionsPageObjects.class);
		  deductionList.addDeduction();
		  addDeduction.addDeduction(i); 
		  try {                                               
		  Assert.assertEquals(deductionList.successMessage(),"Company deduction added successfully.");
		  }
		  catch(AssertionError e) {
		  getScreenshot("SuccessMessageDeductions"); childTest.log(Status.WARNING, MarkupHelper.createLabel("Success Message is incorrect in deduction list", ExtentColor.RED));
		  
		  } 
		  } 
		  PayrollCompanyDeductionListingPageObjects deductionList = PageFactory.initElements(driver,PayrollCompanyDeductionListingPageObjects.class);
		  deductionList.doneWithDeductionSetup();
		  try {
		  Assert.assertTrue(paySetup.checkTickMarkClassName("Company deduction setup completed.") ); 
		  
		  }
		  catch(AssertionError e)
		  {
		   getScreenshot("CompanyDeductions");
		  childTest.log(Status.FAIL,
		  MarkupHelper.createLabel("company deductions are not ticked",
		  ExtentColor.RED)); }
		  
		//Adding company level contribution
		int totalContributions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelContributions").get("ContributionName").size();
		PayrollCompanyContributionListingPage contributionList = PageFactory.initElements(driver, PayrollCompanyContributionListingPage.class);

		contributionList.contributionStartLink();
		for(int i =0;i<totalContributions;i++) {
			
			contributionList.addContribution();
			PayrollAddContributionPageObjects addContributions = PageFactory.initElements(driver, PayrollAddContributionPageObjects.class);
			addContributions.addContribution(i);
			try {
				Assert.assertEquals(contributionList.successMessage(), "Company contribution Added successfully.");
			}catch(AssertionError e) {
				getScreenshot("SuccessMessageContribution");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Success Message is incorrect in Contribution list", ExtentColor.RED));	
			}
		}
		contributionList.doneWithSetup();
		try {
			Assert.assertTrue(paySetup.checkTickMarkClassName("Company contribution setup completed."));
		}catch(AssertionError e){
			getScreenshot("CompanyDeductions");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("company contributions are not ticked", ExtentColor.RED));
		}

	}
	

	@Test(priority = 2, description= "Setting up employee payroll setup for each employee and assigning earrnings to every employee based on data provided through excel sheets")
	@Parameters("Environment")
	public void setupEmployeePayroll(String Environment) throws InterruptedException {
		createNode("setupEmployeePayrollForNJ");
		try {
			NewUIUXPayrollPage newuiPage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			newuiPage.moveFromCSRToER(Environment);
			PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
			paySetup.clickOnEmployeesPayrollSetupButton();
			List<String> employeelist = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior2020").get("Employee Name");
			for(int i=0;i<employeelist.size();i++)
			{
				PayrollEmployeeListingPageObject empList = PageFactory.initElements(driver, PayrollEmployeeListingPageObject.class);
				empList.setupEmployeePayroll(employeelist.get(i));
				PayrollWithHoldingInformationPageObjects withHolding = PageFactory.initElements(driver, PayrollWithHoldingInformationPageObjects.class);
				withHolding.addPriorFedWithholdingData(i);
				withHolding.addCurrentFedTaxWithholdingData(i);
				withHolding.saveTaxWithHoldingPage();
				
				PayrollEEStateTaxWithHoldingPage stateTax = PageFactory.initElements(driver, PayrollEEStateTaxWithHoldingPage.class);
				stateTax.navigateTostatetaxwithholding();
				stateTax.clickOnsaveButton();
				Thread.sleep(2000);
				withHolding.setSOCCodeAndnavigateToPaymentMethod();
				PayrollEmployeeDirectdepPageObjects directDep = PageFactory.initElements(driver, PayrollEmployeeDirectdepPageObjects.class);
				directDep.setupPaymentMethod(i);
				Thread.sleep(12000);
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				WebElement cancelbutton=driver.findElement(By.xpath("//button[contains(.,'Cancel')]"));
				function.clickUsingJavascript(cancelbutton, "");
				Thread.sleep(15000);
				
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Parameters("Environment")
	@Test(priority = 3, description = "Payroll Calendar Setup")
	public void addPayrollCalender(String Environment)
	{
		createNode("Payroll Calendar Setup For NJ");
		try {
			try {
				EmployerLogin(Environment);
			}catch(InterruptedException e) {
				getScreenshot("EmployerLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
				return;
			}
			EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
			erHome.navigateToPayrollInitializer();
			PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
			startPayroll.navigateToPayrollSetup();
			PayrollERCalendarSetupPage calendarsetup = PageFactory.initElements(driver, PayrollERCalendarSetupPage.class);
			calendarsetup.navigateTopayrollCalendarLink();
			List<String> calendarSize = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "PayrollCalendar").get("PayPeriod");

			for(int i=0;i<calendarSize.size();i++)
			{
			calendarsetup.payrollCalendarSetup(i);
			}
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@Parameters("Environment")
	@Test(priority = 4, description = "Entering company, fed tax, state tax, and company account information")
	public void addInfomationForPayrollSetup(String Environment) throws InterruptedException {
		createNode("addInfomationForPayrollSetupForNJ");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		try {
			EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
			erHome.navigateToPayrollInitializer();
			PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
			startPayroll.navigateToPayrollSetup();
		
			PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
			
			//Entering company info
			paySetup.clickOnEnterCompanyInfo();
			PayrollCompanyInfoPageObjects compInfoPage = PageFactory.initElements(driver, PayrollCompanyInfoPageObjects.class);
			compInfoPage.addCompanyInfo("PayrollSetup_CompanyInfoData","PayrollCompanyInfoForNJ");
			//compInfoPage.addSecondWorkLocationData("EmployerCreationData_SecondaryWorkLocation","MO Secondary Work Location");
			compInfoPage.clickOnSaveButton();
			
			/*
			 * try { Assert.assertTrue(paySetup.
			 * checkTickMarkClassName("Company address information saved successfully."));
			 * }catch(AssertionError e){ getScreenshot("CompanyInfo");
			 * childTest.log(Status.FAIL,
			 * MarkupHelper.createLabel("company info is not ticked", ExtentColor.RED)); }
			 */
    

			//Entering federal tax info
			paySetup.clickOnEnterFederalTaxInfoButton();
			PayrollFederalCompanySetupPageObject fedSetup = PageFactory.initElements(driver, PayrollFederalCompanySetupPageObject.class);
			fedSetup.addFedData(Environment);
			/*
			 * try { Assert.assertTrue(paySetup.
			 * checkTickMarkClassName("Federal Taxation Information updated successfully."))
			 * ; }catch(AssertionError e){ getScreenshot("FederalTaxInfo");
			 * childTest.log(Status.FAIL,
			 * MarkupHelper.createLabel("Fedral tax info is not ticked", ExtentColor.RED));
			 * }
			 */

			//Entering workers comp
			paySetup.clickOnWorkersCompButton();
			PayrollWorkersCompensationPageObjects workerCompPage = PageFactory.initElements(driver, PayrollWorkersCompensationPageObjects.class);
			workerCompPage.clickOnDoneWithSetup();
			
			try {
				Assert.assertTrue(paySetup.checkTickMarkClassName("Company Workers' Compensation setup completed."));
			}catch(AssertionError e){
				getScreenshot("FederalTaxInfo");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Workers comp is not ticked", ExtentColor.RED));
			}
			//Entering state tax info
			paySetup.clickOnEnterStateTaxInfoButton();
			Thread.sleep(3000);
			PayrollNJStateTaxInfoPageObjects stateTaxSetup = PageFactory.initElements(driver, PayrollNJStateTaxInfoPageObjects.class);
			stateTaxSetup.addStateTaxInfo();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Parameters("Environment")
	@Test(priority = 5, description = "Adding company account info")
	public void addCompanyBankDetails(String Environment) throws InterruptedException {
		createNode("addCompanyBankDetailsForNJ");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		erHome.navigateToPayrollInitializer();
		PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		startPayroll.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);

		//Entering company bank account info
		paySetup.clickOnSetupCompanyBankAccountButton();
		PayrollCompanyBankInfoPageObjects companyBankInfo = PageFactory.initElements(driver, PayrollCompanyBankInfoPageObjects.class);
		companyBankInfo.addCompanyAccountInfo();
	}
	
	
	
	@Parameters("Environment")
	@Test(priority = 6, description = "Entering prior payroll data")
	public void priorPayrollSetup(String Environment) throws InterruptedException {
		createNode("priorPayrollSetupForNJ");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EmployerHomePageObjects erHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
		erHome.navigateToPayrollInitializer();
		PayrollInitializerPageObjects startPayroll = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
		startPayroll.navigateToPayrollSetup();
		PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
		paySetup.clickOnPriorPayRollHistoryButton();
		PayrollHistoryPageObjects priorPayroll = PageFactory.initElements(driver, PayrollHistoryPageObjects.class);
		priorPayroll.submit();
	}
}