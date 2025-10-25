package uzio.phix.pageObjects;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollReportDownloadWAPage extends BaseTestClass {
	
	
	
	@FindBy(xpath = "//a[contains(@href,'/reports')]")
	public WebElement reportLink;
	
	@FindBy(xpath = "//h4[@data-toggle='collapse'][contains(.,'Payroll Reports')]")
	public WebElement payrollreportLink;
	
	
	@FindBy(xpath = "//a[contains(.,'Assigned Contributions Report')]")
	public WebElement assigncontributionlink;
	
	@FindBy(xpath = "//button[contains(.,' Run Report')]")
	public WebElement runreportbtn;
	
	
	@FindBy(xpath = "//a[contains(.,'Assigned Deductions Report')]")
	public WebElement assigndeductionslink;
	
	
	
	
	
	@FindBy(xpath = "//a[contains(.,'Check Payment Details Report')]")
	public WebElement checkpaymentdeatilsreportlink;
	
	@FindBy(xpath = "//select[@name='selectpayrollType']/following-sibling::span/span[1]")
	public WebElement selectpayrollarrowlink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Regular')]")
	public WebElement selectpayrollarrowtxt;
	

	
	
	@FindBy(xpath = "//select[@name='selectpayrollFrequency']/following-sibling::span/span[1]")
	public WebElement selectpayrollfrequencyarrowlink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Bi Weekly')]")
	public WebElement selectpayrollfrequencyarrowtxt;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Weekly')]")
	public WebElement selectpayrollweeklyfrequencyarrowtxt;
	
	@FindBy(id = "rangeFrom")
	public WebElement fromdate_txtbox;
	
	@FindBy(id = "rangeTo")
	public WebElement todate_txtbox;
	
	@FindBy(name="dateasOfDate")
	public WebElement dateofdate_txtbox;
	
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	
	
	
	
	@FindBy(xpath = "//a[contains(.,'Contractor Payment Report')]")
	public WebElement contractorpaymentreportlink;
	
	
	
	@FindBy(xpath = "//a[contains(.,'Contribution History Report')]")
	public WebElement contributionhistorylink;
	
	
	@FindBy(xpath = "//a[contains(.,'Deduction History Report')]")
	public WebElement deductionhistoryreportlink;
	
	
	
	@FindBy(xpath = "//a[contains(.,'Direct Deposit Details Report')]")
	public WebElement directdepositdetailreportlink;
	
	
	
	@FindBy(xpath = "//a[contains(.,'General Ledger Report')]")
	public WebElement generalledgerreportlink;
	
	
	
	@FindBy(xpath = "//a[contains(.,'Payroll Summary')]")
	public WebElement payrollsummarylink;
	
	
	@FindBy(xpath = "//a[contains(.,'Payroll Allocation Report')]")
	public WebElement payrollallocationreportlink;
	
	@FindBy(xpath = "//select[@name='selectpayrollAllocation']/following-sibling::span/span[1]")
	public WebElement selectAllocationcrieteriadd;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'By Employee')]")
	public WebElement byemployeetxt;
	
	
	
	@FindBy(xpath = "//a[contains(.,'Payroll Comparison Report')]")
	public WebElement payrollcomparisonreportlink;
		
	@FindBy(xpath = "//select[@name='selectcalendarYear']/following-sibling::span/span[1]")
	public WebElement calendararrowlink;
	
	@FindBy(xpath = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']/ul[@role='listbox']//div[contains(text(),'2025')]")
	public WebElement calendartxt;
	
	
	@FindBy(name="multiselectpayrollType")
	public WebElement payrolldd;
	
	@FindBy(name="multiselectpayrollFrequency")
	public WebElement payfrequencydd;
	
	
	
	@FindBy(xpath = "//select[@name='selectpayrollType']/following-sibling::span/span[1]")
	public WebElement payrollyeararrowlink;
	
	@FindBy(xpath = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']/ul[@role='listbox']//div[contains(text(),'Regular')]")
	public WebElement payrollyeartxt;
	
	@FindBy(xpath = "//select[@name='selectpayrollFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyarrowlink;
	
	@FindBy(xpath = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']/ul[@role='listbox']//div[contains(text(),'Bi Weekly')]")
	public WebElement payfrequencytxt;
	
	@FindBy(xpath = "//select[@name='selectpayPeriod']/following-sibling::span/span[1]")
	public WebElement payperiodarrowlink;
	
	@FindBy(xpath = "//select[@name='selectpayrollNumber']/following-sibling::span/span[1]")
	public WebElement payrollnumberarrowlink;
	
	@FindBy(xpath = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']/ul[@role='listbox']/li[2]")
	public WebElement payperiodtxt;
	
	
	
	@FindBy(xpath = "//a[contains(.,'Payroll Cost Report')]")
	public WebElement payrollcostreportlink;
	
	@FindBy(xpath = "//select[@name='selectreportFormat']/following-sibling::span/span[1]")
	public WebElement selectreportformatarrowlink;
	
	@FindBy(xpath = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']/ul[@role='listbox']//div[contains(text(),'XLS')]")
	public WebElement selectreportformattxt;
	
	@FindBy(xpath = "//a[starts-with(.,'Payroll Register Report')]")
	public WebElement payrollregisterreportlink;
	
	
	
	@FindBy(xpath = "//a[starts-with(.,'Prior Payroll Register Report')]")
	public WebElement priorpayrollregisterreportlink;
	
	
	@FindBy(xpath = "//a[starts-with(.,'Tax Summary Report')]")
	public WebElement taxeswithheldreportlink;
	
	@FindBy(xpath = "//a[starts-with(.,'Check Pay Stub Report')]")
	public WebElement checkpaystubreportreportlink;
	
	
	@FindBy(xpath = "//a[contains(.,'Compensation Wages Report')]")
	public WebElement workercompensationreportlink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Assigned Contributions')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement assigncontributiondownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Assigned Deductions Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement assigndeductiondownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Check Payment Details Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement checkPaymentDetailsdownlodedreporttxt;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Contractors Payment')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement contractorspaymentdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Contribution History Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement contributionhistorydownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Deduction History Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement deductionhistorydownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Direct Deposit Details Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement directdepositreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Payroll Summary')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement grouppayrollsummaryreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Payroll Allocation Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement payrollallocationreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Payroll Comparison')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement payrollcomparisonreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Payroll Cost Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement payrollcostreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Payroll Register')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement payrollregisterdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Prior Payroll Register Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement priorpayrollregisterreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Taxes Withheld Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement taxwithheldreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Compensation Wages')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement workercompensationreportdownlodedreporttxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'General Ledger')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement iifldownlodedreporttxt;
	
	
	
	@FindBy(xpath = "//select[@name='multiselectpayrollComponentsInclude']/following-sibling::div[1]/button")
	public WebElement selectpayrollcomponent_arrowLink;
	
	@FindBy(xpath = "(//label[@class='customCheckBox'][contains(.,'Select All')])[1]")
	public WebElement selectAll_checkbox;
	
	@FindBy(xpath = "//select[@name='multiselectasOfDateCriteria']/following-sibling::div[1]/button")
	public WebElement multiselectasOfDateCriteria_arrowLink;
	
	@FindBy(xpath = "//a[contains(.,'General Ledger')]")
	public WebElement generalLedgerLink;
	
	@FindBy(xpath = "//select[@id='glFileGroupBy']/following-sibling::span/span[1]")
	public WebElement filegroupbydd;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'By Work Location State')]")
	public WebElement worklocationstateLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Credit')]")
	public WebElement creditLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Contributions')]")
	public WebElement contributionLink;
	
	@FindBy(xpath = "//select[@id='glAccountCodeGroupBy']/following-sibling::span/span[1]")
	public WebElement accountCodegroupdd;
	
	@FindBy(xpath = "//label[@for='includeContractorYes']")
	public WebElement yescontractorrb;
	
	@FindBy(xpath = "(//button[contains(.,'Save')])[1]")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//span[contains(.,'Chart of Accounts')]")
	public WebElement chartaccountLink;
	
	@FindBy(xpath = "//span[contains(.,'Add Account')]")
	public WebElement addaccountlink;
	
	@FindBy(xpath = "//select[@id='glaccountType']/following-sibling::span/span[1]")
	public WebElement accounttypedd;
	
	@FindBy(name="glaccountNumber")
	public WebElement accountnumber_txtbox;
	
	@FindBy(name="glaccountName")
	public WebElement accountname_txtbox;
	
	@FindBy(xpath = "//select[@name='glPayItem']/following-sibling::span/span[1]")
	public WebElement payItemdd;
	
	@FindBy(xpath = "//tr[td[contains(.,'401k')]]/td/label")
	public WebElement label_401k_cb;
	
	
	@FindBy(xpath = "(//button[contains(@class,'ms-choice sbox')]/div[1])[1]")
	public WebElement selectpayrollarrowLink;
	@FindBy(xpath = "//label[contains(.,'Regular')]")
	public WebElement selectpayrollrgularycb;
	@FindBy(xpath = "(//button[contains(@class,'ms-choice sbox')]/div[1])[2]")
	public WebElement selectpayfrequencyarrowLink;
	@FindBy(xpath = "//label[contains(.,'Bi Weekly')]")
	public WebElement selectpayrollbiweeklycb;
	
	@FindBy(xpath = "//select[@name='selectreportFormat']/following-sibling::span/span[1]")
	public WebElement selectformatarrowlink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'XLS')]")
	public WebElement xlslink;
	
	
	@FindBy(xpath = "//a[span[contains(.,'Payment Method')]]")
	public WebElement paymentmethodLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Edit Payment Method Set Up')]")
	public WebElement EditpaymentmethodLink;
	
	@FindBy(xpath = "//label[@for='paymentMethodCheque']")
	public WebElement checkpaymentmethodrb;
	
	@FindBy(xpath = "//a[contains(.,'File Setup')]")
	public WebElement filesetuplink;
	
	@FindBy(xpath = "//button[contains(.,'Edit')]")
	public WebElement editbutton;
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void downloadAndverifyContractorReport()
	{
		
	try {
		
		Thread.sleep(9000);
		function.scrollIntoElement(reportLink, "");
		function.clickUsingJavascript(reportLink, "Report Link");
		Thread.sleep(9000);
		function.clickUsingJavascript(payrollreportLink, "Payroll report Link");
		Thread.sleep(7000);
		
		function.clickUsingwait(contractorpaymentreportlink, "Contractor Payment Report Link");
		Thread.sleep(3000);
		function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
		function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
		function.clickUsingJavascript(runreportbtn, "Run Report Button");
		Thread.sleep(7000);
		function.isElementPresent(contractorspaymentdownlodedreporttxt, "Contractor Payment Report Downloaded Sucessfully");

		getScreenshot("payroll");
	} catch (Exception e) {
		e.printStackTrace();
	}	
	
	}
	public void downloadAndverifyReport()
	{
		
		
		try {
			Thread.sleep(3000);
			
			String utcDate=ApplicationCommonFunction.getCurrentUtcTime();
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
            uipage.payrollSetup();

            function.scrollIntoElement(generalLedgerLink, "");
			function.clickUsingwait(generalLedgerLink, "General Ledger Link");
			
			int size=driver.findElements(By.xpath("//tr[td[contains(.,'113355779923')]]/td/div/button")).size();
			if(size==0)
			{
				
				Thread.sleep(3000);
				function.clickUsingwait(filesetuplink, "File Setup Link");
				Thread.sleep(5000);
				int sizeedit=driver.findElements(By.xpath("//button[contains(.,'Edit')]")).size();
				if (sizeedit>0) {
					function.clickUsingwait(editbutton, "Edit button");
					Thread.sleep(5000);
					function.clickUsingJavascript(filegroupbydd, "File Group By drop down");
					function.clickUsingwait(worklocationstateLink,	"Work Location State");
					function.clickUsingJavascript(accountCodegroupdd,	"Account Code Group By drop down");
					function.clickUsingwait(worklocationstateLink,	"Work Location State");
					Thread.sleep(5000);
					//function.clickUsingwait(yescontractorrb, "Do you have contractors that you wish to include in your GL file?  Yes Radio");
					function.clickUsingJavascript(updatebutton, "Update button");
					
					int yessize=driver.findElements(By.xpath("//button[contains(.,'Yes')]")).size();
					if(yessize>0)
					{
					function.clickUsingJavascript(yesbutton, "Yes button");
					}
				}
				else
				{
					
					function.clickUsingJavascript(filegroupbydd, "File Group By drop down");
				function.clickUsingwait(worklocationstateLink,	"Work Location State");
				function.clickUsingJavascript(accountCodegroupdd,	"Account Code Group By drop down");
				function.clickUsingwait(worklocationstateLink,	"Work Location State");
					Thread.sleep(5000);
					//function.clickUsingwait(yescontractorrb, "Do you have contractors that you wish to include in your GL file?  Yes Radio");
					function.clickUsingJavascript(saveBtn, "Save button");
					int yessize=driver.findElements(By.xpath("//button[contains(.,'Yes')]")).size();
					if(yessize>0)
					{
					function.clickUsingJavascript(yesbutton, "Yes button");
					}
					
				}
			function.clickUsingJavascript(chartaccountLink, "Chart of Accounts Link");
            function.clickUsingJavascript(addaccountlink, "Add Account Link");
            function.clickUsingJavascript(accounttypedd, "Account Type drop down");
            function.clickUsingwait(creditLink, "Credit");
            function.enterDataUsingwait(accountnumber_txtbox, "113355779923", "Account Number Entered");
            function.enterDataUsingwait(accountname_txtbox, "Test", "Account Number Entered");
            function.clickUsingJavascript(payItemdd, "Account Type drop down");
            function.clickUsingwait(contributionLink, "Contribution");
            function.clickUsingJavascript(label_401k_cb, "401k check box selected");
            function.clickUsingJavascript(saveBtn, "Save button");
			}
			Thread.sleep(9000);
			function.moveToElement(reportLink, "");
			function.scrollIntoElement(reportLink, "");
			function.clickUsingJavascript(reportLink, "Report Link");
			Thread.sleep(12000);
			function.clickUsingwait(payrollreportLink, "Payroll report Link");
			Thread.sleep(7000);
			
			
			
			function.clickUsingwait(assigncontributionlink, "Assigned Contributions Report Link");	
			Thread.sleep(3000);
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement assigncontributionReport=driver.findElement(By.xpath("//tr[td[contains(.,'Assigned Contributions Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(assigncontributionReport, "Assigned Contributions Report Downloaded Sucessfully");
			
			function.clickUsingwait(assigndeductionslink, "Assigned Deductions Report");	
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement assigneddeuctionLink=driver.findElement(By.xpath("//tr[td[contains(.,'Assigned Deductions Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(assigneddeuctionLink, "Assigned Deductions Report Downloaded Sucessfully");
			
			function.clickUsingJavascript(checkpaymentdeatilsreportlink, "Check Payment Details Report Link");			
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowtxt, "Select Bi Weekly Payroll frequency from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");			
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement checkPaymentdetailsLink=driver.findElement(By.xpath("//tr[td[contains(.,'Check Payment Details Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(checkPaymentdetailsLink, "Check Payment Details Report Downloaded Sucessfully");
			
			function.clickUsingwait(contractorpaymentreportlink, "Contractor Payment Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement contractorPayementLink=driver.findElement(By.xpath("//tr[td[contains(.,'Contractors Payment')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(contractorPayementLink, "Contractor Payment Report Downloaded Sucessfully");

			
			function.clickUsingwait(contributionhistorylink, "Contribution History Report Link");
			Thread.sleep(3000);
			
			//function.clickUsingJavascript(selectpayrollarrowlink, "Select Payroll from dropdown");
			//Thread.sleep(3000);
			//function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement contributionhistoryrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Contribution History Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(contributionhistoryrowtxt, "Contribution History Report Report Downloaded Sucessfully");

			
			
			function.clickUsingwait(deductionhistoryreportlink, "Deduction History Report Link");
			Thread.sleep(3000);
			//function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			//function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement deductionhistoryrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Deduction History Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(deductionhistoryrowtxt, "Deduction History Report Downloaded Sucessfully");

			
			function.clickUsingwait(directdepositdetailreportlink, "Direct Deposit Details Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowtxt, "Select Bi Weekly Payroll frequency from dropdown");
			
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement directdepositrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Direct Deposit Details Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(directdepositrowtxt, "Direct Deposit Details  Report Downloaded Sucessfully");

			
			
			function.clickUsingwait(payrollsummarylink, "Payroll Summary Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollcomponent_arrowLink, "select Payroll components  Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectAll_checkbox, "Select All checkbox");
			Thread.sleep(3000);
			function.clickUsingwait(multiselectasOfDateCriteria_arrowLink, "Please select As of Date Criteria  Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectAll_checkbox, "Select All checkbox");
			Thread.sleep(3000);
			function.enterDataUsingwait(dateofdate_txtbox, "01/01/2024", "Entered from Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement grouppayrollsummaryrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Summary')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(grouppayrollsummaryrowtxt, "Group Payroll Summary Report Downloaded Sucessfully");

			
			function.clickUsingwait(payrollallocationreportlink, "Payroll Allocation Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectAllocationcrieteriadd, "Payroll  Allocation Report arrow Link");
			function.clickUsingwait(byemployeetxt, "Select By Employee Value");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			/*
			WebElement selectEELink=driver.findElement(By.xpath("//select[@name='multiselectemployee']/following-sibling::div/button/div"));
			function.clickUsingJavascript(selectEELink, "Select EE arrow Link");
			WebElement selectallcb=driver.findElement(By.xpath("(//label[contains(text(),'Select All')][input[contains(@name,'selectAllmultiselect')]])[1]"));
			function.clickUsingwait(selectallcb, "Select All check box");
			*/
            
            
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollallocationrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Allocation Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(payrollallocationrowtxt, "Payroll Allocation Report Downloaded Sucessfully");

			
			
			function.clickUsingwait(payrollcomparisonreportlink, "Payroll Comparison Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2025 text");
			//function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			//function.clickUsingwait(payrollyeartxt, "Select Payroll  Regular text");
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency Bi Weekly");
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollcomparisonrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Comparison')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(payrollcomparisonrowtxt, "Payroll Comparison Report Downloaded Sucessfully");

			
			function.clickUsingwait(payrollcostreportlink, "Payroll Cost Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2025 text");
			function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Payroll  Regular text");
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency Bi Weekly");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			//function.clickUsingwait(payrollnumberarrowlink, "Select Payroll number arrow Link");
			//function.clickUsingwait(payperiodtxt, "Select Payroll number data from dropdown");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollcostrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Cost Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(payrollcostrowtxt, "Payroll Cost Report Downloaded Sucessfully");

			
			function.clickUsingwait(payrollregisterreportlink, "Payroll Register Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectreportformatarrowlink, "Select Report Format arrow Link");
			function.clickUsingwait(selectreportformattxt, "Select Report Format XLS text");
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2025 text");
			function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(payrollyeartxt, "Select Payroll  Regular text");
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency Bi Weekly");
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			//function.clickUsingwait(payrollnumberarrowlink, "Select Payroll number arrow Link");
			//function.clickUsingwait(payperiodtxt, "Select Payroll number data from dropdown");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollregisterrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Register')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(payrollregisterrowtxt, "Payroll Register Report Downloaded Sucessfully");

			
			
			function.clickUsingwait(priorpayrollregisterreportlink, "Prior Payroll Register Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement priorpayrollregisterrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Prior Payroll Register Report')]][td[contains(.,'"+utcDate+"')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(priorpayrollregisterrowtxt, "Prior Payroll Register Report Downloaded Sucessfully");

			
			
			
			
            /*
			function.clickUsingwait(workercompensationreportlink, "Workers Compensation Wages Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement workercompensationrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Compensation Wages')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(workercompensationrowtxt, "Workers Compensation Wages Report Downloaded Sucessfully");
            */
            
			function.clickUsingwait(generalledgerreportlink, "General Ledger Report (IIF File) Link");
			Thread.sleep(7000);
			function.clickUsingwait(selectreportformatarrowlink, "Select Report Format arrow Link");
			Thread.sleep(7000);
			function.clickUsingwait(xlslink, "XLS Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2025 text");
			
			function.clickUsingwait(selectpayrollarrowLink, "Please Select Payroll arrow Link");
			function.clickUsingwait(selectpayrollrgularycb, "Select Regular checkbox");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowLink, "Please Select Payroll frequncy arrow Link");
			function.clickUsingwait(selectpayfrequencyarrowLink, "Please Select Payroll frequncy arrow Link");
			function.clickUsingwait(selectpayrollbiweeklycb, "Select Bi Weekly text");
			function.clickUsingwait(selectpayfrequencyarrowLink, "Please Select Payroll frequncy arrow Link");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(12000);
			WebElement iiflrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'General Ledger')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(iiflrowtxt, "General Ledger Report (IIF File)  Download");
			
			
			function.clickUsingwait(taxeswithheldreportlink, "Tax Summary Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2024", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2024", "Entered To Date");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement taxwithheldrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Tax Summary Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(taxwithheldrowtxt, "Taxes Withheld Report Downloaded Sucessfully");
			/*
			
			function.clickUsingwait(checkpaystubreportreportlink, "Check Pay Stub Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendartxt, "Select Calendar Year 2022 text");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollweeklyfrequencyarrowtxt, "Select  Weekly Payroll frequency from dropdown");
			Thread.sleep(3000);
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			function.clickUsingJavascript(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement checkpaystubrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Check_Paystub')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]][td//button[@class='hc-three-dots']]"));
			function.isElementPresent(checkpaystubrowtxt, "Check Pay Stub Report Downloaded Sucessfully");
			*/
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void setPaymentMethodCheck(String userName)
	{
		
		PayrollEEChangeFITPage mainpage = PageFactory.initElements(driver, PayrollEEChangeFITPage.class);

		
		try {
			
			Thread.sleep(10000);
			function.clickUsingJavascript(mainpage.eemainMenuLink, "Employees Main Menu Link");
			Thread.sleep(10000);
			driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]")).click();
			Thread.sleep(7000);
			function.clickUsingJavascript(mainpage.payrollEETab, "Payroll Tab for EE");
			Thread.sleep(15000);
			function.clickUsingJavascript(paymentmethodLink, "Payment method Link");
			function.clickUsingJavascript(EditpaymentmethodLink, "Edit Direct Deposit Information button");
			function.clickUsingJavascript(checkpaymentmethodrb, "paymentMethodCheque radio button");
			
			function.clickUsingJavascript(mainpage.updateBtn, "Update button");
			Thread.sleep(15000);
		} catch (Exception e) {
			
		}
		
		
		
		
	}
	
	
	@FindBy(xpath = "//a[contains(text(),'Benefit Change Report')]")
	public WebElement benefitchangereportLink;
	
	@FindBy(xpath = "//label[@for='reportTypeSelectionNo']")
	public WebElement schedulereportrb;
	
	
	@FindBy(xpath = "//select[@name='select_recurrenceFrequency_scheduleSelection']/following-sibling::span/span[1]")
	public WebElement frquencyarrowdd;
	
	@FindBy(xpath = "//li/div[contains(.,'Daily')]")
	public WebElement dailyLink;
	
	
	@FindBy(xpath = "//input[@name='date_fromDate_scheduleSelection']")
	public WebElement benefitfromdatetxtbox;
	
	@FindBy(xpath = "//input[@name='date_toDate_scheduleSelection']")
	public WebElement benefittodatetxtbox;
	
	
	@FindBy(xpath = "//input[@name='text_reportScheduleName_scheduleSelection']")
	public WebElement benefitschedulereportnametxtbox;
	
	
	@FindBy(xpath = "//button[contains(.,'Schedule')]")
	public WebElement schedulebutton;
	
	
	
	
	
	
	
	
	
	
	
	public void downloadBenefitScheduleReport()
	{
		
		try {
			
			
			Thread.sleep(9000);
			function.moveToElement(reportLink, "");
			function.scrollIntoElement(reportLink, "");
			function.clickUsingJavascript(reportLink, "Report Link");
			function.clickUsingJavascript(benefitchangereportLink, "Beenfit change report Link");

			
			function.clickUsingJavascript(schedulereportrb, "Schedule radio button");

			function.clickUsingJavascript(frquencyarrowdd, "Frequency arrow Link");
			function.clickUsingwait(dailyLink, "Daily Link");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			//function.enterDataUsingwait(benefitfromdatetxtbox, date, date);
		//	function.enterDataUsingwait(benefittodatetxtbox, "12/30/2024", "12/30/2024");
			String currentdate=ApplicationCommonFunction.getCurrentSystemDate();
			function.enterDataUsingwait(benefitschedulereportnametxtbox, "Automation"+currentdate, "Automation"+currentdate);
			function.clickUsingJavascript(schedulebutton, "Schedule link");

			Thread.sleep(15000);
			String reportName="Automation"+currentdate;
			WebElement reportrow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+reportName+"')]]/td[contains(.,'"+date+"')]"));
			
            function.isElementPresent(reportrow, date);		
            TimeUnit.MINUTES.sleep(1470);
            WebElement reportgenerated=driver.findElement(By.xpath("//tr[td[contains(.,'"+reportName+"')]][td[contains(.,'Completed')]]"));
            function.moveToElement(reportgenerated, "");
            getScreenshot("Report");
            function.isElementPresent(reportgenerated, "Report Generated "+reportName);	
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	
	
	
}
