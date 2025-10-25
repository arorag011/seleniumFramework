package uzio.phix.pageObjects;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class AdjustmentPayrollRunPage extends BaseTestClass {
	
	
	
	@FindBy(xpath = "//button[contains(.,'Run   Special Payroll')]")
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
	
	@FindBy(xpath = "//h1[contains(.,'Adjustment Payroll Summary')]")
    public WebElement adjustmentpaydetailsheader; 
	
	@FindBy(xpath = "//tr/td[@class='preText width12P ng-scope sorting_1']/a")
	public WebElement eerowdata;
	
	@FindBy(xpath = "//a[contains(text(),'2')][contains(@data-dt-idx,'2')]")
	public WebElement secondEEindexLink;
	
	@FindBy(xpath = "//a[contains(text(),'3')][contains(@data-dt-idx,'3')]")
	public WebElement thirdEEindexLink;
	
	@FindBy(xpath = "//div[@ng-controller='specialEarningDeductionDetailWorkflowController']/div[3]/section")
	public WebElement datatableearningpage;
	
	
	@FindBy(xpath = "//select[@name='payCheckType']/following-sibling::span/span[1]")
	public WebElement paychecktypedd;
	
	@FindBy(xpath = "//li/div[contains(text(),'Adjustment')]")
	public WebElement adjustmentLink;
	
	@FindBy(xpath = "//button[contains(.,'Ok, Got it')]")
	public WebElement okgotitbutton;
	
	
	@FindBy(xpath = "(//label[@id='selectAllHeader'])[3]")
	public WebElement selectallcb;
	
	@FindBy(xpath = "(//label[@id='selectAllHeader'])[1]")
	public WebElement selectallcb1;
	
	@FindBy(id="payDt")
	public WebElement paydatetxtbox;
	
	@FindBy(xpath = "(//div/span[contains(text(),'Pay Date falls on a bank holiday.')])[2]")
	public List<WebElement> paydatefalltxt;
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void adjustmentPayrollRun()
	{
		
		
		try {
		
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String onedayBack=ApplicationCommonFunction.cuurrentDateMinusOneDaysExcludingWeeknds();
			String fromdate=function.changedDate7DayBack(date);
			function.clickUsingJavascript(specialpayrollrunlink, "Run Special Payroll");
			Thread.sleep(7000);
			function.moveToElement(paychecktypedd, "");
			function.clickUsingJavascript(paychecktypedd, "Adjustment arrow Link");
			function.moveToElement(adjustmentLink, "");
			function.clickUsingwait(adjustmentLink, "Adjustment Link");
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			function.clickUsingwait(payfrequencyLink, "Pay frequency arrow Link");
			WebElement weeklyfrequency=driver.findElement(By.xpath("//ul/li[contains(.,'Bi-Weekly')]"));
			function.clickUsingwait(weeklyfrequency, "Bi-Weekly Pay frequency arrow Link");
			function.enterDataUsingwait(rangefromtxtbox, fromdate, "From date "+fromdate+" entered");
			function.enterDataUsingwait(rangetotxtbox, onedayBack, "TO date "+onedayBack+" entered");
			
			  SimpleDateFormat f = new SimpleDateFormat("EEEE");
		      String str = f.format(new Date());
		      if(str.equals("Friday") || str.equals("Saturday")||str.equals("Sunday"))
		      {
		    	  
		    	 String paydate= function.cuurrentDatePlusthreeDays();
			function.enterDataUsingwait(paydatetxtbox, paydate, "Pay  date "+paydate+" entered");
		      }
		      else
		      {
					function.enterDataUsingwait(paydatetxtbox, todayDate, "Pay  date "+todayDate+" entered");
  
		      }
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			function.clickUsingJavascript(contributionyesrb, "Contribution yes radio button");
			function.clickUsingJavascript(deductionyesrb, "Deduction yes radio button");
			function.clickUsingJavascript(continuebtn, "Continue button");
			Thread.sleep(7000);
			int oksize=driver.findElements(By.xpath("//button[contains(.,'Ok, Got it')]")).size();
			if(oksize>0)
			{
			function.clickUsingJavascript(okgotitbutton, "Ok Got it button");
			}
			if(paydatefalltxt.size()>0)
			{
				todayDate=function.cuurrentDatePlusMonth(2);
				function.enterDataUsingwait(paydatetxtbox, todayDate, "Pay  date "+todayDate+" entered");

				
			}
			function.isElementPresent(datatableearningpage, "Earning landing screen verified");
			function.clickUsingwait(uipage.selectalleecb, "select All EE checkbox");
			
			function.clickUsingJavascript(continuebtn, "Continue button");
			Thread.sleep(5000);
			function.clickUsingJavascript(continuebtn, "Continue button");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void verifySpecialPayrollGrid()
	{
		
		
		try {
			
			
			
			  Thread.sleep(5000);
			function.isElementPresent(adjustmentpaydetailsheader, "Adjustment Pay Details header data Present");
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
            Thread.sleep(9000);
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
			
			
			
			  Thread.sleep(5000);
			function.isElementPresent(adjustmentpaydetailsheader, "Adjustment Pay Details header data Present");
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
            Thread.sleep(9000);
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
			
			
			
			  Thread.sleep(5000);
			function.isElementPresent(adjustmentpaydetailsheader, "Adjustment Pay Details header data Present");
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
            Thread.sleep(9000);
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
            Thread.sleep(9000);
            int eethirdPageData=driver.findElements(By.xpath("//tr/td[@class='preText width12P ng-scope sorting_1']/a")).size();
            if(eethirdPageData==5)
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
