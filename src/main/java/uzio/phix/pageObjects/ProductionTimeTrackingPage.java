package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class ProductionTimeTrackingPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
   @FindBy(xpath = "//a[contains(.,'Bar, Adam')]")
   public WebElement adamBarLink;
   
   @FindBy(xpath = "//a[span[contains(.,'Reports')]]")
   public WebElement reportsLink;
   
   @FindBy(xpath = "//h4[contains(.,'Time Off and Time Tracking Reports')]")
   public WebElement timeoffReportLink;
   
   @FindBy(xpath = "//h4[contains(.,'Time Tracking')]")
   public WebElement timetrackingheader;
   
   @FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Schedule and Time Tracking']")
   public WebElement timetrackingLink;
   
   @FindBy(xpath = "//a[contains(.,'Time Tracking')]")
   public WebElement timetrackingnewuiLink;
   
   @FindBy(xpath = "//ul[@class='breadcrumbs']/li/a[contains(text(),'Time Tracking')]")
   public WebElement timetrackingtopuiLink;
   
   
   
   @FindBy(xpath = "//button[contains(.,'Show Time Entries')]")
   public WebElement showtimeentriesbutton;
   
   @FindBy(xpath = "//button[contains(.,'Show Payroll Hours')]")
   public WebElement showpayrollhoursbutton;
   
   @FindBy(xpath ="(//button[@class='hc-three-dots'])[1]")
   public WebElement threedoteebutton;
   
   @FindBy(xpath = "(//button[@class='hc-three-dots'])[12]")
   public WebElement threedotfututreLink;
   
   @FindBy(xpath ="(//button[@class='hc-three-dots'])[2]")
   public WebElement breakthreedoteebutton;
   
   @FindBy(xpath = "(//div[@class='visibleOnHover']/button[contains(text(),'Add Time Entry')])[1]")
   public WebElement addtimeentryLink;
   
   @FindBy(xpath = "(//select[@name='jobcodeSelect']/following-sibling::span/span[1]/span/span)[2]")
   public WebElement jobselectddarrow;
   
   @FindBy(xpath = "//label[contains(.,'Break Entry')]")
   public WebElement breakLink;
   
   @FindBy(xpath = "//button[contains(.,'Add Break')]")
   public WebElement updatedbreakLink;
   
   @FindBy(xpath = "//li[contains(.,'Testing')]")
   public WebElement testingLink;
   
   @FindBy(xpath = "//span[contains(text(),'001 - Primary Job')]")
   public WebElement primaryJobLink;
   
   @FindBy(xpath = "//li[contains(.,'Development')]")
   public WebElement devlopmentLink;
   
   @FindBy(id="addClockinTime")
   public WebElement clocktimeintxtbox;
   
   @FindBy(name="addClockOutTime")
   public WebElement clockoutxtbox;
   
   @FindBy(id="editClockinTime")
   public WebElement editclocktimeintxtbox;
   
   @FindBy(name="editClockOutTime")
   public WebElement editclockoutxtbox;
   
   @FindBy(id="note")
   public WebElement notestxtarea;
   
   @FindBy(xpath = "//button[contains(.,'Save')]")
   public WebElement savebutton;
   
   
   @FindBy(xpath = "//input[@id='inTime_0']")
   public WebElement breakentrytimetxtbox;
   
   
   @FindBy(xpath = "//input[@id='outTime_0']")
   public WebElement breakouttimetxtbox;
   
   
   @FindBy(xpath = "//abbr[contains(.,'Modified')]")
   public WebElement modifiedtxt;
   
   @FindBy(xpath = "//a[contains(text(),'Edit')]")
   public WebElement edittimeentry;
   
   @FindBy(xpath = "//button[contains(.,'Yes')]")
   public WebElement yesbtn;
   
   @FindBy(xpath = "(//a[contains(.,'Delete')])[2]")
   public WebElement deletetimeentrybtn;
   
   @FindBy(xpath = "(//a[contains(.,'Delete')])[1]")
   public WebElement deletetimeentry1btn;
   
   @FindBy(xpath = "//div[div[contains(@class,'prevBtn')]][div[contains(@class,'nextBtn')]]")
   public WebElement nextandprevButton;
   
   @FindBy(xpath = "//div[div[@class='prevBtn disabled']][div[@class='nextBtn']]")
   public WebElement nextdisableandprevButton;
   
   @FindBy(xpath = "//div[contains(text(),'Previous')]")
   public WebElement backbutton;
   
   @FindBy(xpath = "//button[contains(.,'Download Report')]")
   public WebElement downloadlink;
   
   @FindBy(xpath = "//a[contains(.,'Payroll Hours Summary Report')]")
   public WebElement payrollhoursesummaryreportlink;
   
   @FindBy(xpath = "//a[contains(.,'Time Entries Report')]")
   public WebElement timentrieslink;
 
   @FindBy(xpath = "//tr[td[contains(.,'Payroll Hours Summary Report')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']")
   public WebElement payrollhoursesummaryreportrowdata;
   
   @FindBy(xpath = "//tr[td[contains(.,'Time Entries Report')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']")
   public WebElement timeentriesreportrowdata;
   
   
   @FindBy(xpath = "//a[contains(.,'Test, Aaron')]")
   public WebElement aarontestlink;
   
   @FindBy(xpath = "//a[contains(.,'Test, Adam')]")
   public WebElement adamTestLink;
   
   @FindBy(xpath = "//a[contains(.,'Test, Aiken')]")
   public WebElement aikentestlink;
   
   
   @FindBy(xpath = "//a[contains(.,'Test, Aldrich')]")
   public WebElement aldrichestlink;
   
   @FindBy(xpath = "//a[contains(.,'Test, Alexander')]")
   public WebElement alexandertestlink;
 	
   
   @FindBy(xpath = "//button[contains(.,'Approve All Employees')]")
   public WebElement approveallemployee;
 	
   @FindBy(xpath = "//button[contains(.,'Sync Hours to Payroll')]")
   public WebElement synchourpayrollbutton;
   
   @FindBy(xpath = "//button[@class='close']/span[1][@aria-hidden='true']")
   public WebElement alertclosebutton;
   
   @FindBy(xpath = "//span[contains(.,'Your hourly and non-exempt employees')][contains(.,'approved hours have been successfully synced to payroll. If you')][contains(.,'ready, you can go ahead')]/a[contains(.,'run payroll')]")
   public WebElement alertsyncpayrollmessage;
   
   @FindBy(xpath = "//span[contains(.,'Hours synced to payroll on')]")
   public WebElement syncpayrollmessagetxt;
 	
   @FindBy(xpath = "//a[contains(.,'Home')]")
   public WebElement homebutton;
   
   @FindBy(xpath = "//select[@name='ttPayFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyarrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Bi-Weekly')]")
	public WebElement biweeklytxtLink;
	
   
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	
	public void approveAllemployeeHours()
	{
		
		try {
			
			Thread.sleep(10000);
			function.moveToElement(timetrackingnewuiLink, "");
			function.clickUsingJavascript(timetrackingnewuiLink, "click on timetracking");
			
			function.clickUsingJavascript(adamBarLink, "Adam bar employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
   			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(3000);
			
   			function.clickUsingJavascript(aarontestlink, "Aaron Test employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
   			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(3000);
			
			
			function.clickUsingJavascript(adamTestLink, "Adam Test employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(3000);
			
			
			function.clickUsingJavascript(aikentestlink, "Aiken Test employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(3000);
			
			
			function.clickUsingJavascript(aldrichestlink, "Aldrich Test employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			Thread.sleep(7000);
			function.moveToElementbyreset(addtimeentryLink, "");
			Thread.sleep(2000);
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(3000);
			
			
			
			function.clickUsingJavascript(alexandertestlink, "Alexander Test employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
			Thread.sleep(7000);
			
			
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	public void syncPayroll()
	{
		
		try {
			Thread.sleep(3000);
			
			function.clickUsingJavascript(synchourpayrollbutton, "sync hours from payroll");
			Thread.sleep(20000);
            function.isElementPresent(alertsyncpayrollmessage, "Your hourly and non-exempt employees� approved hours have been successfully synced to payroll. If you�re ready, you can go ahead and run payroll. message text");
		    function.clickUsingwait(alertclosebutton, "close button");
		    Thread.sleep(9000);
            function.isElementPresent(syncpayrollmessagetxt, "Hours synced to payroll on message text");
            getScreenshot("syncPayroll");
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
	}
	
	public void approveHoursAndsyncPayroll()
	{
		
		try {
			Thread.sleep(3000);
			function.moveToElement(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			selectPayfrequency();
			
			function.clickUsingJavascript(approveallemployee, "Approved All employees Hours Button");
			//WebElement yesbutton=driver.findElement(By.xpath("//button[contains(.,'Yes')]"));
			//function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(13000);
			WebElement alertmessage=driver.findElement(By.xpath("//span[contains(text(),'All employee')][contains(text(),'work hours have been approved successfully.')]"));
			function.isElementPresent(alertmessage, "All employees' work hours have been approved successfully.");
			int size=driver.findElements(By.xpath("//span[starts-with(.,'Approved')]")).size();
			
			if(size==6) {
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Approved status from UI ", ExtentColor.GREEN));
				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify   Approved status from UI ", ExtentColor.RED));
					
				}
			   getScreenshot("approvedallemployeestatus");
			   function.clickUsingwait(alertclosebutton, "close button");
			   Thread.sleep(3000);
			
			
			function.clickUsingJavascript(synchourpayrollbutton, "sync hours from payroll");
			Thread.sleep(20000);
            function.isElementPresent(alertsyncpayrollmessage, "Your hourly and non-exempt employees� approved hours have been successfully synced to payroll. If you�re ready, you can go ahead and run payroll. message text");
		    function.clickUsingwait(alertclosebutton, "close button");
		    Thread.sleep(9000);
            function.isElementPresent(syncpayrollmessagetxt, "Hours synced to payroll on message text");
            getScreenshot("syncPayroll");
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
	}
	
	@FindAll({
			
			@FindBy(xpath = "//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'03:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"),
			@FindBy(xpath = "//tr[td[contains(.,'14:00 GMT')]][td[contains(.,'15:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]")
			
	})
	public WebElement testingadamdatatxt;
	
	
	@FindAll({
		
		@FindBy(xpath = "//tr[td[contains(.,'07:00 GMT')]][td[contains(.,'08:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"),
		@FindBy(xpath = "//tr[td[contains(.,'19:00 GMT')]][td[contains(.,'20:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]")
		
})
public WebElement testingadamdatanewtxt;
	
@FindAll({
		
		@FindBy(xpath = "//tr[td[contains(.,'8:15 GMT')]][td[contains(.,'9:15 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"),
		@FindBy(xpath = "//tr[td[contains(.,'20:15 GMT')]][td[contains(.,'21:15 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]")
		
})
public WebElement modifiedtestingadamdatanewtxt;

@FindAll({
	
	@FindBy(xpath = "//div[span[contains(text(),'(8:15 GMT - 9:15 GMT)')]]//abbr[contains(text(),'Modified')]"),
	@FindBy(xpath = "//div[span[contains(text(),'(20:15 GMT - 21:15 GMT)')]]//abbr[contains(text(),'Modified')]")
	
})
public WebElement modifiedtextwithadamdatanewtxt;
	
@FindAll({
		
		@FindBy(xpath = "//div[span[contains(text(),'(07:00 GMT - 08:00 GMT)')]]/div/button[@class='hc-three-dots']"),
		@FindBy(xpath = "//div[span[contains(text(),'(19:00 GMT - 20:00 GMT)')]]/div/button[@class='hc-three-dots']")
		
})
public WebElement editeerowdatatxt;


@FindAll({
	
	@FindBy(xpath = "//div[span[contains(text(),'(07:00 GMT - 08:00 GMT)')]]/div/button[@class='hc-three-dots']/following-sibling::ul/li/a[contains(text(),'Edit')]"),
	@FindBy(xpath = "//div[span[contains(text(),'(19:00 GMT - 20:00 GMT)')]]/div/button[@class='hc-three-dots']/following-sibling::ul/li/a[contains(text(),'Edit')]")
	
})
public WebElement editeelnk;
	
	@FindAll({
		
		@FindBy(xpath = "//tr[td[contains(.,'04:00 GMT')]][td[contains(.,'05:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]"),
		@FindBy(xpath = "//tr[td[contains(.,'16:00 GMT')]][td[contains(.,'17:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]")
		
})
public WebElement developentadamdatatxt;
	
	@FindAll({
		
		@FindBy(xpath = "//tr[td[contains(.,'03:00 GMT')]][td[contains(.,'03:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'001 - Primary Job')]][td[contains(.,'Web Manual')]]"),
		@FindBy(xpath = "//tr[td[contains(.,'15:00 GMT')]][td[contains(.,'15:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'001 - Primary Job')]][td[contains(.,'Web Manual')]]")
		
})
public WebElement primayadamdatatxt;
	
	public void addTimeEntry()
	{
		try {
			Thread.sleep(3000);
			function.moveToElement(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			selectPayfrequency();
			function.clickUsingJavascript(adamBarLink, "Adam Bar employee link");
			
			
			
			function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00 PM", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(10000);
			WebElement adddedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(adddedrow, "Row added sucessfully");
			//WebElement addeddata=driver.findElement(By.xpath("//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'03:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"));
            function.isElementPresent(testingadamdatatxt, "data present");
           
            
            function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(devlopmentLink, "Development Link");
			function.enterDataWithClick(clocktimeintxtbox, "04:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "05:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Development", "Entered Development in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(7000);
			WebElement adddedevelopmentdrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(adddedevelopmentdrow, "Row added for Development sucessfully");
			//WebElement developmentaddeddata=driver.findElement(By.xpath("//tr[td[contains(.,'04:00 GMT')]][td[contains(.,'05:00 GMT')]][td[contains(.,'1h 00m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]"));
            function.isElementPresent(developentadamdatatxt, "Development data present");
            
            getScreenshot("alltimeTrackingEntry");
            Thread.sleep(10000);
            
			
			
            function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(primaryJobLink, "Primary Job Link");
			function.enterDataWithClick(clocktimeintxtbox, "03:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:30", "entered clock out time");
			
			function.clickUsingwait(updatedbreakLink, "Break Link");
			String ampm=ApplicationCommonFunction.getCurrentSystemAMPM();

			function.enterAndPressEnterUsingAction(breakentrytimetxtbox, "03:10"+ampm, "Entered clock in time");
			function.enterDataWithClick(breakouttimetxtbox, "03:15"+ampm, "entered clock out time");
			
			function.enterDataUsingwait(notestxtarea, "Break ", "Entered Break in note");
			
			
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(7000);
			WebElement adddebreakdrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'2h 25m'))]][div[div[contains(text(),'Regular')] and (contains(.,'2h 25m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(adddebreakdrow, "Row added for break sucessfully");
			//WebElement breakaddeddata=driver.findElement(By.xpath("//tr[td[contains(.,'03:00 GMT')]][td[contains(.,'03:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'001 - Primary Job')]][td[contains(.,'Web Manual')]]"));
            function.isElementPresent(primayadamdatatxt, "Break data present");
          
            WebElement breakaddedupdateddata=driver.findElement(By.xpath("//div[span[contains(text(),'1 Breaks')]][contains(text(),' (Unpaid Break: 0h 05m)')]"));
            function.isElementPresent(breakaddedupdateddata, "Break updated data present");

		
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}	


}
	
	public void addTimeEntryUAT()
	{
		try {
			Thread.sleep(3000);
			function.clickUsingwait(homebutton, "Home button");
			Thread.sleep(3000);
			function.clickUsingwait(timetrackingheader, "Time Tarcking Header");
			function.clickUsingJavascript(timetrackingLink, "Time Tracking Enter Link");
			selectPayfrequency();
			function.clickUsingJavascript(adamBarLink, "Adam Bar employee link");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			function.clickUsingJavascript(threedoteebutton, "Three dot icon for adam bar");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(testingLink, "Testing Link");
			function.enterDataWithClick(clocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			WebElement adddedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'1.00'))]][div[div[contains(text(),'Regular Hours')] and (contains(.,'1.00'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0'))]][div[div[contains(text(),'Time Off')] and (contains(.,'0'))]]"));
			function.isElementPresent(adddedrow, "Row added sucessfully");
			WebElement addeddata=driver.findElement(By.xpath("//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'03:00 GMT')]][td[contains(.,'1.00')]][td[contains(.,'003 - Testing')]][td[contains(.,'Manual')]]"));
			function.isElementPresent(addeddata, "data present");
			function.isElementPresent(timetrackingtopuiLink, "Time Tracking button");
			//function.isElementPresent(nextdisableandprevButton, "Next Disable And previous button");

			function.clickUsingJavascript(threedoteebutton, "Three dot icon for adam bar");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			//function.clickUsingJavascript(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(breakLink, "Break Link");
			function.enterDataWithClick(clocktimeintxtbox, "03:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:30", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Break ", "Entered Break in note");
			function.clickUsingJavascript(savebutton, "Save Button");

			WebElement adddebreakdrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'1.00'))]][div[div[contains(text(),'Regular Hours')] and (contains(.,'1.00'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0'))]][div[div[contains(text(),'Time Off')] and (contains(.,'0'))]]"));
			function.isElementPresent(adddebreakdrow, "Row added for break sucessfully");
			WebElement breakaddeddata=driver.findElement(By.xpath("//tr[td[contains(.,'03:00 GMT')]][td[contains(.,'03:30 GMT')]][td[contains(.,'0.50')]][td[contains(.,'000 - Break')]][td[contains(.,'Manual')]]"));
			function.isElementPresent(breakaddeddata, "Break data present");


			function.clickUsingJavascript(threedoteebutton, "Three dot icon for adam bar");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(devlopmentLink, "Development Link");
			function.enterDataWithClick(clocktimeintxtbox, "04:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "05:00", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Development", "Entered Development in note");
			function.clickUsingJavascript(savebutton, "Save Button");

			WebElement adddedevelopmentdrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'2.00'))]][div[div[contains(text(),'Regular Hours')] and (contains(.,'2.00'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0'))]][div[div[contains(text(),'Time Off')] and (contains(.,'0'))]]"));
			function.isElementPresent(adddedevelopmentdrow, "Row added for Development sucessfully");
			WebElement developmentaddeddata=driver.findElement(By.xpath("//tr[td[contains(.,'04:00 GMT')]][td[contains(.,'05:00 GMT')]][td[contains(.,'1.00')]][td[contains(.,'004 - Development')]][td[contains(.,'Manual')]]"));
			function.isElementPresent(developmentaddeddata, "Development data present");

			getScreenshot("alltimeTrackingEntry");



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}	


	}
	
	
	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;
@FindAll({
		
		@FindBy(xpath = "//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"),
		@FindBy(xpath = "//tr[td[contains(.,'14:00 GMT')]][td[contains(.,'14:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]")
		
})
public WebElement modifieddamdatatxt;

@FindAll({
	
	@FindBy(xpath = "//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]"),
	@FindBy(xpath = "//tr[td[contains(.,'14:00 GMT')]][td[contains(.,'14:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]")
	
})
public WebElement modifieddevelopmentadamdatatxt;


@FindAll({
	
	@FindBy(xpath = "//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]"),
	@FindBy(xpath = "//tr[td[contains(.,'14:00 GMT')]][td[contains(.,'14:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]")
	
})
public List<WebElement> deletedevelopmentadamdatatxt;

	public void modifiedEntry()
	{
		
		
		try {
            Thread.sleep(5000);
			function.clickUsingJavascript(threedotLink, "");
			function.clickUsingJavascript(edittimeentry, "Edit time entry Link");
			function.enterDataWithClick(editclocktimeintxtbox, "02:00", "Entered clock in time");
			function.enterDataWithClick(editclockoutxtbox, "02:30", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Modifed Testing hours ", "Modifed Testing hours");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(10000);
		
			WebElement modifiedtestingrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'1h 55m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 55m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(modifiedtestingrow, "Row added for Modified Testing data sucessfully");
			//WebElement modifieddata=driver.findElement(By.xpath("//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'003 - Testing')]][td[contains(.,'Web Manual')]]"));
            function.isElementPresent(modifieddamdatatxt, "modified data present");
            function.isElementPresent(modifiedtxt, "Modified abbr. found");
            
        	function.clickUsingJavascript(threedotLink, "");
			function.clickUsingJavascript(edittimeentry, "Edit time entry Link");
			 Thread.sleep(5000);
            function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(devlopmentLink, "Development Link");
			function.enterDataUsingwait(notestxtarea, "Development Modified", "Entered Development Modified in note");
			function.clickUsingJavascript(savebutton, "Save Button");
				
			Thread.sleep(5000);
            WebElement modifiedasdevelopmentrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'1h 55m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 55m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(modifiedasdevelopmentrow, "Row added for Modified Development data sucessfully");
			//WebElement modifieddevlopmentdata=driver.findElement(By.xpath("//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]"));
            function.isElementPresent(modifieddevelopmentadamdatatxt, "modified Devlopment data present");
            function.isElementPresent(modifiedtxt, "Modified abbr. found");
            
            getScreenshot("alltimeTrackingModifiedEntry");
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	@FindBy(xpath = "(//button[@class='hc-three-dots'])[1]")
	public WebElement threedot3button;

	@FindBy(xpath = "(//a[contains(.,'Delete')])[1]")
	public WebElement deletetimeentry2btn;
	
	
	public void deleteTimeEntry()
	{
		
		try {
			Thread.sleep(27000);
			function.clickUsingJavascript(threedot3button, "Three dot icon adam bar");
			Thread.sleep(15000);
			function.clickUsingJavascript(deletetimeentry2btn, "Delete time entry Link");
			Thread.sleep(17000);
		
			 function.clickUsingJavascript(yesbtn, "yes button");
			 Thread.sleep(60000);
			 getScreenshot("timeTrackingDeletedEntry");
			// int size=driver.findElements(By.xpath("//tr[td[contains(.,'02:00 GMT')]][td[contains(.,'02:30 GMT')]][td[contains(.,'0h 30m')]][td[contains(.,'004 - Development')]][td[contains(.,'Web Manual')]]")).size();
			 if(deletedevelopmentadamdatatxt.size()==0) {
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Deleted Break data from UI ", ExtentColor.GREEN));
				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Deleted Break data from UI ", ExtentColor.RED));
					
				}
			   getScreenshot("timeTrackingDeletedEntry");
	        	 
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
		
		
	}
	
	
	public void downloadAndVerifyReport()
	{
		
		try {
			
			Thread.sleep(3000);
			function.clickUsingJavascript(timetrackingtopuiLink, "Time tracking button");
			Thread.sleep(5000);
			 function.scrollIntoElement(downloadlink, "Download Report Link");
			 function.moveToelementAndclickUsingAction(downloadlink, payrollhoursesummaryreportlink,"Download Report Link");
			 Thread.sleep(3000);
			 function.moveToelementAndclickUsingAction(downloadlink, timentrieslink,"Download Report Link");
			 Thread.sleep(3000);
			 //here we need to improve
			 /*
			 function.clickUsingJavascript(reportsLink, "Reports Link");
			 Thread.sleep(3000);
			 function.clickUsingJavascript(timeoffReportLink, "Time Reports Link");
			 function.clickUsingJavascript(payrollhoursesummaryreportlink, "Payroll Hours Summary Report Link");
			 function.isElementPresent(payrollhoursesummaryreportrowdata, "Payroll Hours Summary Report Row data");
			 function.clickUsingJavascript(timentrieslink, "Time Entries Link");
			
			 function.isElementPresent(timeentriesreportrowdata, "Time Entries Report Row data");
			 */
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));


		e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	public void selectPayfrequency()
	{
		
		try {
			
			function.clickUsingJavascript(payfrequencyarrowLink, "Pay frequency dropdown arrow link");
			int size=driver.findElements(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'Bi-Weekly')]")).size();
			if(size>0)
			{
			function.clickUsingwait(biweeklytxtLink, "select Bi-Weekly");
			}
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
	}
	
	public void approveAllemployeeHoursinUAT()
	{
		
		try {
			
			function.clickUsingJavascript(homebutton, "Home button");
			Thread.sleep(3000);
			function.clickUsingwait(timetrackingheader, "Time Tarcking Header");
			function.clickUsingJavascript(timetrackingLink, "Time Tracking Enter Link");
			Thread.sleep(5000);
			selectPayfrequency();
			Thread.sleep(7000);
			List<WebElement> list=driver.findElements(By.xpath("//td/a"));
			for(int i=0;i<list.size();i++)
			{
				Thread.sleep(5000);
				List<WebElement> eelist=driver.findElements(By.xpath("//td/a"));
				eelist.get(i).click();
				//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
				function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
				function.clickUsingJavascript(threedoteebutton, "Three dot icon for Aaron Test");
				function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
				function.clickUsingwait(jobselectddarrow, "Job Select drop down arrow");
				function.clickUsingwait(testingLink, "Testing Link");
				function.enterDataWithClick(clocktimeintxtbox, "05:00", "Entered clock in time");
				function.enterDataWithClick(clockoutxtbox, "06:00", "entered clock out time");
				function.enterDataUsingwait(notestxtarea, "Testing", "Entered Testing in note");
				function.clickUsingJavascript(savebutton, "Save Button");
				Thread.sleep(3000);
				function.clickUsingJavascript(timetrackingtopuiLink, "Back Button");
				Thread.sleep(7000);
			}
			
			function.clickUsingJavascript(approveallemployee, "Approved All employees Hours Button");
			 Thread.sleep(10000);
			WebElement alertmessage=driver.findElement(By.xpath("//span[contains(text(),'All employee')][contains(text(),'work hours have been approved successfully. You')][contains(text(),'time clock will also be frozen for this pay period. Still, need a change? Just reverse the approval.')]"));
			function.isElementPresent(alertmessage, "All employees' work hours have been approved successfully. You can't edit approved hours, and employees' time clock will also be frozen for this pay period. Still, need a change? Just reverse the approval.");
			int size=driver.findElements(By.xpath("//span[starts-with(.,'Approved')]")).size();
			
			if(size==3) {
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Approved status from UI ", ExtentColor.GREEN));
				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify   Approved status from UI ", ExtentColor.RED));
					
				}
			   getScreenshot("approvedallemployeestatus");
			   function.clickUsingwait(alertclosebutton, "close button");
			   Thread.sleep(3000);
			
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	public void addTimeEntryperf()
	{
		try {
			Thread.sleep(3000);
			function.moveToElement(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			//function.clickUsingJavascript(showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(showpayrollhoursbutton, "Show Payroll Hours button");
			//function.clickUsingJavascript(threedoteebutton, "Three dot icon for adam bar");
			//function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			for(int i=0;i<1000;i++)
			{
            function.moveToElementbyreset(addtimeentryLink, "");
			function.clickUsingJavascript(addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			//function.clickUsingJavascript(jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(breakLink, "Break Link");
			function.enterDataWithClick(clocktimeintxtbox, "03:00", "Entered clock in time");
			function.enterDataWithClick(clockoutxtbox, "03:30", "entered clock out time");
			function.enterDataUsingwait(notestxtarea, "Break ", "Entered Break in note");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(7000);
            WebElement nextbutton=driver.findElement(By.xpath("//div[contains(text(),'Next')]"));
            function.clickUsingJavascript(nextbutton, "");
            Thread.sleep(7000);
			}
		
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}	


	}
	
}
