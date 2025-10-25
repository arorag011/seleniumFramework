package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class QBOUATSanityPage extends BaseTestClass {



	public static String company1basicPayrolldate="";
	public static String company2advanceddate="";
	public static String company3basicmanagepaycontractordate="";







	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void connectQBO(String Environment)
	{

		try {
			QBOFunctionalityPage qbopage=PageFactory.initElements(driver, QBOFunctionalityPage.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","LoginData");
			String username=map.get("intuit_username").get(0);
			String password=map.get("intuit_password").get(0);
			function.clickUsingJavascript(qbopage.connectbutton, "Connect button");
			function.enterDataUsingwait(qbopage.usernametxtbox, username, ""+username+" entered");
			function.enterDataUsingwait(qbopage.passwordtxbox, password, ""+password+" entered");
			function.clickUsingJavascript(qbopage.signinbutton, "Sign in button");
			Thread.sleep(17000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//h2[contains(.,'Settings')]/button[contains(text(),'Edit')][@title='Edit']")
	public WebElement editbutton;

	@FindBy(xpath = "//label[@class='customRadio active']")
	public WebElement basicsimplemappingrb;

	@FindBy(xpath = "//label[@class='customRadio  offsetT10 active']")
	public WebElement automaticallysyncrb;

	@FindBy(xpath = "//span[@id='journalEntryCriteria-button']/span[2]")
	public WebElement journalentryquickbookonlinedd;

	@FindBy(xpath = "//label[@class='customRadio offsetR10 active']")
	public WebElement enableclasstrackingrb;

	@FindBy(xpath = "//span[@id='tracking-button']/span[2]")
	public WebElement classtrackingenableddd;

	@FindBy(xpath = "//span/span[contains(.,'Work Location')]")
	public WebElement worklocationdd;

	@FindBy(xpath = "//span/span[contains(.,'ClassA')]")
	public WebElement classAdd;

	@FindBy(xpath = "//span/span[contains(.,'ClassB')]")
	public WebElement classBdd;

	@FindBy(xpath = "//div[label[contains(.,'Quickbooks Online Company')]]/input")
	public WebElement quickbooksonlinecompanydisabletxtbox;

	@FindBy(xpath = "//a[contains(.,'Company Mapping')]")
	public WebElement companyMappingLink;

	@FindBy(xpath = "//a[contains(.,'Headquarters')]")
	public WebElement headquartersLink;

	@FindBy(xpath = "//a[contains(.,'Va')]")
	public WebElement vaLink;

	public static String payDateBasicJournalEntry="";
	public static String contractorPayDate="";
	String synchourtime="";


	/**
	 * Summary: This method is used to validate Automation_Company_1 data
	 */
	public void validateComany1MappingData()
	{

		try {
			QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

			function.isElementPresent(qbopage.quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(qbopage.settingslink, "Setting Link");
			function.isElementPresent(qbopage.mappinglink, "Mapping Link");
			function.clickUsingJavascript(editbutton, "Edit button");
			function.isElementPresent(basicsimplemappingrb, "Basic: Simple Mapping, Group by Class or Location");
			function.isElementPresent(automaticallysyncrb, "Automatically sync with QuickBooks Online on payroll approval");
			function.isElementPresent(journalentryquickbookonlinedd, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference. ");
			function.isElementPresent(enableclasstrackingrb, "Have you enabled class tracking or location tracking in your QuickBooks Online account? with Yes radio button");
			function.isElementPresent(classtrackingenableddd, "Select the tracking you have enabled. and selected Class from drop down");
			function.isElementPresent(worklocationdd, "You can map your QuickBooks Online Class to your UZIO departments, divisions, work locations, or work location states. and selected WorkLocation from dropdown");

			function.isElementPresent(classAdd, "UZIO Work Location, CLass A selected for Headerquarters dropdown");
			function.isElementPresent(classBdd, "UZIO Work Location, CLass B selected for Headerquarters dropdown");
			function.isElementPresent(quickbooksonlinecompanydisabletxtbox, "Quickbooks Online Company");




			function.clickUsingJavascript(qbopage.mappinglink, "Mapping Link");

			Map<String, List<String>> map_basic_company=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","Company_Basic_Mapping");
			Map<String, List<String>> map_basic_HQ_mapping=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","Company_Basic_HQ_Mapping");
			Map<String, List<String>> map_basic_VA_mapping=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","Company_Basic_Va_Mapping");


			function.clickUsingJavascript(companyMappingLink, "Company Mapping Link");
			validateBasicCompanyMappingData(map_basic_company);
			function.clickUsingJavascript(headquartersLink, "Headquarters Company  Link");
			validateBasicCompanyMappingData(map_basic_HQ_mapping);
			function.clickUsingJavascript(vaLink, "VA Company  Link");
			validateBasicCompanyMappingData(map_basic_VA_mapping);



		} catch (Exception e) {
			e.printStackTrace();
		}




	}
	public void runSpecialPayroll()
	{
		try {
			SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
			PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();
			payDateBasicJournalEntry=page.specialPayrollRunWithApplyDeduction();	
			System.out.println("PayDate "+payDateBasicJournalEntry);

			int size=driver.findElements(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[6]")).size();
			if(size>0)
			{
				WebElement elementee5=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[6]"));
				WebElement elementee6=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[7]"));
				elementee5.click();
				elementee6.click();
			}

			page.clickOnContinueButton();
			lastpage.clickonApprovePayroll();
			Thread.sleep(7000);
			lastpage.clickonYesButton();
			page.clickOnSkipNowButton();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	@FindBy(xpath = "//button[contains(.,'Sync to QuickBooks Online')]")
	public WebElement syncquickbooksonlinebutton;

	public void clickonSyncQBO()
	{
		PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
		function.clickUsingwait(syncquickbooksonlinebutton, "Sync to QuickBooks Online");
		lastpage.clickonYesButton();

	}

	@FindBy(xpath = "//a[contains(.,'Payroll History')]")
	public WebElement payrollhistorybutton;

	public void validateSyncingQBO()
	{
		NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {
			page.payrollHistory();
			String data=SpecialPayrollRunPage.payperiodBasic.replace("UZIO Special Payroll", "").trim();
			String arr[]=data.split(" ");

			String payperiod=arr[0]+" - "+arr[1];
			WebElement threedotLink=driver.findElement(By.xpath("(//tr[td[contains(.,'"+payperiod+"')]][td[contains(.,'Last Synced at "+ApplicationCommonFunction.getCurrentSystemDate()+"')]][td[contains(.,'"+SpecialPayrollRunPage.paydate+"')]]/td/div/button)[1]"));
			threedotLink.click();
			WebElement payrollview=driver.findElement(By.xpath("(//tr[td[contains(.,'"+payperiod+"')]][td[contains(.,'Last Synced at "+ApplicationCommonFunction.getCurrentSystemDate()+"')]][td[contains(.,'"+SpecialPayrollRunPage.paydate+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'View Payroll')])[1]"));
			function.clickUsingwait(payrollview, " View Payroll");
			WebElement payrollsyncqbo=driver.findElement(By.xpath("//button[contains(.,'Resync to QuickBooks Online')]/following-sibling::div[contains(.,'Last Synced at "+ApplicationCommonFunction.getCurrentSystemDate()+"')]"));
			function.isElementPresent(payrollsyncqbo," Last Synced at "+ApplicationCommonFunction.getCurrentSystemDate()+"");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}









	@FindBy(xpath = "(//input[@aria-label='Report start date'])[1]")
	public WebElement startdatetxtbox;

	@FindBy(xpath = "(//input[@aria-label='Report end date'])[1]")
	public WebElement enddatetxtbox;

	@FindBy(xpath = "(//span[contains(.,'Automation_Basic')])[2]")
	public WebElement automationbasicLink;


	public void scrollJournalentry(String Date)
	{

		try {
			function.enterDataUsingwait(startdatetxtbox, Date, Date);	
			function.enterDataUsingwait(enddatetxtbox, Date, Date);	
			Thread.sleep(7000);
			function.clickUsingwait(journalentryheader, "Journal entry header");
			Thread.sleep(27000);

			A: while(true)
			{
				int size=driver.findElements(By.xpath("//div[contains(text(),'TOTAL')]")).size();

				if(size==0)
				{
					WebElement ele1=driver.findElement(By.xpath("(//div[@class='footerOption'])[3]"));
					function.scrollIntoElement(ele1, "");
					int count=driver.findElements(By.xpath("(//div[a[contains(.,'10/20/2022')]])/following-sibling::div[7]")).size();
					WebElement ele2=driver.findElement(By.xpath("(//div[a[contains(.,'10/20/2022')]])["+count+"]/following-sibling::div[7]"));
					function.scrollIntoElement(ele2, "");
					function.scrollIntoElement(ele1, "");
				}
				else
				{
					WebElement ele1=driver.findElement(By.xpath("//div[contains(text(),'TOTAL')]"));
					function.scrollIntoElement(ele1, "");
					break A;

				}
			}


		} catch (Exception e) {
			e.printStackTrace();

		}


	}


	public void basicCompanyJournalEntryValidation() {
		try {

			
			Map<String, List<String>> map_basic_journal_entry=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","CompanyBasic_JournalEntry");


			QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);
			qbopage.validateOTPofIntuit();
			qbopage.setupReportForIntuit("Automation_Basic");
			String datepay=QBOUATSanityPage.payDateBasicJournalEntry;
			scrollJournalentry(datepay);	
			


			int size=driver.findElements(By.xpath("//a[contains(.,'"+datepay+"')]")).size();
			WebElement element=driver.findElement(By.xpath("(//a[contains(.,'"+datepay+"')])["+size+"]"));
			function.clickUsingJavascript(element, datepay);
			Thread.sleep(17000);
			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_debit_journalentrytxt=driver.findElement(By.xpath("//tr[td[contains(.,'"+map_basic_journal_entry.get("Class").get(i)+"')]]/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[1]"));	

				String actual=basic_debit_journalentrytxt.getText();

				function.compareTwoNumber(actual, map_basic_journal_entry.get("Debit").get(i), "Debit row ");

				Assert.assertEquals(actual, map_basic_journal_entry.get("Debit").get(i));

			}


			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_credit_journalentrytxt=driver.findElement(By.xpath("//tr[td[contains(.,'"+map_basic_journal_entry.get("Class").get(i)+"')]]/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[2]"));	

				String actual=basic_credit_journalentrytxt.getText();	
				function.compareTwoNumber(actual, map_basic_journal_entry.get("Credit").get(i), "Credit row ");


				Assert.assertEquals(actual, map_basic_journal_entry.get("Credit").get(i));
			}


			WebElement totaldata=driver.findElement(By.xpath("//tr[td[contains(.,'Total')]]/td[contains(.,'"+map_basic_journal_entry.get("Total").get(0)+"')]/following-sibling::td[contains(.,'"+map_basic_journal_entry.get("Total").get(1)+"')]"));
			function.isElementPresent(totaldata, "Total Data for Debit And Credit are displaying "+map_basic_journal_entry.get("Total").get(0)+" And "+map_basic_journal_entry.get("Total").get(1)+"");

			String payrollDaterange=driver.findElement(By.xpath("//textarea[@class='memoText']")).getAttribute("value");
			System.out.println(payrollDaterange+"======"+SpecialPayrollRunPage.payperiodBasic);
			Assert.assertEquals(payrollDaterange, SpecialPayrollRunPage.payperiodBasic);

			String paydate=driver.findElement(By.xpath("//input[@data-automation-id='input-date-journal']")).getAttribute("value");
			Assert.assertEquals(paydate, datepay);
			getScreenshot("BasicSpecialPayrollJournalENtryPage");
		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public void validateBasicCompanyMappingData(Map<String, List<String>> map_basic_company) {
		try {
			for(int i=0;i<map_basic_company.get("Bank Account (Direct Deposit Net Pay)").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("(//tr[td[contains(.,'Bank Account (Direct Deposit Net Pay)')]]//span[contains(text(),'"+map_basic_company.get("Bank Account (Direct Deposit Net Pay)").get(i)+"')])[1]"));

				function.isElementPresent(earning, " For Bank Account (Direct Deposit Net Pay) ==> selected "+map_basic_company.get("Bank Account (Direct Deposit Net Pay)").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Bank Account (Check Net Pay)").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'Bank Account (Check Net Pay)')]]//span[contains(text(),'"+map_basic_company.get("Bank Account (Check Net Pay)").get(i)+"')]"));

				function.isElementPresent(earning, " For Bank Account (Check Net Pay) ==> selected "+map_basic_company.get("Bank Account (Check Net Pay)").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Bank Account (Other Payroll Cost)").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("(//tr[td[contains(.,'Bank Account (Other Payroll Cost)')]]//span[contains(text(),'"+map_basic_company.get("Bank Account (Other Payroll Cost)").get(i)+"')])"));

				function.isElementPresent(earning, " For Bank Account (Other Payroll Cost) ==> selected "+map_basic_company.get("Bank Account (Other Payroll Cost)").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Employee Earnings").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'Employee Earnings')]]//span[contains(text(),'"+map_basic_company.get("Employee Earnings").get(i)+"')]"));

				function.isElementPresent(earning, " For Employee Earnings ==> selected "+map_basic_company.get("Employee Earnings").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Employer Taxes").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'Employer Taxes')]]//span[contains(text(),'"+map_basic_company.get("Employer Taxes").get(i)+"')]"));

				function.isElementPresent(earning, " For Employer Taxes ==> selected "+map_basic_company.get("Employer Taxes").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Employer Benefit Contribution").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'Employer Benefit Contribution')]]//span[contains(text(),'"+map_basic_company.get("Employer Benefit Contribution").get(i)+"')]"));

				function.isElementPresent(earning, " For Employer Benefit Contribution ==> selected "+map_basic_company.get("Employer Benefit Contribution").get(i)+"");

			}


			for(int i=0;i<map_basic_company.get("1099 Box 7 (Non employee Compensation)").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'1099 Box 1 (Non employee Compensation)')]]//span[contains(text(),'"+map_basic_company.get("1099 Box 7 (Non employee Compensation)").get(i)+"')]"));

				function.isElementPresent(earning, " For 1099 Box 7 (Non employee Compensation) ==> selected "+map_basic_company.get("1099 Box 7 (Non employee Compensation)").get(i)+"");

			}

			for(int i=0;i<map_basic_company.get("Workers' Compensation").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//tr[td[contains(.,'Compensation')]]//span[contains(text(),'"+map_basic_company.get("Workers' Compensation").get(i)+"')]"));

				function.isElementPresent(earning, " For Workers' Compensation ==> selected "+map_basic_company.get("Workers' Compensation").get(i)+"");

			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}





	@FindBy(xpath = "//label[@class='customRadio offsetT20 active']")
	public WebElement advanceGranularMappingGroupbyClassorLocationrb;

	@FindBy(xpath = "//label[@class='customRadio  active']")
	public WebElement advancedmanuallysyncrb;


	@FindBy(xpath = "//span/span[contains(.,'Payroll Approval Date')]")
	public WebElement advancedpayrollapprovaldatedd;


	@FindBy(xpath = "//label[@class='customRadio offsetR10 active']")
	public WebElement advancednorb;


	public void validateComany2MappingData()
	{

		try {
			QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

			function.isElementPresent(qbopage.quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(qbopage.settingslink, "Setting Link");
			function.isElementPresent(qbopage.mappinglink, "Mapping Link");

			function.clickUsingJavascript(editbutton, "Edit button");
			function.isElementPresent(advanceGranularMappingGroupbyClassorLocationrb, "Advance: Granular Mapping, Group by Class or Location.");
			function.isElementPresent(advancedmanuallysyncrb, "Manually click \"Sync to QuickBooks Online\" on the payroll approval page");
			function.isElementPresent(advancedpayrollapprovaldatedd, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference");
			function.isElementPresent(advancednorb, "Have you enabled class tracking or location tracking in your QuickBooks Online account?");

			function.isElementPresent(quickbooksonlinecompanydisabletxtbox, "Quickbooks Online Company");




			function.clickUsingJavascript(qbopage.mappinglink, "Mapping Link");

			Map<String, List<String>> map_advance_mapping=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","Company_Adv_Mappings");


			validateAdvanceCompanyMappingData(map_advance_mapping);




		} catch (Exception e) {
			e.printStackTrace();
		}	

	}

	public void advancedCompanyJournalEntryValidation() {
		try {
			Map<String, List<String>> map_basic_journal_entry=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","CompanyAdvanced_JournalEntry");


			QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

			qbopage.validateOTPofIntuit();
			qbopage.setupReportForIntuit("Automation_Advanced");
			String datepay=ApplicationCommonFunction.getCurrentSystemDate();
			function.clickUsingwait(journalentryheader, "Journal entry header");
			Thread.sleep(17000);
			scrollJournalentry(datepay);
			Thread.sleep(17000);

			int size=driver.findElements(By.xpath("//a[contains(.,'"+datepay+"')]")).size();

			WebElement element=driver.findElement(By.xpath("(//a[contains(.,'"+datepay+"')])["+size+"]"));
			function.clickUsingJavascript(element, datepay);
			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_debit_journalentrytxt=driver.findElement(By.xpath("//tr/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[1]"));	

				String actual=basic_debit_journalentrytxt.getText();	

				function.compareTwoNumber(actual, map_basic_journal_entry.get("Debit").get(i), "Debit row");
				Assert.assertEquals(actual, map_basic_journal_entry.get("Debit").get(i));

			}


			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_credit_journalentrytxt=driver.findElement(By.xpath("//tr/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[2]"));	

				String actual=basic_credit_journalentrytxt.getText();	
				function.compareTwoNumber(actual, map_basic_journal_entry.get("Credit").get(i), "Credit row");
				Assert.assertEquals(actual, map_basic_journal_entry.get("Credit").get(i));
			}


			WebElement totaldata=driver.findElement(By.xpath("//tr[td[contains(.,'Total')]]/td[contains(.,'"+map_basic_journal_entry.get("Total").get(0)+"')]/following-sibling::td[contains(.,'"+map_basic_journal_entry.get("Total").get(0)+"')]"));
			function.isElementPresent(totaldata, "Total Data for Debit And Credit are displaying "+map_basic_journal_entry.get("Total").get(0)+" And "+map_basic_journal_entry.get("Total").get(1)+"");

			String payrollDaterange=driver.findElement(By.xpath("//textarea[@class='memoText']")).getAttribute("value");
			System.out.println(payrollDaterange+"======"+SpecialPayrollRunPage.payperiodBasic);
			Assert.assertEquals(payrollDaterange, SpecialPayrollRunPage.payperiodBasic);
			String paydate=driver.findElement(By.xpath("//input[@data-automation-id='input-date-journal']")).getAttribute("value");
			Assert.assertEquals(paydate, datepay);
			getScreenshot("AdvanceSpecialPayrollJournalENtryPage");
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}

	public void validateAdvanceCompanyMappingData(Map<String, List<String>> map_basic_company) {

		System.out.println(map_basic_company);

		try {
			for(int i=0;i<map_basic_company.get("Employee Earnings").size();i++)
			{


				if(!(map_basic_company.get("Employee Earnings").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("(//span[contains(text(),'"+map_basic_company.get("Employee Earnings").get(i)+"')])[1]"));

					function.isElementPresent(earning, " Employee Earnings ==> selected "+map_basic_company.get("Employee Earnings").get(i)+"");
				}
			}

			WebElement ele1=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(1)+"')]"));
			function.clickUsingJavascript(ele1, map_basic_company.get("Link").get(1));
			for(int i=0;i<map_basic_company.get("Employee Deductions").size();i++)
			{

				if(!(map_basic_company.get("Employee Deductions").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Employee Deductions").get(i)+"')]"));

					function.isElementPresent(earning, " For Employee Deductions ==> selected "+map_basic_company.get("Employee Deductions").get(i)+"");
				}
			}


			WebElement ele2=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(2)+"')]"));
			function.clickUsingJavascript(ele2, map_basic_company.get("Link").get(2));

			for(int i=0;i<map_basic_company.get("Employee Taxes").size();i++)
			{
				if(!(map_basic_company.get("Employee Taxes").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("(//span[contains(text(),'"+map_basic_company.get("Employee Taxes").get(i)+"')])[1]"));

					function.isElementPresent(earning, " For Employee Taxes ==> selected "+map_basic_company.get("Employee Taxes").get(i)+"");
				}
			}


			WebElement ele3=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(3)+"')]"));
			function.clickUsingJavascript(ele3, map_basic_company.get("Link").get(3));


			for(int i=0;i<map_basic_company.get("Employer Taxes Expense").size();i++)
			{
				if(!(map_basic_company.get("Employer Taxes Expense").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Employer Taxes Expense").get(i)+"')]"));

					function.isElementPresent(earning, " For Employer Taxes Expense ==> selected "+map_basic_company.get("Employer Taxes Expense").get(i)+"");
				}
			}



			for(int i=0;i<map_basic_company.get("Employer Taxes Liability").size();i++)
			{

				if(!(map_basic_company.get("Employer Taxes Liability").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Employer Taxes Liability").get(i)+"')]"));

					function.isElementPresent(earning, " For Employer Taxes Liability ==> selected "+map_basic_company.get("Employer Taxes Liability").get(i)+"");
				}
			}


			WebElement ele5=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(4)+"')]"));
			function.clickUsingJavascript(ele5, map_basic_company.get("Link").get(4));
			for(int i=0;i<map_basic_company.get("Employer Benefit Contributions Expense").size();i++)
			{
				if(!(map_basic_company.get("Employer Taxes Liability").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Employer Benefit Contributions Expense").get(i)+"')]"));

					function.isElementPresent(earning, " For Employer Benefit Contributions Expense ==> selected "+map_basic_company.get("Employer Benefit Contributions Expense").get(i)+"");

				}}



			for(int i=0;i<map_basic_company.get("Employer Benefit Contributions Liability").size();i++)
			{
				if(!(map_basic_company.get("Employer Benefit Contributions Liability").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Employer Benefit Contributions Liability").get(i)+"')]"));

					function.isElementPresent(earning, " For Employer Benefit Contributions Liability ==> selected "+map_basic_company.get("Employer Benefit Contributions Liability").get(i)+"");
				}
			}

			WebElement ele7=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(6)+"')]"));
			function.clickUsingJavascript(ele7, map_basic_company.get("Link").get(6));

			for(int i=0;i<map_basic_company.get("Net Payments").size();i++)
			{
				if(!(map_basic_company.get("Net Payments").get(i).equals("")))
				{

					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("Net Payments").get(i)+"')]"));

					function.isElementPresent(earning, " For Net Payments ==> selected "+map_basic_company.get("Net Payments").get(i)+"");

				}}


			WebElement ele8=driver.findElement(By.xpath("//a[contains(.,'"+map_basic_company.get("Link").get(7)+"')]"));
			function.clickUsingJavascript(ele8, map_basic_company.get("Link").get(7));

			for(int i=0;i<map_basic_company.get("1099 Box 7 (Nonemployee Compensation)").size();i++)
			{
				if(!(map_basic_company.get("1099 Box 7 (Nonemployee Compensation)").get(i).equals("")))
				{
					WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_basic_company.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"')]"));

					function.isElementPresent(earning, " For 1099 Box 7 (Nonemployee Compensation) ==> selected "+map_basic_company.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"");
				}
			}

			WebElement ele6=driver.findElement(By.xpath("(//a[contains(.,'"+map_basic_company.get("Link").get(5)+"')])[2]"));
			function.clickUsingJavascript(ele6, map_basic_company.get("Link").get(5));

			WebElement worker=driver.findElement(By.xpath("//td[contains(.,'compensation codes exist')][contains(.,'No workers')]"));
			function.isElementPresent(worker, "No workers' compensation codes exist");
		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;

	@FindBy(xpath = "(//button[contains(text(),'Pay')])[1]")
	public WebElement paybutton;

	@FindBy(name="amount_1")
	public WebElement amounttxtbox;

	@FindBy(xpath = "//textarea")
	public WebElement textareacommenttxtbox;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//button[contains(.,'Approve')]")
	public WebElement approvebutton;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//h1[contains(.,'Journal Report')]")
	public WebElement journalentryheader;


	public void runManageContractorPay()
	{

		try {

			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.manageAndPayContractors();
			Thread.sleep(15000);
			function.clickUsingJavascript(threedotLink, "Three dot Link");

			function.clickUsingJavascript(paybutton, "Pay Button");
			function.enterDataUsingwait(amounttxtbox, "1000", "1000 entered");
			contractorPayDate=driver.findElement(By.id("payDate")).getAttribute("value");
			function.enterDataUsingwait(textareacommenttxtbox, "Contractor Notes", "Contractor Notes Entered");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(approvebutton, "Approve button");
			function.clickUsingJavascript(yesbutton, "Yes button");

			WebElement element=driver.findElement(By.xpath("//span/span[contains(.,'jo rian payment is successfully approved. Uzio will debit $ 1,000.00 from your bank account to make on time payment to jo rian. Please ensure you have sufficient funds.')]"));
			function.isElementPresent(element, "jo rian payment is successfully approved. Uzio will debit $ 1,000.00 from your bank account to make on time payment to jo rian. Please ensure you have sufficient funds.");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void checkBasicContractorJoournalEntry()
	{


		try {

			Map<String, List<String>> map_basic_journal_entry=ExcelUtils.getMultipleRowsFromExcel("QBOUATSanityTestData","CompanyBasic_Contr_JournalEntry");

			QBOFunctionalityPage qbopage = PageFactory.initElements(driver, QBOFunctionalityPage.class);

			qbopage.validateOTPofIntuit();
			qbopage.setupReportForIntuit("Automation_Basic");

			Thread.sleep(15000);
			String datepay=QBOUATSanityPage.contractorPayDate;

			scrollJournalentry(datepay);
			Thread.sleep(17000);

			int size=driver.findElements(By.xpath("//div[div/a[contains(.,'1,000.00')]]/div/a[contains(.,'"+QBOUATSanityPage.contractorPayDate+"')]")).size();


			WebElement dateLink=driver.findElement(By.xpath("(//div[div/a[contains(.,'1,000.00')]]/div/a[contains(.,'"+QBOUATSanityPage.contractorPayDate+"')])["+size+"]"));
			function.clickUsingJavascript(dateLink, ""+QBOUATSanityPage.contractorPayDate+" link");

			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_debit_journalentrytxt=driver.findElement(By.xpath("//tr/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[1]"));	

				String actual=basic_debit_journalentrytxt.getText();	

				function.compareTwoNumber(actual, map_basic_journal_entry.get("Debit").get(i), "Debit row");
				Assert.assertEquals(actual, map_basic_journal_entry.get("Debit").get(i));

			}


			for(int i=0;i<map_basic_journal_entry.get("Account").size();i++)
			{


				WebElement basic_credit_journalentrytxt=driver.findElement(By.xpath("//tr/td[div[contains(.,'"+map_basic_journal_entry.get("Account").get(i)+"')]]/following-sibling::td[2]"));	

				String actual=basic_credit_journalentrytxt.getText();	

				function.compareTwoNumber(actual, map_basic_journal_entry.get("Credit").get(i), "Credit row");
				Assert.assertEquals(actual, map_basic_journal_entry.get("Credit").get(i));
			}


			WebElement totaldata=driver.findElement(By.xpath("//tr[td[contains(.,'Total')]]/td[contains(.,'"+map_basic_journal_entry.get("Total").get(0)+"')]/following-sibling::td[contains(.,'"+map_basic_journal_entry.get("Total").get(1)+"')]"));
			function.isElementPresent(totaldata, "Total Data for Debit And Credit are displaying "+map_basic_journal_entry.get("Total").get(0)+" And "+map_basic_journal_entry.get("Total").get(1)+"");

			String payrollDaterange=driver.findElement(By.xpath("//textarea[@class='memoText']")).getAttribute("value");
			String memotext="UZIO Contractor Payment jo rian "+QBOUATSanityPage.contractorPayDate;
			System.out.println(payrollDaterange+"======"+SpecialPayrollRunPage.payperiodBasic);
			Assert.assertEquals(payrollDaterange, memotext);
			String paydate=driver.findElement(By.xpath("//input[@data-automation-id='input-date-journal']")).getAttribute("value");
			Assert.assertEquals(paydate, datepay);
			getScreenshot("BasicContractorJournalENtryPage");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}




}
