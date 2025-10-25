package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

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
import uzio.phix.pageObjects.PayrollFLStateTaxInfoPageObjects;
import uzio.phix.pageObjects.PayrollFederalCompanySetupPageObject;
import uzio.phix.pageObjects.PayrollHistoryPageObjects;
import uzio.phix.pageObjects.PayrollInitializerPageObjects;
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

public class EmployerPayrollSetupForTimeOff extends BaseTestClass {
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Setting up company level earnings, deductions and contributions.")
	public void PayrollCompanyLevelSetup(String Environment) throws InterruptedException   {
		createNode("PayrollCompanyLevelSetupForFL");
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
		 /*
		  try {
		 Assert.assertTrue(paySetup.checkTickMarkClassName("Company earnings setup completed."));
		  }
		  catch(AssertionError e){ 
		  getScreenshot("CompanyEarnings");
		  childTest.log(Status.FAIL, MarkupHelper.createLabel("company earnings are not ticked", ExtentColor.RED));
		  }
		 
		*/
		 


		//Adding company level deduction
		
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
		  ExtentColor.RED)); 
		  }
		  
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
		createNode("setupEmployeePayrollForPA");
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
			Thread.sleep(10000);
			PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
			paySetup.clickOnEmployeesPayrollSetupButton();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData","EEData");

			List<String> employeelist = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_PA").get("Employee Name");
			for(int i=0;i<employeelist.size();i++)
			{
				//List<String> employeelist1 = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_PA").get("Employee Name");

				PayrollEmployeeListingPageObject empList = PageFactory.initElements(driver, PayrollEmployeeListingPageObject.class);
				empList.setupEmployeePayrollWithLastName(map.get("EmailId").get(i));
				PayrollWithHoldingInformationPageObjects withHolding = PageFactory.initElements(driver, PayrollWithHoldingInformationPageObjects.class);
				//withHolding.addPriorFedWithholdingData_Common(i,"FedTaxWithholdingDataPrior_PA");
				withHolding.addCurrentFedTaxWithholdingData_CurrentYear(i,"FedTaxWithholdingDataEff2020_PA");
				
				PayrollEEStateTaxWithHoldingPage stateTax = PageFactory.initElements(driver, PayrollEEStateTaxWithHoldingPage.class);
				stateTax.clickOnsaveButton();
				stateTax.navigateTostatetaxwithholding();
				
				
				withHolding.saveTaxWithHoldingPage();
				//stateTax.clickOnsaveButton();
				Thread.sleep(7000);
				withHolding.setSOCCodeAndnavigateToPaymentMethod();
				PayrollEmployeeDirectdepPageObjects directDep = PageFactory.initElements(driver, PayrollEmployeeDirectdepPageObjects.class);
				directDep.setupPaymentMethod_Common(i,"EmployeePaymentMethods_PA");
				Thread.sleep(2000);
				
				//currently No Need of this code
				/*
				PayrollEmployeeDirectdepPageObjects directDepPage  = PageFactory.initElements(driver, PayrollEmployeeDirectdepPageObjects.class);
				directDepPage.navigateToEarnings();
				List<String> earnings = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeeEarnings").get("Earning Name");
				for (int j=0;j<earnings.size();j++) {
					Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeeEarnings");
					PayrollEmployeeEarningSetupPageObjects employeeEarningsList = PageFactory.initElements(driver, PayrollEmployeeEarningSetupPageObjects.class);
					if(map.get(employeelist.get(i)).get(j).equalsIgnoreCase("No")||map.get(employeelist.get(i)).get(j).equalsIgnoreCase("NA")) {
						continue;
					}else {
						employeeEarningsList.navigateToAddEarningForm();
						PayrollEmployeeAddEarningPageObject addEarningsForEmployee = PageFactory.initElements(driver, PayrollEmployeeAddEarningPageObject.class);
						addEarningsForEmployee.addEarning(employeelist.get(i), j);
						Thread.sleep(1000);
					}
				}
				*/
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				WebElement cancelbutton=driver.findElement(By.xpath("//button[contains(.,'Cancel')]"));
				function.clickUsingJavascript(cancelbutton, "");
				//driver.get(Reusables.DevPropReader("URL", Environment)+"/employer/home#/payroll/employeeListing");
			}

			PayrollEmployeeListingPageObject payrollEmployeeSetup = PageFactory.initElements(driver, PayrollEmployeeListingPageObject.class);
			payrollEmployeeSetup.navigateBackToPayrollSetup();
			try {
				Assert.assertTrue(paySetup.verifySetupMark("Employees Payroll Set up"));
			}catch(AssertionError e){
				getScreenshot("EmployeePayrollSetup");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employees  Payroll Set up is not ticked", ExtentColor.RED));
			}
			/*
			try {
				Assert.assertTrue(paySetup.checkTickMarkClassName("Employees Payroll Set up"));
			}catch(AssertionError e){
				getScreenshot("EmployeePayrollSetup");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employees Payroll Set up is not ticked", ExtentColor.RED));
			}
			*/
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Parameters("Environment")
	@Test(priority = 3, description = "Payroll Calendar Setup")
	public void addPayrollCalender(String Environment)
	{
		createNode("Payroll Calendar Setup For FL");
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
			calendarsetup.payrollCalendarTimeOffSetup(i);
			}
			Thread.sleep(7000);
			PayrollSetupPageObjects paySetup = PageFactory.initElements(driver, PayrollSetupPageObjects.class);
			erHome.navigateToPayrollInitializer();
			Thread.sleep(7000);
			startPayroll.navigateToPayrollSetup();
			Thread.sleep(7000);

			try {
				Assert.assertTrue(paySetup.verifySetupMark("Payroll Calendar"));
			}catch(AssertionError e){
				getScreenshot("EmployeePayrollSetup");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Employees Payroll Calendar is not ticked", ExtentColor.RED));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@Parameters("Environment")
	@Test(priority = 4, description = "Entering company, fed tax, state tax, and company account information")
	public void addInfomationForPayrollSetup(String Environment) throws InterruptedException {
		createNode("addInfomationForPayrollSetupForFL");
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
			compInfoPage.addCompanyInfo("PayrollSetupData","PayrollCompanyInfoForFL");
			compInfoPage.addSecondWorkLocationData("EmployerCreationData","Secondary Work Location");
			compInfoPage.clickOnSaveButton();
			
			try {
				Assert.assertTrue(paySetup.checkTickMarkClassName("Company address information saved successfully."));
			}catch(AssertionError e){
				getScreenshot("CompanyInfo");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("company info is not ticked", ExtentColor.RED));
			}
    

			//Entering federal tax info
			paySetup.clickOnEnterFederalTaxInfoButton();
			PayrollFederalCompanySetupPageObject fedSetup = PageFactory.initElements(driver, PayrollFederalCompanySetupPageObject.class);
			fedSetup.addFedData(Environment);
			try {
				Assert.assertTrue(paySetup.checkTickMarkClassName("Federal Taxation Information updated successfully."));
			}catch(AssertionError e){
				getScreenshot("FederalTaxInfo");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Fedral tax info is not ticked", ExtentColor.RED));
			}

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
			PayrollFLStateTaxInfoPageObjects stateTaxSetup = PageFactory.initElements(driver, PayrollFLStateTaxInfoPageObjects.class);
			stateTaxSetup.addStateTaxInfo();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(erHome.back_button, "");
			try {
				Assert.assertTrue(paySetup.verifyStateTaxInformationTrick("State Taxation Information saved successfully."));
			}catch(AssertionError e){
				getScreenshot("StateTaxInfo");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("State Taxation Information is not ticked", ExtentColor.RED));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Parameters("Environment")
	@Test(priority = 5, description = "Adding company account info")
	public void addCompanyBankDetails(String Environment) throws InterruptedException {
		createNode("addCompanyBankDetailsForFL");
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
		createNode("priorPayrollSetupForFL");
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
		/*
		try {
			Assert.assertTrue(paySetup.checkTickMarkClassName("Prior Payroll History"));
		}catch(AssertionError e) {
			getScreenshot("PriorPayroll");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Prior payroll info is not ticked", ExtentColor.RED));
		}
		*/
	}
}