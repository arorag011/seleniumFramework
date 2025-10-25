package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class TimeOffPolicySetUPAndAssignToEEPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//h4[contains(.,'Time Off')]")
	public WebElement timeOffheader;


	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Time Off']")
	public WebElement timeoffenterbutton;

	@FindBy(xpath = "//a[contains(.,'Home')]")
	public WebElement homebutton;
	
	@FindBy(xpath = "//span[contains(.,'Add and Review Policies')]")
	public WebElement addreviewpoliciesbutton;
	
	
	@FindBy(xpath = "//button[@class='btn btn-default pull-right']/span")
	public WebElement actionarrowbutton;
	
	
	@FindBy(xpath = "//button[contains(.,'Add Policy')]")
	public WebElement addpolicybutton;
	
	
	@FindBy(xpath = "//button[contains(.,'Holiday Calendar')]")
	public WebElement holidaycalendarbutton;
	
	
	@FindBy(id="policyName")
	public WebElement policyNametxtbox;
	
	@FindBy(xpath = "//label[@for='Paid']")
	public WebElement paipersonalrb;
	
	@FindBy(xpath = "//label[@for='Unpaid']")
	public WebElement unpaidrb;
	
	@FindBy(xpath = "//label[@for='Sick']")
	public WebElement sickrb;
	
	@FindBy(id="policyStartDate")
    public WebElement policystartdatetxtbox;
	
	@FindBy(xpath = "//label[@for='noDate']")
	public WebElement noDaterb;
	
	@FindBy(id="policyEndDate")
    public WebElement policyenddatetxtbox;
	
	@FindBy(xpath = "//select[@id='accrualMethod']/following-sibling::span/span[1]")
	public WebElement accrualmethodarrowdd;
	
	
	@FindBy(xpath = "//li[contains(.,'Bi-Weekly')]")
	public WebElement biweeklylink;
	
	
	@FindBy(id="accrualAmount")
	public WebElement accrualamounttxtbox;
	
	
	@FindBy(xpath = "//label[@for='isAccrualProrated_Yes_']")
	public WebElement isproratedyesrb;
	
	
	@FindBy(xpath = "//label[@for='isAccrualProrated_No_']")
	public WebElement isproratednorb;
	
	@FindBy(xpath = "//select[@id='carryOverOnStrategy']/following-sibling::span/span[1]")
	public WebElement accrualbalanceresetarrowLink;
	
	
	@FindBy(xpath = "//li[contains(.,'Calendar Year')]")
	public WebElement calendaryearLink;
	
	@FindBy(xpath = "//select[@id='approver']/following-sibling::span/span[1]")
	public WebElement approvaltimerequestarrowLink;
	
	
	@FindBy(xpath = "//li[contains(.,'Reporting Manager')]")
	public WebElement reportingmanagerLink;
	
	
	
	
	@FindBy(xpath = "//select[@name='workDays']/following-sibling::div/button/div")
	public WebElement dayofworkweekarrowLink;
	
	@FindBy(xpath = "//label[input[@name='selectAllworkDays']]")
	public WebElement selectallcb;
	
	@FindBy(xpath = "//button[contains(.,'Holiday')]")
	public WebElement addholidaybutton;
	
	
	@FindBy(id="holidayName")
	public WebElement holidaynametxtbox;
	
	
	
	@FindBy(id="holidayDate")
	public WebElement holidaydatetxtbox;
	
	
	
	@FindBy(xpath = "//select[@id='applicableHoliday']/following-sibling::span/span[1]")
	public WebElement applicableholdayarrowLink;
	
	@FindBy(xpath = "//select[@id='dayOfWeek']/following-sibling::span/span[1]")
	public WebElement dayofweekarrowLink;
	
	@FindBy(xpath = "//li[contains(.,'All Employee')]")
	public WebElement allemployeeLink;
	
	@FindBy(xpath = "//button[contains(.,'Save')][not(contains(.,'More'))]")
	public WebElement savebutton;
	
	
	@FindBy(xpath = "//button[contains(.,'Go to Time Off')]")
	public WebElement gototimeoffbutton;
	
	
	@FindBy(xpath = "//div[@class='open']")
	public WebElement openarrowlink;
	
	@FindBy(id="workingHours")
	public WebElement workinghourstxtbox;
	
	@FindBy(xpath = "//span[contains(.,'Save and Continue')]")
	public WebElement saveandcontinuebutton;
	
	@FindBy(xpath = "//a[contains(text(),'Next')]")
	public WebElement nextbutton;
		
	
    @FindBy(xpath = "//div[contains(text(),'Balance')]/following-sibling::div")
    public WebElement leavebalance;
    
    @FindBy(xpath = "//button[contains(.,'Request Time Off ')]")
    public WebElement requesttimeoffbutton;
    
    @FindBy(id="timeOffFrom")
    public WebElement fromdatettxbox;
    
    @FindBy( id="timeOffTo")
    public WebElement todatettxbox;
    
    @FindBy(xpath = "//select[@id='leavePolicyUserInstanceId']/following-sibling::span/span[1]")
    public WebElement timeofftypearrowLink;
    
    @FindBy(xpath = "//textarea")
    public WebElement commenttxbox;
    
    @FindBy(xpath="//button[contains(.,'Submit')]")
    public WebElement submitbutton;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	public void setupAllPolicy()
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "PolicyData");

			function.clickUsingJavascript(homebutton, "Home Button");
			Thread.sleep(5000);
			function.moveToelementAndclickUsingAction(timeOffheader, timeoffenterbutton, "click on Time Off");
			function.clickUsingJavascript(addreviewpoliciesbutton, "Add review policies button");
		
			int size=map.get("Policy Type").size();
			for(int i=0;i<size;i++)
			{
				
				function.clickUsingJavascript(actionarrowbutton, "Action Arrow Button");
				function.clickUsingJavascript(addpolicybutton, "Add Policy Button");
				function.enterDataUsingwait(policyNametxtbox, map.get("Policy Name").get(i), ""+map.get("Policy Name").get(i)+" entered");
				
				if(map.get("Policy Type").get(i).equals("Paid"))
				{
					
					function.clickUsingJavascript(paipersonalrb, "Paid Personal Dropdown");

				}
				else if(map.get("Policy Type").get(i).equals("Sick"))
				{
					function.clickUsingJavascript(sickrb, "Paid Sick Radio button");

				}

				String monthfirstdate=function.firstDayOfMonth();
				
				function.enterDataUsingwait(policystartdatetxtbox, monthfirstdate, ""+monthfirstdate+" entered");

				function.clickUsingJavascript(noDaterb, "No End Date check box");
				
				String endyearDate=function.lastDayOfYear();

				function.enterDataUsingwait(policyenddatetxtbox, endyearDate, ""+endyearDate+" entered");
				
				
				function.clickUsingJavascript(accrualmethodarrowdd, "Accrual Method arrow dropdown");
				function.clickUsingwait(biweeklylink, "Bi-Weekly Link");
				function.enterDataUsingwait(accrualamounttxtbox, map.get("Accrual Amount").get(i), ""+map.get("Accrual Amount").get(i)+" entered");
				
				
				if(map.get("Proration").get(i).equals("Yes"))
				{
					
					function.clickUsingJavascript(isproratedyesrb, "Yes radio button");

				}
				else if(map.get("Proration").get(i).equals("No"))
				{
					function.clickUsingJavascript(isproratednorb, "No Radio button");

				}
				
				function.clickUsingJavascript(accrualbalanceresetarrowLink, "When does the accrual balance reset? arrow dropdown");
				function.clickUsingwait(calendaryearLink, "Calendar Link");
				
				function.clickUsingJavascript(approvaltimerequestarrowLink, "When does the accrual balance reset? arrow dropdown");
				function.clickUsingwait(reportingmanagerLink, "Reorting Manager Link");
				
				
				//function.clickUsingJavascript(dayofworkweekarrowLink, "Days of the work week arrow dropdown");
				//function.clickUsingJavascript(selectallcb, "Select All cb");
				//function.clickUsingJavascript(selectallcb, "Select All cb");
				//WebElement day=driver.findElement(By.xpath("//label[input[@value='"+daytoday+"']]"));
				//function.clickUsingJavascript(day, "Current Day  cb");
				//function.clickUsingJavascript(openarrowlink, "close dop down");
				function.clickUsingJavascript(dayofweekarrowLink, "Days of the work week arrow dropdown");
				String daytoday=function.getCurrentDay();
				WebElement dayofweek=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+daytoday+"')]"));
				function.clickUsingwait(dayofweek, "Selected Today day");
				
				
				function.enterDataUsingwait(workinghourstxtbox, map.get("Hours").get(i), ""+map.get("Hours").get(i)+" entered");
				

				function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");

				
			}
			
			
			function.clickUsingJavascript(actionarrowbutton, "Action Arrow Button");
			function.clickUsingJavascript(holidaycalendarbutton, "Holiday Calendar Button");
			function.clickUsingJavascript(addholidaybutton, "Add Holiday  Button");
			String currentdatePlusOneDay=function.cuurrentDatePlusOneDays();
			function.enterDataUsingwait(holidaynametxtbox, "General Holiday", "General Holiday entered");
			function.enterDataUsingwait(holidaydatetxtbox, currentdatePlusOneDay, ""+currentdatePlusOneDay+" entered");
			function.clickUsingJavascript(applicableholdayarrowLink, "This holiday is Applicable for arrow dropdown");
			function.clickUsingwait(allemployeeLink, "All employee Link");
			function.clickUsingJavascript(savebutton, "Save button");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
		
		@FindBy(xpath = "//a[contains(.,'HR Functions')]")
		public WebElement hrfunctionLink;
		
		
		@FindBy(xpath = "//button[contains(.,'Assign Time Off Policy')]")
		public WebElement assigntimepolicybutton;
	
	public void assignPolicyToEE()
	{
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "EEData");
			Map<String, List<String>> policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "PolicyData");

			int size=map.get("EmailId").size();
			for(int i=0;i<size;i++)
			{
				function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");

			String emailid=map.get("EmailId").get(i);
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+emailid.replace("uzio", "").replace("@test.com", "")+"')]"));
			
			function.clickUsingJavascript(eeLink, ""+emailid.replace("uzio", "").replace("@mailinator.com", "")+" Link");
			function.clickUsingJavascript(hrfunctionLink, "HR Function Tab");
			function.clickUsingJavascript(assigntimepolicybutton, "Assign Time Off Policy");
			
			WebElement policyname=driver.findElement(By.xpath("//label[contains(.,'"+policymap.get("Policy Name").get(i)+"')]"));
			function.clickUsingJavascript(policyname, ""+policymap.get("Policy Name").get(i)+" Policy name Link");
			function.clickUsingJavascript(savebutton, "Save button");

			
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
		
	
		public void policyIdentifier()
		{
			
			try {
				Map<String, List<String>> policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "PolicyData");
				function.clickUsingJavascript(homebutton, "Home Button");
				Thread.sleep(5000);
				function.moveToelementAndclickUsingAction(timeOffheader, timeoffenterbutton, "click on Time Off");
				int size=policymap.get("Policy Name").size();
				for(int i=0;i<size;i++)
				{
				String policyidentfier="";
				String url=driver.findElement(By.xpath("//div[h4[contains(.,'"+policymap.get("Policy Name").get(i)+"')]]/following-sibling::div[2]/a[1]")).getAttribute("href");
				 String policyidentfierold[]=url.split("policy/");
				 policyidentfier=policyidentfierold[1];
				 ExcelUtils.setExcelSingleCellValue("TimeOffTestData", "PolicyData",i+1, 5, policyidentfier);
				
				if(i%6==0)
				{
					
					function.clickUsingJavascript(nextbutton, "Next Button");
					
				}
				
				
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			
		}
		
	
     public void executequeryForLeaveBalance(String PolicyIdentifier,String Environment)
     {
    	 try {
    		 String DBUrl=Reusables.DevPropReader("DBURL", Environment);
    		 String DBport=Reusables.DevPropReader("port", Environment);
    		 String DBSID=Reusables.DevPropReader("SID", Environment);
    		 String DBUserName=Reusables.DevPropReader("UserName", Environment);
    		 String DBPassword=Reusables.DevPropReader("Password", Environment);
    		 DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);

    		 String query ="update SCHEDULER_EVENTS set CRON_EXPRESSIONS='0 0/5 * 1/1 * ? *' where ENTITY_ID = '"+PolicyIdentifier+"'";
    		 String commitQuery="commit";

    		 DBUtils.executeQuery(query);
    		 DBUtils.executeQuery(commitQuery);
    		 
		} catch (Exception e) {
			e.printStackTrace();
		}
    	 
     }


     
     public void checkLeaveBalanceAndApplyLeaveByER(int i)
     {
    	 
    	 try {

    		 Map<String, List<String>> policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "PolicyData");
    		 Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "EEData");

    		 function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");

    		 String emailid=map.get("EmailId").get(i);
    		 WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+emailid.replace("uzio", "").replace("@test.com", "")+"')]"));

    		 function.clickUsingJavascript(eeLink, ""+emailid.replace("uzio", "").replace("@mailinator.com", "")+" Link");
    		 function.clickUsingJavascript(hrfunctionLink, "HR Function Tab");
    		 String currentDate= function.cuurrentDateExclusingweeknds();
    		 String currentDateOnedayBack=function.cuurrentDateMinusOneDays();
    		 String currentleave=leavebalance.getText();
    		 function.clickUsingJavascript(requesttimeoffbutton, "Request time off button");
    		 function.enterDataUsingwait(fromdatettxbox, currentDate, ""+currentDate+" entered");
    		 function.enterDataUsingwait(todatettxbox, currentDate, ""+currentDate+" enetred");
    		 function.clickUsingJavascript(timeofftypearrowLink, "Time Off type arrow Link");

    		 String policy=policymap.get("Policy Name").get(i);
    		 WebElement policyname= driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+policy+"')]"));
    		 function.clickUsingwait(policyname, "Policy Name Link");
    		 function.enterDataUsingwait(commenttxbox, ""+policy+" "+currentDate+"",  ""+policy+" Today Date");
    		 function.clickUsingJavascript(submitbutton, "Submit Button");
    		 String date=currentDate+" to "+currentDate;
    		 WebElement appliedLeaveRow=driver.findElement(By.xpath("//tr[td[contains(.,'"+date+"')]][td[contains(.,'"+policy+"')]][td[contains(.,'1.00 Days')]][td[contains(.,'Approved')]]"));
    		 function.isElementPresent(appliedLeaveRow, "Sucessfully Applied Leave for current date ");
    		
    		 
    		 String AfteroneAppliedleave=leavebalance.getText().split(" ")[0];
    		 int updatedAfteroneAppliedleave=(int)Double.parseDouble(AfteroneAppliedleave);
    		 String updatedCurrentLeave=String.valueOf((int)Double.parseDouble(currentleave.split(" ")[0])-1);
    		 SoftAssert assertCheck=new SoftAssert();
    		 assertCheck.assertEquals(String.valueOf(updatedAfteroneAppliedleave), updatedCurrentLeave);
    		 
    		 function.enterDataUsingwait(fromdatettxbox, currentDateOnedayBack, ""+currentDateOnedayBack+" entered");
    		 function.enterDataUsingwait(todatettxbox, currentDateOnedayBack, ""+currentDateOnedayBack+" enetred");
    		 function.clickUsingJavascript(timeofftypearrowLink, "Time Off type arrow Link");

    		 function.clickUsingJavascript(policyname, "Policy Name Link");
    		 function.enterDataUsingwait(commenttxbox, ""+policy+" "+currentDateOnedayBack+"",  ""+policy+" Today Date");

    		 function.clickUsingJavascript(submitbutton, "Submit Button");
    		 
    		 
    		 String AftersecondAppliedleave=leavebalance.getText().split(" ")[0];
    		 
    		 int updatedAfterseocndAppliedleave=(int)Double.parseDouble(AftersecondAppliedleave);
    		 String updatedsecondleaveLeave=String.valueOf((int)Double.parseDouble(updatedCurrentLeave.split(" ")[0])-1);
    		 
    		 assertCheck.assertEquals(updatedAfterseocndAppliedleave, updatedsecondleaveLeave);

    		 
    		 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	 
    	 
     }
     
     
     
     public void applytimeOffperformance()
 	{

 		try {

 			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
 			Thread.sleep(10000);
 			
 			for(int k=980;k<985;k++)
 			{
 				WebElement link=driver.findElement(By.xpath("((//button[contains(@ng-click,'search')])[1]//span)[2]"));
				function.clickUsingJavascript(link, "");
				WebElement f=driver.findElement(By.id("searchForFocus"));
				function.enterDataAndPressEnterkey(f, String.valueOf(k), "");
				
						WebElement eelinkt1 = driver
								.findElement(By.xpath("(//tr/td/a[contains(@href,'employee')])[1]"));

						String date = "03/23/2023";
						function.clickUsingJavascript(eelinkt1, "");
						Thread.sleep(10000);
						WebElement timeoff = driver.findElement(
								By.xpath("//li/a[contains(text(),'Time Off')][@ng-click='selectTab(tab)']"));
						function.clickUsingJavascript(timeoff, "");
						Thread.sleep(3000);
						WebElement retimeoff = driver
								.findElement(By.xpath("//button[contains(text(),'Request Time Off')]"));
						function.clickUsingJavascript(retimeoff, "");
						WebElement policydd = driver.findElement(By.id("leavePolicyUserInstanceId-button"));
						function.clickUsingwait(policydd, "");
						WebElement policyname = driver.findElement(
								By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'Paid Policy')]"));
						function.clickUsingwait(policyname, "");
						WebElement from = driver.findElement(By.xpath("(//input[@placeholder='MM/DD/YYYY'])[1]"));
						function.enterDataUsingwait(from, date, "");
						WebElement to = driver.findElement(By.xpath("(//input[@placeholder='MM/DD/YYYY'])[2]"));
						function.enterDataUsingwait(to, date, "");
						Thread.sleep(10000);
						WebElement submit = driver.findElement(By.xpath("//button[contains(text(),'Submit')]"));

						function.clickUsingJavascript(submit, "");
						Thread.sleep(17000);
						WebElement eelink = driver.findElement(
								By.xpath("//ul[@class='breadcrumbs ng-scope']/li/a[contains(text(),'Employees')]"));

						function.clickUsingJavascript(eelink, "");
					
				
 			}
 		} catch (Exception e) {
 			e.printStackTrace();
 		}


 	}




}

