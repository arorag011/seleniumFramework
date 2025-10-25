package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class SpecialPayrollRunPage extends BaseTestClass {
	
	
	
	@FindBy(xpath = "//button[contains(.,'Special Payroll')]")
	public WebElement specialpayrollrunlink;
	
	@FindBy(xpath = "//select[@name='payFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyLink;

	
	@FindBy(id="rangeFrom")
	public WebElement rangefromtxtbox;
	
	@FindBy(id="rangeTo")
	public WebElement rangetotxtbox;
	
	@FindBy(xpath = "//label[@for='DeductionsYes']")
	public WebElement deductionyesrb;
	
	
	@FindBy(xpath = "//label[@for='ContributionsYes']")
	public WebElement contributionyesrb;

	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continueyesbutton;
	
	@FindBy(xpath = "//div[@class='dataTables_scrollBody']//tbody/tr[1]/td[4]//span[@class='bootstrap-switch-label']")
	public WebElement paymentmethodadamee;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebtn;
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;
	
	@FindBy(xpath = "//label[@class='customCheckBox customPayrollCheckBox active']")
	public WebElement selectaallcb;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continueBtn;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelLink;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//strong[contains(.,'Current Payroll')]")
	public WebElement currentpayrolltxt;
	@FindBy(xpath = "//strong[contains(.,'Last Payroll')]")
	public WebElement lastpayrolltxt;
	
	@FindBy(xpath = "//div[contains(@ng-bind-html,'dashboardPayrollData.lastPayroll.grossPay')]")
	public WebElement Grosspaytxt;
	
	@FindBy(xpath = "//div[contains(@ng-bind-html,'dashboardPayrollData.lastPayroll.netPay')]")
	public WebElement netpaytxt;
	
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;
	
	@FindBy(xpath = "//div[@class='dataTables_scrollBody']//tbody/tr[1]/td[4]//span[@class='bootstrap-switch-handle-off bootstrap-switch-default']")
	public WebElement paymentmethodchangedIcon;
	
	@FindBy(xpath = "//h1[contains(.,'Special Payroll Summary')]")
    public WebElement specialpaydetailsheader;
	
	@FindBy(xpath = "//tr/td[@class='preText width12P ng-scope sorting_1']/a")
	public WebElement eerowdata;
	
	@FindBy(xpath = "//a[contains(text(),'2')][contains(@data-dt-idx,'2')]")
	public WebElement secondEEindexLink;
	
	@FindBy(xpath = "//a[contains(text(),'3')][contains(@data-dt-idx,'3')]")
	public WebElement thirdEEindexLink;
	
	@FindBy(xpath = "//div[@class='dataTables_scroll']")
	public WebElement datatableearningpage;
	
	public static String payperiodBasic="";
	public static String paydate="";
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void specialPayrollRun()
	{
		
		
		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String fromdate=function.changedDate7DayBack(date);
			function.clickUsingJavascript(specialpayrollrunlink, "Run Special Payroll");
			Thread.sleep(7000);
			function.moveToElement(payfrequencyLink, "Pay frequency arrow Link");

			function.clickUsingJavascript(payfrequencyLink, "Pay frequency arrow Link");
			WebElement weeklyfrequency=driver.findElement(By.xpath("//ul/li[contains(.,'Bi-Weekly')]"));
			function.clickUsingwait(weeklyfrequency, "Bi-Weekly Pay frequency arrow Link");
			function.enterDataUsingwait(rangefromtxtbox, fromdate, "From date "+fromdate+" entered");
			function.enterDataUsingwait(rangetotxtbox, date, "TO date "+date+" entered");
			function.clickUsingJavascript(contributionyesrb, "Contribution yes radio button");
			function.clickUsingJavascript(deductionyesrb, "Deduction yes radio button");
			function.clickUsingJavascript(continuebtn, "Continue button");
			uipage.clickGotItButton();
			
			function.isElementPresent(uipage.columnlink, "Earning landing screen verified");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public String specialPayrollRunWithApplyDeduction()
	{
		
		
		
		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String fromdate=function.changedDate7DayBack(date);
			
			function.clickUsingJavascript(specialpayrollrunlink, "Run Special Payroll");
			function.clickUsingwait(payfrequencyLink, "Pay frequency arrow Link");
			WebElement weeklyfrequency=driver.findElement(By.xpath("//ul/li[contains(.,'Bi-Weekly')]"));
			function.clickUsingwait(weeklyfrequency, "Bi-Weekly Pay frequency arrow Link");
			function.enterDataUsingwait(rangefromtxtbox, fromdate, "From date "+fromdate+" entered");
			function.enterDataUsingwait(rangetotxtbox, date, "TO date "+date+" entered");
			function.clickUsingJavascript(contributionyesrb, "Contribution yes radio button");
			function.clickUsingJavascript(deductionyesrb, "Deduction yes radio button");
			
			payperiodBasic="UZIO Special Payroll "+fromdate+" "+date;
			System.out.println("Payperiod "+payperiodBasic);
			paydate=driver.findElement(By.id("payDt")).getAttribute("value");
			System.out.println("Pay Date "+paydate);
			function.clickUsingJavascript(continuebtn, "Continue button");
			uipage.clickGotItButton();		
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paydate;
		
		
		
	}
	
	
	public void verifySpecialPayrollGrid()
	{
		
		
		try {
			
			
			Thread.sleep(12000);
			
			function.isElementPresent(specialpaydetailsheader, "Special Pay Details header data Present");
			function.isElementPresent(eerowdata, "All 5 EE row data Present");
			int eefirstPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eefirstPageData==5)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eefirstPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify "+eefirstPageData+" in UI ", ExtentColor.GREEN));

				
			}
            
            
            function.clickUsingJavascript(secondEEindexLink, "clicked on 2 Link");
            Thread.sleep(7000);
            int eesecondPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eesecondPageData==2)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eesecondPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify "+eesecondPageData+" in UI ", ExtentColor.GREEN));

				
			}
			
			int size=driver.findElements(By.xpath("//div[contains(@class,'payroll-tax-details-box-content')]")).size();
			if(size==3)
			{
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Tax ,Debit and Liabilities ", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify All Tax ,Debit and Liabilities in UI ", ExtentColor.GREEN));

				
			}
			getScreenshot("SpecialPayrollGrid");
			
		} catch (Exception e) {
			getScreenshot("SpecialPayrollGrid");
			e.printStackTrace();
		}
		
	}
	
	public void verifySpecialPayrollGridForCO()
	{
		
		
		try {
			
			
			Thread.sleep(7000);
			
			function.isElementPresent(specialpaydetailsheader, "Special Pay Details header data Present");
			function.isElementPresent(eerowdata, "All 5 EE row data Present");
			int eefirstPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eefirstPageData==5)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eefirstPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify "+eefirstPageData+" in UI ", ExtentColor.RED));

				
			}
            
            
            function.clickUsingJavascript(secondEEindexLink, "clicked on 2 Link");
            Thread.sleep(7000);
            int eesecondPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eesecondPageData==3)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eesecondPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify "+eesecondPageData+" in UI ", ExtentColor.RED));

				
			}
			
			int size=driver.findElements(By.xpath("//div[contains(@class,'payroll-tax-details-box-content')]")).size();
			if(size==3)
			{
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Tax ,Debit and Liabilities ", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify All Tax ,Debit and Liabilities in UI ", ExtentColor.RED));

				
			}
			
			
		} catch (Exception e) {
			getScreenshot("SpecialPayrollGrid");
			e.printStackTrace();
		}
		
	}
	
	
	public void verifySpecialPayrollGridForPA()
	{
		
		
		try {
			
			
			Thread.sleep(7000);
			
			function.isElementPresent(specialpaydetailsheader, "Special Pay Details header data Present");
			function.isElementPresent(eerowdata, "All 5 EE row data Present");
			int eefirstPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eefirstPageData==5)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eefirstPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify "+eefirstPageData+" in UI ", ExtentColor.RED));

				
			}
            
            
            function.clickUsingJavascript(secondEEindexLink, "clicked on 2 Link");
            Thread.sleep(7000);
            int eesecondPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eesecondPageData==5)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eesecondPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify "+eesecondPageData+" in UI ", ExtentColor.RED));

				
			}
            function.clickUsingJavascript(thirdEEindexLink, "clicked on 3 Link");
            Thread.sleep(7000);
            int thirdPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(thirdPageData==5)
            {

				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified "+eesecondPageData+" EE", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify "+eesecondPageData+" in UI ", ExtentColor.RED));

				
			}
			
			
			int size=driver.findElements(By.xpath("//div[contains(@class,'payroll-tax-details-box-content')]")).size();
			if(size==3)
			{
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Tax ,Debit and Liabilities ", ExtentColor.GREEN));

			}
			
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify All Tax ,Debit and Liabilities in UI ", ExtentColor.RED));

				
			}
			
			
		} catch (Exception e) {
			getScreenshot("SpecialPayrollGrid");
			e.printStackTrace();
		}
		
	}
	
	@FindBy(xpath = "//button[contains(.,'Skip For Now')]")
	public WebElement skipfornowbutton;
	
	public void clickOnSkipNowButton()
	{
		
		try {
			
			int size=driver.findElements(By.xpath("//button[contains(.,'Skip For Now')]")).size();
			if(size>0)
			{
			function.clickUsingJavascript(skipfornowbutton, "Skip For Now");
			}
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void lastPayrollRun()
	{
		
		
		try {
			function.isElementPresent(currentpayrolltxt, "Current Payroll");
			function.isElementPresent(lastpayrolltxt, "Last Payroll");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void cancelPayrollAndverifyPage()
	{
		
		try {
			
			function.clickUsingJavascript(cancelLink, "Cancel Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(7000);
			function.isElementPresent(startRegularPayrollBtn, "Start Regular Payroll");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}
	
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	public void clickOnStartRegularPayroll()
	{
		function.clickUsingwait(startRegularPayrollBtn, "StartRegularPayroll");
	}
	
	
	
	   

	
	public void clickOnContinueButton()
	{
		try {
			 Thread.sleep(12000);
			 function.clickUsingJavascript(continueBtn, "Continue button");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	

	
	
}
