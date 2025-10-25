package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class ProductionPayrollReportDownloadPage extends BaseTestClass {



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

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Weekly')]")
	public WebElement selectpayrollfrequencyarrowtxt;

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

	@FindBy(xpath = "//li/div[contains(text(),'2024')]")
	public WebElement calendartxt;


	@FindBy(name="multiselectpayrollType")
	public WebElement payrolldd;

	@FindBy(name="multiselectpayrollFrequency")
	public WebElement payfrequencydd;



	@FindBy(xpath = "//select[@name='selectpayrollType']/following-sibling::span/span[1]")
	public WebElement payrollyeararrowlink;

	@FindBy(xpath = "//div[contains(text(),'Regular')]")
	public WebElement payrollyeartxt;

	@FindBy(xpath = "//select[@name='selectpayrollFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyarrowlink;

	@FindBy(xpath = "//li/div[contains(text(),'Weekly')]")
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

	@FindBy(xpath = "//div[contains(text(),'XLS')]")
	public WebElement selectreportformattxt;

	@FindBy(xpath = "(//div[contains(text(),'XLS')])[2]")
	public WebElement selectreportgeneralformattxt;

	@FindBy(xpath = "//a[starts-with(.,'Payroll Register Report')]")
	public WebElement payrollregisterreportlink;



	@FindBy(xpath = "//a[starts-with(.,'Prior Payroll Register Report')]")
	public WebElement priorpayrollregisterreportlink;


	@FindBy(xpath = "//a[starts-with(.,'Tax Summary Report')]")
	public WebElement taxsummaryreportlink;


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

	@FindBy(xpath = "//tr[td[contains(.,'Tax Summary Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement taxsummaryreportdownlodedreporttxt;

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

	@FindBy(id="glFileGroupBy")
	public WebElement filegroupbydd;

	@FindBy(id="glAccountCodeGroupBy")
	public WebElement accountCodegroupdd;

	@FindBy(xpath = "//label[@for='includeContractorYes']")
	public WebElement yescontractorrb;

	@FindBy(xpath = "(//button[contains(.,'Save')])[1]")
	public WebElement saveBtn;

	@FindBy(xpath = "//span[contains(.,'Chart of Accounts')]")
	public WebElement chartaccountLink;

	@FindBy(xpath = "//span[contains(.,'Add Account')]")
	public WebElement addaccountlink;

	@FindBy(name="glaccountType")
	public WebElement accounttypedd;

	@FindBy(name="glaccountNumber")
	public WebElement accountnumber_txtbox;

	@FindBy(name="glaccountName")
	public WebElement accountname_txtbox;

	@FindBy(id="glPayItem")
	public WebElement payItemdd;

	@FindBy(xpath = "//tr[td[contains(.,'Cont A')]]/td/label")
	public WebElement label_401k_cb;


	@FindBy(xpath = "(//button[contains(@class,'ms-choice sbox')]/div[1])[1]")
	public WebElement selectpayrollarrowLink;
	@FindBy(xpath = "//label[contains(.,'Regular')]")
	public WebElement selectpayrollrgularycb;
	@FindBy(xpath = "(//button[contains(@class,'ms-choice sbox')]/div[1])[2]")
	public WebElement selectpayfrequencyarrowLink;
	@FindBy(xpath = "//label[contains(.,'Weekly')]")
	public WebElement selectpayrollbiweeklycb;

	@FindBy(xpath = "//a[contains(.,'File Setup')]")
	public WebElement filesetuplink;

	@FindBy(xpath = "//a[contains(.,'Benefit Change Report')]")
	public WebElement benefitchangereport;

	@FindBy(xpath = "//tr[td[contains(.,'Benefit Change Report')]][td[contains(.,'Completed')]][td//button[@class='hc-three-dots']]")
	public WebElement benefitchangereportrowtxt;

	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public void downloadAndverifyContractorReport()
	{

		try {
			Thread.sleep(3000);
			function.clickUsingwait(reportLink, "Report Link");

			function.clickUsingwait(payrollreportLink, "Payroll report Link");
			Thread.sleep(7000);

			function.clickUsingwait(contractorpaymentreportlink, "Contractor Payment Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(contractorspaymentdownlodedreporttxt, "Contractor Payment Report Downloaded Sucessfully");


		} catch (Exception e) {
			e.printStackTrace();
		}	

	}
	public void downloadAndverifyReport()
	{


		try {
			Thread.sleep(3000);
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollSetup();
			function.scrollIntoElement(generalLedgerLink, "");
			function.moveToElement(generalLedgerLink, "");
			function.clickUsingwait(generalLedgerLink, "General Ledger Link");
			Thread.sleep(3000);
			function.clickUsingwait(filesetuplink, "file setup Link");


			int size=driver.findElements(By.xpath("//button[@disabled='disabled'][contains(.,'Update')]")).size();

			if(size==0)
			{
				function.selectDropDownValue(filegroupbydd, "By Work Location State", "File Group By drop down");
				function.selectDropDownValue(accountCodegroupdd, "By Work Location State", "Account Code Group By drop down");
				function.clickUsingwait(yescontractorrb, "Do you have contractors that you wish to include in your GL file?  Yes Radio");
				function.clickUsingJavascript(saveBtn, "Save button");
			}
			function.clickUsingJavascript(chartaccountLink, "Chart of Accounts Link");
			int threedotsize=driver.findElements(By.xpath("//button[@class='hc-three-dots']")).size();

			if(threedotsize==0)
			{


				function.clickUsingJavascript(addaccountlink, "Add Account Link");
				function.selectDropDownValue(accounttypedd, "Credit", "Account Type drop down");
				function.enterDataUsingwait(accountnumber_txtbox, "113355779923", "Account Number Entered");
				function.enterDataUsingwait(accountname_txtbox, "Test", "Account Number Entered");
				function.selectDropDownValue(payItemdd, "Contributions", "Account Type drop down");
				function.clickUsingJavascript(label_401k_cb, "ContA check box selected");
				function.clickUsingJavascript(saveBtn, "Save button");
			}
			Thread.sleep(7000);
			function.scrollIntoElement(uipage.payrolldashboardLink, "");
			function.moveToElement(reportLink, "");
			function.scrollIntoElement(reportLink, "");
			function.clickUsingwait(reportLink, "Report Link");
			Thread.sleep(7000);
			function.clickUsingwait(payrollreportLink, "Payroll report Link");
			Thread.sleep(7000);



			function.clickUsingwait(assigncontributionlink, "Assigned Contributions Report Link");	
			Thread.sleep(3000);
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(assigncontributiondownlodedreporttxt, "Assigned Contributions Report Downloaded Sucessfully");

			function.clickUsingwait(assigndeductionslink, "Assigned Deductions Report");	
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(assigndeductiondownlodedreporttxt, "Assigned Deductions Report Downloaded Sucessfully");

			function.clickUsingJavascript(checkpaymentdeatilsreportlink, "Check Payment Details Report Link");			
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowtxt, "Select  Weekly Payroll frequency from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");			
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);

			function.isElementPresent(checkPaymentDetailsdownlodedreporttxt, "Check Payment Details Report Downloaded Sucessfully");

			function.clickUsingwait(contractorpaymentreportlink, "Contractor Payment Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(contractorspaymentdownlodedreporttxt, "Contractor Payment Report Downloaded Sucessfully");


			function.clickUsingwait(contributionhistorylink, "Contribution History Report Link");
			Thread.sleep(3000);

			//function.clickUsingJavascript(selectpayrollarrowlink, "Select Payroll from dropdown");
			//Thread.sleep(3000);
			//function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(contributionhistorydownlodedreporttxt, "Contribution History Report Report Downloaded Sucessfully");



			function.clickUsingwait(deductionhistoryreportlink, "Deduction History Report Link");
			Thread.sleep(3000);
			//function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			//function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(deductionhistorydownlodedreporttxt, "Deduction History Report Downloaded Sucessfully");


			function.clickUsingwait(directdepositdetailreportlink, "Direct Deposit Details Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(selectpayrollfrequencyarrowtxt, "Select  Weekly Payroll frequency from dropdown");

			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(directdepositreportdownlodedreporttxt, "Direct Deposit Details  Report Downloaded Sucessfully");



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
			function.enterDataUsingwait(dateofdate_txtbox, "01/01/2023", "Entered from Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(grouppayrollsummaryreportdownlodedreporttxt, "Group Payroll Summary Report Downloaded Sucessfully");



			function.clickUsingwait(payrollallocationreportlink, "Payroll Allocation Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectAllocationcrieteriadd, "Payroll Slect Allocation Report arrow Link");
			function.clickUsingwait(byemployeetxt, "Select By Employee Value");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(payrollallocationreportdownlodedreporttxt, "Payroll Allocation Report Downloaded Sucessfully");



			function.clickUsingwait(payrollcomparisonreportlink, "Payroll Comparison Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2021 text");
			//function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			//function.clickUsingwait(payrollyeartxt, "Select Payroll  Regular text");
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency  Weekly");
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");

			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(payrollcomparisonreportdownlodedreporttxt, "Payroll Comparison Report Downloaded Sucessfully");


			function.clickUsingwait(payrollcostreportlink, "Payroll Cost Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2020 text");
			function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(selectpayrollarrowtxt, "Select Payroll  Regular text");
			ApplicationCommonFunction.waitForElement(3);
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			ApplicationCommonFunction.waitForElement(3);
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency  Weekly");
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			ApplicationCommonFunction.waitForElement(3);
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			//function.clickUsingwait(payrollnumberarrowlink, "Select Payroll number arrow Link");
			//function.clickUsingwait(payperiodtxt, "Select Payroll number data from dropdown");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(payrollcostreportdownlodedreporttxt, "Payroll Cost Report Downloaded Sucessfully");


			function.clickUsingwait(payrollregisterreportlink, "Payroll Register Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectreportformatarrowlink, "Select Report Format arrow Link");
			function.clickUsingwait(selectreportformattxt, "Select Report Format XLS text");
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2021 text");
			function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(payrollyeartxt, "Select Payroll  Regular text");
			function.clickUsingwait(payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(payfrequencytxt, "Select Pay Frequency  Weekly");
			function.clickUsingwait(payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(payperiodtxt, "Select Pay Period first link");
			//function.clickUsingwait(payrollnumberarrowlink, "Select Payroll number arrow Link");
			//function.clickUsingwait(payperiodtxt, "Select Payroll number data from dropdown");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(payrollregisterdownlodedreporttxt, "Payroll Register Report Downloaded Sucessfully");



			function.clickUsingwait(priorpayrollregisterreportlink, "Prior Payroll Register Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(priorpayrollregisterreportdownlodedreporttxt, "Prior Payroll Register Report Downloaded Sucessfully");




			/*
			function.clickUsingwait(workercompensationreportlink, "Workers Compensation Wages Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(workercompensationreportdownlodedreporttxt, "Workers Compensation Wages Report Downloaded Sucessfully");
			 */

			function.clickUsingwait(generalledgerreportlink, "General Ledger Report (IIF File) Link");
			Thread.sleep(3000);
			function.clickUsingwait(selectreportformatarrowlink, "Select Report Format arrow Link");
			function.clickUsingwait(selectreportgeneralformattxt, "Select Report Format XLS text");
			function.clickUsingwait(calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(calendartxt, "Select Calendar Year 2020 text");

			function.clickUsingwait(selectpayrollarrowLink, "Please Select Payroll arrow Link");
			function.clickUsingwait(selectpayrollrgularycb, "Select Regular checkbox");
			Thread.sleep(3000);
			function.clickUsingwait(selectpayrollarrowLink, "Please Select Payroll frequncy arrow Link");
			function.clickUsingwait(selectpayfrequencyarrowLink, "Please Select Payroll frequncy arrow Link");
			function.clickUsingwait(selectpayrollbiweeklycb, "Select  Weekly text");
			function.clickUsingwait(selectpayfrequencyarrowLink, "Please Select Payroll frequncy arrow Link");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(3000);
			function.isElementPresent(iifldownlodedreporttxt, "General Ledger Report (IIF File)  Downloaded Sucessfully");





			function.clickUsingwait(taxsummaryreportlink, "Tax Summary Report Link");
			Thread.sleep(3000);
			//function.clickUsingwait(payrollyeararrowlink, "Select Payroll arrow Link");
			//function.clickUsingwait(payrollyeartxt, "Select Payroll  Regular text");
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(13000);
			function.isElementPresent(taxsummaryreportdownlodedreporttxt, "Tax Summary Report Downloaded Sucessfully");


			function.clickUsingJavascript(benefitchangereport, "Benefit change report button");
			Thread.sleep(20000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			Thread.sleep(5000);
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");
			function.clickUsingwait(runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			function.isElementPresent(benefitchangereportrowtxt, "Benefit Change Report Downloaded Sucessfully");



		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	@FindBy(xpath = "//h4[contains(text(),'Deduction Reports')]")
	public WebElement deductionreportsidemenuLink;

	@FindBy(xpath = "//a[contains(text(),'Benefits Deduction Report')]")
	public WebElement benefitdeductionreportLink;


	@FindBy(xpath = "//select[@name='selectreportType']/following-sibling::span/span[1]")
	public WebElement selectreportTypearrow;

	@FindBy(xpath = "//li/div[contains(text(),'Full Report')]")
	public WebElement fullreporttext;



	@FindBy(xpath = "//a[contains(text(),'Migration Report')]")
	public WebElement migrationreportLink;


	@FindBy(xpath = "//select[@name='selectcoverageEffectiveDate']/following-sibling::span/span[1]")
	public WebElement packageeffectivedateTypearrow;

	@FindBy(xpath = "(//ul[@aria-hidden='false']/li/div)[2]")
	public WebElement packageeffectivedateLink;

	@FindBy(xpath = "//a[contains(text(),'Benefit Change Report')]")
	public WebElement benefitchangereportLink;


	@FindBy(xpath = "//h4[contains(text(),'Billing')]")
	public WebElement billingidemenuLink;

	@FindBy(xpath = "//a[contains(text(),'Ancillary Billing Report')]")
	public WebElement ancillaryBillingreportLink;



	@FindBy(xpath = "//a[contains(text(),'Consolidated Billing Report')]")
	public WebElement consolidatedBillingreportLink;


	@FindBy(xpath = "//select[@name='multiselectproductCategory']/following-sibling::div/button/div")
	public WebElement productcategoryTypearrow;

	@FindBy(xpath = "//label[@class='customCheckBox'][contains(.,'Select All')]")
	public WebElement selectAllcheckbox;

	@FindBy(xpath = "//div[@class='open']")
	public WebElement openarrow;

	@FindBy(xpath = "//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/li/a[contains(text(),'Download')]")
	public WebElement downloadAllreportLink;
	
	@FindBy(xpath = "//a[contains(text(),'Employee & Dependents Master Data Report')]")
	public WebElement masterdatareportLink;


	public void downloadStandardReportForProd()
	{


		try {
			String path=System.getProperty("user.dir");
			Reusables com=new Reusables();
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			com.cleanDirecctory("downloadFolder");
			Thread.sleep(17000);
			function.scrollIntoElement(reportLink, "");
			Thread.sleep(17000);
			function.clickUsingwait(reportLink, "Report Link");
			Thread.sleep(7000);
			
			
			function.clickUsingJavascript(masterdatareportLink, "Report Link");
			Thread.sleep(7000);
			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");

			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(15000);
			WebElement masterdatareporteport=driver.findElement(By.xpath("//tr[td[contains(text(),'Employee & Dependents Master Data Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(masterdatareporteport, "Employee & Dependents Master Data Report");


			function.clickUsingJavascript(masterdatareporteport, "Employee & Dependents Master Data Rport");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedMasterDataReportReport=function.readFileName(path+"\\downloadFolder", "Employee & Dependents Master Data Report");

			if(downloadedMasterDataReportReport.contains("Employee & Dependents Master Data Report"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedMasterDataReportReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedMasterDataReportReport, ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");
			
			
			
			
			function.clickUsingJavascript(deductionreportsidemenuLink, "Deduction Report side menu");
			function.clickUsingJavascript(benefitdeductionreportLink, "Benefit Deduction Report Link");
			function.clickUsingJavascript(selectreportTypearrow, "Report arrow ");
			function.clickUsingwait(fullreporttext, "Full Report Link");
			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(15000);
			
			WebElement benefitdeductionreport=driver.findElement(By.xpath("//tr[td[contains(text(),'Benefits Deduction Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(benefitdeductionreport, "Benefit Deduction Report");

			function.clickUsingJavascript(benefitdeductionreport, "Benefits Deduction report  Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedbenefitdeductionreport=function.readFileName(path+"\\downloadFolder", "Benefits Deduction Report");

			if(downloadedbenefitdeductionreport.contains("Benefits Deduction Report"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedbenefitdeductionreport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedbenefitdeductionreport, ExtentColor.RED));

			}



			com.cleanDirecctory("downloadFolder");

			function.clickUsingJavascript(migrationreportLink, "Migration Report side menu");

			function.clickUsingJavascript(packageeffectivedateTypearrow, "Report arrow ");
			function.clickUsingwait(packageeffectivedateLink, "select first date Link");
			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(15000);
			WebElement migrationreport=driver.findElement(By.xpath("//tr[td[contains(text(),'Migration Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(migrationreport, "Migration Report");



			function.clickUsingJavascript(migrationreport, "migration report  Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedMigrationReport=function.readFileName(path+"\\downloadFolder", "Migration Report");

			if(downloadedMigrationReport.contains("Migration Report"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedMigrationReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedMigrationReport, ExtentColor.RED));

			}


			com.cleanDirecctory("downloadFolder");


			function.clickUsingJavascript(benefitchangereportLink, "benefit change report Link ");

			function.enterDataUsingwait(fromdate_txtbox, "01/01/2023", "Entered from Date");
			function.enterDataUsingwait(todate_txtbox, "12/30/2023", "Entered To Date");

			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(15000);
			WebElement benefitchangereport=driver.findElement(By.xpath("//tr[td[contains(text(),'Benefit Change Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(benefitchangereport, "Benefit change Report");


			function.clickUsingJavascript(benefitchangereport, "benefit change report  Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedBenefitChangeReport=function.readFileName(path+"\\downloadFolder", "Benefit Change Report");

			if(downloadedBenefitChangeReport.contains("Benefit Change Report"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedBenefitChangeReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedBenefitChangeReport, ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");


			function.clickUsingJavascript(billingidemenuLink, "Billing side menu");
			function.clickUsingJavascript(ancillaryBillingreportLink, "Ancillary Billing Report Link");
			Thread.sleep(5000);
			function.enterDataUsingwait(fromdate_txtbox, date, date);
			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(50000);
			WebElement ancillaryBillingreport=driver.findElement(By.xpath("//tr[td[contains(text(),'Ancillary Billing Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(ancillaryBillingreport, "Ancillary Billing Report ");


			function.clickUsingJavascript(ancillaryBillingreport, "ancillary Billing report  Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedancillaryBillingreport=function.readFileName(path+"\\downloadFolder", "Ancillary");

			if(downloadedancillaryBillingreport.contains("Ancillary Billing"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedancillaryBillingreport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedancillaryBillingreport, ExtentColor.RED));

			}
			com.cleanDirecctory("downloadFolder");


			function.clickUsingJavascript(consolidatedBillingreportLink, "Consolidated Billing Report");
			Thread.sleep(5000);
			function.enterDataUsingwait(fromdate_txtbox, date, date);
			function.clickUsingJavascript(productcategoryTypearrow, "Product Category Type Arrow");
			function.clickUsingwait(selectAllcheckbox, "Select All checkbox");
			function.clickUsingwait(openarrow, "Open Arrow");
			function.clickUsingwait(runreportbtn, "Run Rport");
			Thread.sleep(15000);
			WebElement consolidatedBillingReport=driver.findElement(By.xpath("//tr[td[contains(text(),'Consolidated Billing Report.xlsx')]][td[contains(text(),'"+date+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(consolidatedBillingReport, "Consolidated Billing  Report ");

			function.clickUsingJavascript(consolidatedBillingReport, "Consolidated Report Report Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadAllreportLink, "Download Report Link");
			Thread.sleep(25000);
			String downloadedconsolidatedReport=function.readFileName(path+"\\downloadFolder", "Consolidated Billing");


			if(downloadedconsolidatedReport.contains("Consolidated Billing"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedconsolidatedReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedconsolidatedReport, ExtentColor.RED));

			}
			com.cleanDirecctory("downloadFolder");

		} catch (Exception e) {

			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//a[contains(text(),'Clients')]")
	public WebElement clientsLink;

	@FindBy(name="search")
	public WebElement searchtxtbox;

	@FindBy(xpath = "//button[contains(@ng-click,'search')]")
	public WebElement searchLink;

	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;

	@FindBy(xpath = "//a[contains(text(),'Download Benefit Proposal')]")
	public WebElement benefitproposalLink;

	@FindBy(xpath = "//a[contains(text(),'Download Coverage Validation Report')]")
	public WebElement coveragevalidationReportLink;

	@FindBy(xpath = "//a[contains(text(),'File Center')][@href='/broker/fileCenter?t=']")
	public WebElement fileCentreLink;

	@FindBy(xpath = "//a[@data-toggle='dropdown']")
	public WebElement datatogglearrow;

	@FindBy(xpath = "//a[contains(text(),'Download Request')]")
	public WebElement downloadrequestLink;

	@FindBy(xpath = "//button[@aria-expanded='true']/following-sibling::ul/li/a[contains(text(),'Download Benefit Package File')]")
	public WebElement benefitpackageLink;

	@FindBy(xpath = "//button[@aria-expanded='true']/following-sibling::ul/li/a[contains(text(),'Download Coverage Validation Report File')]")
	public WebElement coveragevalidationLink;





	public void downloadBenefitReportForProd()
	{
		String path=System.getProperty("user.dir");
		Reusables com=new Reusables();
		com.cleanDirecctory("downloadFolder");
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("StandardProdReport","LoginData");
			String company=map.get("Company").get(0);
			function.clickUsingJavascript(clientsLink, "Clients Link");
			function.enterDataUsingwait(searchtxtbox, company, company);
			function.clickUsingJavascript(searchLink, "Search Link");
			Thread.sleep(5000);
			WebElement searchedEELink=driver.findElement(By.xpath("//a[span[contains(text(),'"+company+"')]]"));
			function.clickUsingJavascript(searchedEELink, "Searched EE Link");
			function.clickUsingJavascript(threedotLink, "Three dot Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(benefitproposalLink, "Download Benefit Proposal Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(threedotLink, "Three dot Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(coveragevalidationReportLink, "Download Coverage Validation Report Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(datatogglearrow, "global Menu Arrow");
			function.clickUsingJavascript(fileCentreLink, "File Centre Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(downloadrequestLink, "Download Request link");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement benefitpackageReport=driver.findElement(By.xpath("//tr[td[contains(text(),'Benefit Package')]][td[contains(text(),'"+date+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(benefitpackageReport, "benefit package Report");
			function.clickUsingwait(benefitpackageLink, "benefit package Link");
			Thread.sleep(15000);

			String downloadedbenefitpackageReport=function.readFileName(path+"\\downloadFolder", "Benefit");


			if(downloadedbenefitpackageReport.contains("Benefit"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedbenefitpackageReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedbenefitpackageReport, ExtentColor.RED));

			}
			com.cleanDirecctory("downloadFolder");

			WebElement coverageValidationReport=driver.findElement(By.xpath("//tr[td[contains(text(),'Coverage Validation Report')]][td[contains(text(),'"+date+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(coverageValidationReport, "Coverage Validation Report");
			function.clickUsingwait(coveragevalidationLink, "Coverage Validation Link");
			Thread.sleep(15000);
			String downloadedcoverageValidationReport=function.readFileName(path+"\\downloadFolder", "Coverage Validation");

			if(downloadedcoverageValidationReport.contains("Coverage Validation"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded file  "+downloadedcoverageValidationReport, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download file "+downloadedcoverageValidationReport, ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}






	}

}
