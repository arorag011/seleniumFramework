package uzio.phix.pageObjects;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class TimeTrackingFunctionalPage extends BaseTestClass {



	@FindBy(xpath = "//a[contains(.,'Time Tracking')]")
	public WebElement timetrackingLink;


	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Time Tracking']")
	public WebElement enterbutton;

	@FindBy(xpath = "//button[contains(.,'Get Started')]")
	public WebElement getstartebutton;

	@FindBy(xpath = "//button[contains(.,'Save and Continue')]")
	public WebElement saveandcontinuebutton;


	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;


	@FindBy(xpath = "//span/span[contains(.,'Please select at least one employee to continue.')]")
	public WebElement errormessagetxt;

	@FindBy(xpath = "//button[contains(.,'Employees')]")
	public WebElement selectemployee;

	@FindBy(id="selectAllHeader")
	public WebElement selectallheader;

	@FindBy(xpath = "//button[contains(.,'Add to Time Tracking List')]")
	public WebElement addtimetrackinglistbutton;

	@FindBy(xpath = "//a[span[contains(.,'Overtime Rules')]]")
	public WebElement overtimerulesLink;

	@FindBy(xpath = "//a[@class='active'][span[contains(.,'Geofence')]]")
	public WebElement geofenceLink;

	@FindBy(xpath = "//a[span[contains(.,'Geofence')]]")
	public WebElement geofenceclickLink;

	@FindBy(xpath = "//h2[contains(.,'Manage Geofence')]/button")
	public WebElement editmanagegeofencebutton;

	@FindBy(xpath = "//span[contains(.,'Enabled')]")
	public WebElement disabledgeofencebutton;

	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;


	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//h2[contains(.,'Publish')]")
	public WebElement publishheader;

	@FindBy(xpath = "//button[contains(.,'Finish Setup')]")
	public WebElement finishsetupbutton;

	@FindBy(xpath = "//h2[contains(text(),'Time Tracking')]")
	public WebElement timetrackingsetupheader;

	@FindBy(xpath = "//a[contains(text(),'Overview')][@class='nav-link']")
	public WebElement overviewtab;

	@FindBy(xpath = "//a[contains(text(),'Settings')]")
	public WebElement settingtab;

	@FindBy(xpath = "//label[contains(text(),'Pay Frequency')]")
	public WebElement payfrequencylabel;

	@FindBy(xpath = "//label[contains(text(),'Pay Period')]")
	public WebElement payperiodlabel;


	@FindBy(xpath = "//select[@name='ttPayFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencydd;

	@FindBy(xpath = "//select[@name='payPeriodSelect']/following-sibling::span/span[1]")
	public WebElement payperiodselctdd;

	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement employeesmainmenuLink;

	@FindBy(xpath = "//a[starts-with(.,'Job')]")
	public WebElement jobsidemenuLink;


	@FindBy(xpath = "//button[starts-with(.,'Edit Employee')]")
	public WebElement editeeLink;	  

	@FindBy(xpath = "//select[@id='employmentClassificationTwo']/following-sibling::span/span[1]")
	public WebElement employmentclassificationarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[starts-with(.,'Non-Exempt')]")
	public WebElement nonexemptLink;


	@FindBy(xpath = "//button[contains(.,'Add Overtime Rule')]")
	public WebElement addovertimerulebutton;

	@FindBy(xpath = "(//input[@name='name'])[2]")
	public WebElement rulenametxtbox;

	@FindBy(xpath = "//select[@id='workweekStartDay']/following-sibling::span/span[1]")
	public WebElement workweekstartdayarrowLink;

	@FindBy(xpath = "//li[contains(.,'Monday')]")
	public WebElement mondayLink;

	@FindBy(id="weekyRegularHourLimit")
	public WebElement weeklyregularhourtxtbox;

	@FindBy(id="dailyRegularHourLimit")
	public WebElement dailyregularhourlimittxtbox;

	@FindBy(id="dailyOvertimeHoursLimit")
	public WebElement dotlimittxtbox;

	@FindBy(xpath = "(//select[@id='name']/following-sibling::span/span[1])[1]")
	public WebElement seventhConsecutiveDayOvertimearrowdd;

	@FindBy(xpath = "(//select[@id='name']/following-sibling::span/span[1])[2]")
	public WebElement assigntoarrowdd;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'All overtime-eligible employees')]")
	public WebElement allovertimeeligibleemployeeslink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Specific overtime-eligible employees')]")
	public WebElement specificovertimeeligibleemployeeslink;


	@FindBy(xpath = "(//input[@class='select2-search__field'])[2]")
	public WebElement searcheenametxtbox;

	@FindBy(xpath = "//li/span[@class='select2-selection__choice__remove']")
	public WebElement removeeeLink;

	@FindBy(xpath = "//a[span[contains(.,'Additional Jobs')]]")
	public WebElement additionaljobsLink;

	@FindBy(xpath = "//button[contains(.,'Assign Project/Job')]")
	public WebElement addjobbutton;

	@FindBy(xpath = "//select[@id='job_code']/following-sibling::div/button/div")
	public WebElement jobcodearrowLink;

	@FindBy(xpath = "//label[contains(.,'Testing')]")
	public WebElement testinglink;

	@FindBy(xpath = "//label[contains(.,'Development')]")
	public WebElement developmentlink;

	@FindBy(name="hourly_rate_1")
	public WebElement hourlyratetxtbox;

	@FindBy(xpath = "(//button[contains(text(),'Assign')])[1]")
	public WebElement addbutton;


	@FindBy(xpath = "//div[contains(text(),'Bi-Weekly')]")
	public WebElement biweeklyLink;

	@FindBy(xpath = "//a[contains(.,'View Notes')]")
	public WebElement viewNotesLink;

	@FindBy(xpath = "//h3[contains(.,'Notes')]")
	public WebElement notesbyviewnotestxt;

	@FindBy(xpath = "//span[@class='icon-close-popup']")
	public WebElement closenoteLink;

	@FindBy(xpath = "//button[contains(@hc-tooltip,'No notes to display.')][contains(.,'View Notes')]")
	public WebElement tootltipdisablenotestxt;

	@FindBy(xpath = "//span/span[contains(.,'Your clock in time must occur before your clock out time.')]")
	public WebElement clockinerrormessagetxt;

	@FindBy(xpath = "//span/span[contains(.,'This time entry overlaps with an existing entry')]")
	public WebElement overlaperrormessagetxt;

	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelLink;

	@FindBy(xpath = "//select[@name='ruleSelect']/following-sibling::span/span[1]")
	public WebElement runselectRulearrowdd;

	@FindBy(xpath = "//div[contains(text(),'Rule1')]")
	public WebElement rule1ddLink;

	@FindBy(xpath = "//div[contains(text(),'Rule2')]")
	public WebElement rule2ddLink;

	@FindBy(xpath = "//div[contains(text(),'Rule3')]")
	public WebElement rule3ddLink;

	@FindBy(xpath = "(//button[@class='hc-three-dots'])[1]")
	public WebElement threedot3button;

	@FindBy(xpath = "(//a[contains(.,'Delete')])[1]")
	public WebElement deletetimeentry2btn;


	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;

	@FindBy(xpath = "//div[@class='prevBtn ng-binding']")
	public WebElement previousbutton;

	@FindBy(xpath = "(//div[@class='visibleOnHover'])[2]")
	public WebElement visibleaddtimeentrybutton;

	@FindBy(xpath = "//a[contains(text(),'Time Tracking')]")
	public WebElement timetrackinglink;


	ApplicationCommonFunction function=new ApplicationCommonFunction();	  
	public void changeemploymentType()
	{

		try {

			function.clickUsingJavascript(employeesmainmenuLink, "Employees main menu ");

			WebElement element=driver.findElement(By.xpath("//a[contains(.,'Adam Bar')]"));
			function.clickUsingJavascript(element, "employee link ");
			function.clickUsingJavascript(jobsidemenuLink, "employee link ");
			function.clickUsingJavascript(editeeLink, "employee link ");
			function.clickUsingJavascript(employmentclassificationarrowLink, "employment Classification || arrow link ");
			function.clickUsingJavascript(nonexemptLink, "Non exempt link ");
			function.clickUsingJavascript(updatebutton, "update button");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void enabledmanagegeofenance()
	{

		try {
			Thread.sleep(25000);
			List<WebElement> threedotlist=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));

			
			for(int i=0;i<threedotlist.size();i++)
			{
				List<WebElement> list=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
				list.get(i).click();
				List<WebElement> managegeofencelink=driver.findElements(By.xpath("//button[contains(.,'Manage Geofence')]"));
				managegeofencelink.get(i).click();
				Thread.sleep(15000);
				function.clickUsingJavascript(editmanagegeofencebutton, "Edit Manage Geofence link");
				Thread.sleep(15000);
				WebElement dis=driver.findElement(By.xpath("//span[contains(.,'Disabled')]"));
				function.clickUsingJavascript(dis, "Enable Manage Geofence toggle");
				Thread.sleep(5000);
				WebElement enabledbutton=driver.findElement(By.xpath("//span[contains(.,'Enabled')]"));
                function.isElementPresent(enabledbutton, "Enable Geoofence");
				function.clickUsingJavascript(updatebutton, "Update button");
				Thread.sleep(5000);
				getScreenshot("Geofence");
			}
			for(int i=0;i<threedotlist.size();i++)
			{
				List<WebElement> list=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
				list.get(i).click();
				List<WebElement> managegeofencelink=driver.findElements(By.xpath("//button[contains(.,'Manage Geofence')]"));
				managegeofencelink.get(i).click();
				Thread.sleep(15000);
				function.clickUsingJavascript(editmanagegeofencebutton, "Edit Manage Geofence link");
				Thread.sleep(15000);
				WebElement dis=driver.findElement(By.xpath("//span[contains(.,'Enabled')]"));
				function.clickUsingJavascript(dis, "Enable Manage Geofence toggle");
				Thread.sleep(5000);
				WebElement disabledbutton=driver.findElement(By.xpath("//span[contains(.,'Disabled')]"));
                 function.isElementPresent(disabledbutton, "Disable Geoofence");
				function.clickUsingJavascript(updatebutton, "Update button");
				Thread.sleep(5000);
				getScreenshot("Geofence");
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void removeEmployeeAndValidateErrorMessage()
	{

		try {
			Thread.sleep(15000);
			List<WebElement> threedotlist=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
			int k=threedotlist.size();
			for(int i=0;i<threedotlist.size();i++)
			{
				List<WebElement> threedotlistupdated=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
				List<WebElement> removeelist=driver.findElements(By.xpath("//button[contains(.,'Remove Employee')]"));

				threedotlistupdated.get(k-threedotlistupdated.size()).click();
				function.clickUsingJavascript(removeelist.get(k-threedotlistupdated.size()), "");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(5000);
				k--;
			}



		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	@FindBy(xpath = "//a[contains(text(),'Employees Timesheet')]")
	public WebElement employeesTimesheetLink;
	
	@FindBy(xpath = "//a[contains(text(),'Time Tracking Settings')]")
	public WebElement timetrackinsettingsLink;

	@FindBy(xpath = "//span[contains(text(),'Time Tracking')]")
	public WebElement timetrackingsidemenuLink;
	
	@FindBy(xpath = "//span[contains(text(),'Additional Settings')]")
	public WebElement additionalsettingsLink;
	
	@FindBy(xpath = "//span[contains(text(),'Only Web Platform')]")
	public WebElement onlywebplatformLink;
	
	

	public void timetrackingSetupCreateDeleteAndUpdateOTRule()
	{
		try {
			
			Thread.sleep(25000);
			createTimetrackingSetup();
			Thread.sleep(20000);
			function.moveToElementbyreset(timetrackingLink, "");
			//function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			//function.clickUsingJavascript(timetrackingsidemenuLink, "Time Tracking side menu");

			function.clickUsingJavascript(timetrackinsettingsLink, "Time Tracking Settings Link");
			//function.clickUsingJavascript(settingtab, "Setting tab");
			removeEmployeeAndValidateErrorMessage();



			function.clickUsingJavascript(selectemployee, "Select employee button");
			function.clickUsingJavascript(addtimetrackinglistbutton, "Add time tracking list button");

			function.isElementPresent(errormessagetxt, "Please select at least one employee to continue.");

			WebElement elementadamEE=driver.findElement(By.xpath("//tr[td/div[contains(.,'Adam')]]/td//label"));
			function.clickUsingJavascript(elementadamEE, "select check box for Adam EE");
			function.clickUsingJavascript(addtimetrackinglistbutton, "Add time tracking list button");
			function.clickUsingJavascript(runselectRulearrowdd, "Select Rule arrow Link");
			function.clickUsingwait(rule1ddLink, "Rule1 link");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(selectemployee, "Select employee button");



			WebElement elementaldrichEE=driver.findElement(By.xpath("//tr[td/div[contains(.,'Aldrich')]]/td//label"));
			function.clickUsingJavascript(elementaldrichEE, "select check box for Aldrich EE");
			function.clickUsingJavascript(addtimetrackinglistbutton, "Add time tracking list button");
			function.clickUsingJavascript(runselectRulearrowdd, "Select Rule arrow Link");
			function.clickUsingwait(rule2ddLink, "Rule2 link");
			function.clickUsingJavascript(savebutton, "Save button");

			function.clickUsingJavascript(selectemployee, "Select employee button");

			WebElement elementalexanderEE=driver.findElement(By.xpath("//tr[td/div[contains(.,'Alexander')]]/td//label"));
			function.clickUsingJavascript(elementalexanderEE, "select check box for Alexander EE");
			function.clickUsingJavascript(addtimetrackinglistbutton, "Add time tracking list button");
			function.clickUsingJavascript(runselectRulearrowdd, "Select Rule arrow Link");
			function.clickUsingwait(rule3ddLink, "Rule2 link");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(overtimerulesLink, "Overtimerules Link");

			verifyErrorMessageFordeletingRule();
			updateRule();
			deleteRule();
			function.isElementPresent(overtimerulesLink, "Overtimerules active link");

			function.clickUsingJavascript(geofenceclickLink, "Geofence  link");
		
			function.isElementPresent(geofenceLink, "Geofence active link");
			enabledmanagegeofenance();
			function.clickUsingJavascript(additionalsettingsLink, "additional settings link");
			Thread.sleep(5000);
			function.isElementPresent(onlywebplatformLink, "Only Web Platform");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindAll({
			
			@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 00m')]/span[contains(.,'(14:00 IST - 15:00 IST)')]][div[contains(.,'Testing')]]/div[contains(.,'Web Manual')]"),
			@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 00m')]/span[contains(.,'(02:00 IST - 03:00 IST)')]][div[contains(.,'Testing')]]/div[contains(.,'Web Manual')]"),
			@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 00m')]/span[contains(.,'(14:00 GMT - 15:00 GMT)')]][div[contains(.,'Testing')]]/div[contains(.,'Web Manual')]"),
			@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 00m')]/span[contains(.,'(02:00 GMT - 03:00 GMT)')]][div[contains(.,'Testing')]]/div[contains(.,'Web Manual')]"),
			
	}
			)
	public WebElement rowdatatxt;
	
	
	
	@FindAll({
		
		@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 30m')]/span[contains(.,'(14:00 IST - 15:30 IST)')]][div[contains(.,'Modified Testing hours')]]/div[contains(.,'Web Manual')]"),
		@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 30m')]/span[contains(.,'(02:00 IST - 03:30 IST)')]][div[contains(.,'Modified Testing hours')]]/div[contains(.,'Web Manual')]"),
		@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 30m')]/span[contains(.,'(14:00 GMT - 15:30 GMT)')]][div[contains(.,'Modified Testing hours')]]/div[contains(.,'Web Manual')]"),
		@FindBy(xpath = "//tr/td[div[@class='tableCard TDC']/div[contains(text(),'1h 30m')]/span[contains(.,'(02:00 GMT - 03:30 GMT)')]][div[contains(.,'Modified Testing hours')]]/div[contains(.,'Web Manual')]"),
		
}
		)
public WebElement row3datatxt;
	
	@FindAll({
		
		@FindBy(xpath = "//tr/td/div[@class='tableCard TDC']/div[contains(text(),'1h 00m')][span[contains(.,'(16:00 IST - 17:00 IST)')]]/following-sibling::div/div[contains(.,'004 - Development')]"),
		@FindBy(xpath = "//tr/td/div[@class='tableCard TDC']/div[contains(text(),'1h 00m')][span[contains(.,'(04:00 IST - 05:00 IST)')]]/following-sibling::div/div[contains(.,'004 - Development')]"),
		@FindBy(xpath = "//tr/td/div[@class='tableCard TDC']/div[contains(text(),'1h 00m')][span[contains(.,'(16:00 GMT - 17:00 GMT)')]]/following-sibling::div/div[contains(.,'004 - Development')]"),
		@FindBy(xpath = "//tr/td/div[@class='tableCard TDC']/div[contains(text(),'1h 00m')][span[contains(.,'(04:00 GMT - 05:00 GMT)')]]/following-sibling::div/div[contains(.,'004 - Development')]"),
		
}
		)
public WebElement row2datatxt;
	
	public void addTimeEntry()
	{
		try {
			Thread.sleep(10000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(employeesTimesheetLink, "Employees Timesheet");

			function.moveToElementbyreset(payfrequencydd, "");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(10000);
			function.clickUsingJavascript(page.adamBarLink, "Adam Bar employee link");
			//function.clickUsingJavascript(page.showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(page.showpayrollhoursbutton, "Show Payroll Hours button");
			//function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for adam bar");
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(7000);
			WebElement adddedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]]"));
			function.isElementPresent(adddedrow, "Row added sucessfully");
			//WebElement addeddata=driver.findElement(By.xpath("//tr/td[div[@class='tableCard']/div[contains(text(),'1h 00m')]/span[contains(.,'(02:00 IST - 03:00 IST)')]]/div[@class='tableCard']/div[2][div[contains(.,'003 - Testing')]][div[starts-with(.,'Testing')]]/div[3][contains(.,'Web Manual')]"));
			function.isElementPresent(rowdatatxt, "data present");
			//function.isElementPresent(page.backbutton, "Back button");
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			// function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for adam bar");
			//function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(page.devlopmentLink, "Development Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "04:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "05:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Development", "Entered Development in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");

			WebElement adddedevelopmentdrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]]"));
			function.isElementPresent(adddedevelopmentdrow, "Row added for Development sucessfully");
			//WebElement developmentaddeddata=driver.findElement(By.xpath("//tr/td[div[@class='tableCard']/div[contains(text(),'1h 00m')]/span[contains(.,'(04:00 IST - 05:00 IST)')]]/div[@class='tableCard']/div[2][div[contains(.,'004 - Development')]][div[starts-with(.,'Development')]]/div[3][contains(.,'Web Manual')]"));
			function.isElementPresent(row2datatxt, "Development data present");

			getScreenshot("alltimeTrackingEntry");



		} catch (Exception e) {
			e.printStackTrace();
		}	
	}





	public void addOvertimeRules()
	{

		try {
			Thread.sleep(25000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("TimeTrackingFunctional", "OTData");

			for(int i=0;i<map.get("RuleName").size();i++)
			{
				Thread.sleep(7000);
				function.clickUsingJavascript(addovertimerulebutton, "Add Overtime Rules");
				ApplicationCommonFunction.waitForElement(5);
				function.enterDataUsingwait(rulenametxtbox, map.get("RuleName").get(i), "Rule Entered");
				function.clickUsingJavascript(workweekstartdayarrowLink, "workweek start day arrowLink");
				WebElement day=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+map.get("Workweek Start Day").get(i)+"')]"));
				function.clickUsingwait(day, "day link");
				function.enterDataUsingwait(weeklyregularhourtxtbox, map.get("Weekly Overtime Start After Hours").get(i), "Weekly Overtime Start After Hours");
				function.enterDataUsingwait(dailyregularhourlimittxtbox, map.get("Daily Overtime Start After Hours").get(i), "Daily Overtime Start After Hours entered");
				function.enterDataUsingwait(dotlimittxtbox, map.get("Daily Double Overtime Start After Hours").get(i), "Daily Double Overtime Start After Hours");
				String assignto[]=map.get("Assign To").get(i).split(",");
				function.clickUsingJavascript(assigntoarrowdd, "assignto arrow link");

				function.clickUsingwait(specificovertimeeligibleemployeeslink, "specific overtime eligibleemployees link");
				for(int j=0;j<assignto.length;j++)
				{
					function.enterDataAndPressEnterkey(searcheenametxtbox, assignto[j].split(" ")[0].toString(), "assignTo");
				}
				function.clickUsingJavascript(savebutton, "Save button");
				Thread.sleep(5000);
				int size=driver.findElements(By.xpath("//button[contains(.,'Yes')]")).size();
				if(size>0)
				{

					function.clickUsingJavascript(yesbutton, "yes button");

				}


				WebElement rulecreated=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(i)+"')]][td[contains(.,'"+map.get("Workweek Start Day").get(i)+"')]][td[contains(.,'"+map.get("Weekly Overtime Start After Hours").get(i)+"')]][td[contains(.,'"+map.get("Daily Double Overtime Start After Hours").get(i)+"')]][td[contains(.,'"+map.get("Daily Overtime Start After Hours").get(i)+"')]][td[contains(.,'No')]]"));
				function.isElementPresent(rulecreated, "Verified created Rule");

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void deleteRule()
	{

		try {
			Thread.sleep(25000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("TimeTrackingFunctional", "OTData");

			WebElement threedotbutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button"));
			function.clickUsingJavascript(threedotbutton, "three dot button for Rule "+map.get("RuleName").get(2)+" ");
			WebElement deletebutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Delete')]"));
			function.clickUsingJavascript(deletebutton, "delete button for Rule "+map.get("RuleName").get(2)+" ");
			Thread.sleep(5000);
			function.clickUsingJavascript(yesbutton, "yes button ");
			Thread.sleep(5000);
			int size=driver.findElements(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button")).size();
			if(size==0)
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Delete Created Rule", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Delete Rule ", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	public void verifyErrorMessageFordeletingRule()
	{

		try {
			Thread.sleep(25000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("TimeTrackingFunctional", "OTData");

			WebElement threedotbutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button"));
			function.clickUsingJavascript(threedotbutton, "three dot button for Rule "+map.get("RuleName").get(2)+" ");
			WebElement deletebutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Delete')]"));
			function.clickUsingJavascript(deletebutton, "delete button for Rule "+map.get("RuleName").get(2)+" ");
			function.clickUsingJavascript(yesbutton, "Yes button");
			int size=driver.findElements(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button")).size();
			int errormessagesize=driver.findElements(By.xpath("//span/span[contains(.,'You cannot delete this overtime rule because it is assigned to 1 employee(s). Please remove the assignment of this rule from all these employees before deleting.')]")).size();

			if(size==1 && errormessagesize==1)
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated error message and Created Rule is not deleted", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Delete Rule and error message is not present ", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	public void updateRule()
	{


		try {
			Thread.sleep(25000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("TimeTrackingFunctional", "OTData");
			Thread.sleep(5000);
			WebElement threedotbutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button"));
			Thread.sleep(5000);

			function.clickUsingJavascript(threedotbutton, "three dot button for Rule "+map.get("RuleName").get(2)+" ");
			Thread.sleep(5000);

			WebElement editbutton=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Edit')]"));

			function.clickUsingJavascript(editbutton, "Edit button for Rule "+map.get("RuleName").get(2)+" ");
			Thread.sleep(5000);

			function.clickUsingJavascript(removeeeLink, "Remove EE link ");
			Thread.sleep(5000);

			function.clickUsingJavascript(updatebutton, "Update button");

			WebElement threedotbuttonupdated=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button"));
			Thread.sleep(5000);

			WebElement editbuttonupdated=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("RuleName").get(2)+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Edit')]"));
			Thread.sleep(5000);

			function.clickUsingJavascript(threedotbuttonupdated, "three dot button for Rule "+map.get("RuleName").get(2)+" ");
			Thread.sleep(5000);

			function.clickUsingJavascript(editbuttonupdated, "Edit button for Rule "+map.get("RuleName").get(2)+" ");
			Thread.sleep(5000);

			int size=driver.findElements(By.xpath("//li/span[@class='select2-selection__choice__remove']")).size();

			if(size==0) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated updated Rule", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate updated rule ", ExtentColor.RED));

			}

			function.clickUsingJavascript(updatebutton, "Update button");




		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void createTimetrackingSetup()
	{
		try {
			Thread.sleep(25000);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			int size=driver.findElements(By.xpath("//button[contains(.,'Get Started')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(getstartebutton, "Get started button");
			}

			int sizethreedot=driver.findElements(By.xpath("//tr[td/div[contains(.,'Aiken')]]/td/div/button")).size();
			if(sizethreedot>0)
			{
				WebElement ele1=driver.findElement(By.xpath("//tr[td/div[contains(.,'Aiken')]]/td/div/button"));
				function.clickUsingwait(ele1, "EE1 three dot Link");
				WebElement delel1=driver.findElement(By.xpath("//tr[td/div[contains(.,'Aiken')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Remove Employee')]"));
				function.clickUsingJavascript(delel1, "Delete button");
                 function.clickUsingJavascript(yesbutton, "yes button");
                 ApplicationCommonFunction.waitForElement(7);
				WebElement ele2=driver.findElement(By.xpath("//tr[td/div[contains(.,'Aaron')]]/td/div/button"));
				function.clickUsingwait(ele2, "EE2 three dot Link");
				WebElement delel2=driver.findElement(By.xpath("//tr[td/div[contains(.,'Aaron')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Remove Employee')]"));
				function.clickUsingJavascript(delel2, "Delete button");
				function.clickUsingJavascript(yesbutton, "Yes button");
			}
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");

			addOvertimeRules();
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");

			enabledmanagegeofenance();
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.isElementPresent(publishheader, "Publish header");

			WebElement tracktimedd=driver.findElement(By.xpath("//select[@id='eeAccessType']/following-sibling::span/span[1]"));
			function.clickUsingJavascript(tracktimedd, "Track Time dropdown");

			WebElement tracktimeddvalue=driver.findElement(By.xpath("//li/div[contains(text(),'Only Web Platform')]"));

			function.clickUsingwait(tracktimeddvalue, "Web Platform");

			Thread.sleep(5000);
			function.clickUsingJavascript(finishsetupbutton, "finish setup button");
			Thread.sleep(5000);
			function.isElementPresent(payfrequencylabel, "Pay Frequency label");
			function.isElementPresent(payfrequencydd, "Pay Frequency dropdown");
			function.isElementPresent(payperiodlabel, "Pay Period label");
			function.isElementPresent(payperiodselctdd, "Pay Period dropdown");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void assignedJobCodeToAllEE()
	{

		try {
			Thread.sleep(25000);
			function.clickUsingJavascript(employeesmainmenuLink, "Employee main menu Link");
			List<WebElement> list=driver.findElements(By.xpath("//td/a[contains(@ng-click,'Employee')]"));
			for(int i=0;i<list.size();i++)
			{

				List<WebElement> eelist=driver.findElements(By.xpath("//td/a[contains(@ng-click,'Employee')]"));
				eelist.get(i).click();
				Thread.sleep(7000);
				function.clickUsingJavascript(additionaljobsLink, "additional jobs link");
				Thread.sleep(7000);

				function.clickUsingJavascript(addjobbutton, "add job code button");
				Thread.sleep(7000);
				function.clickUsingJavascript(jobcodearrowLink, "job arrow link");
				Thread.sleep(7000);
				function.clickUsingwait(testinglink, "Testing Link");
				Thread.sleep(7000);
				function.clickUsingJavascript(jobcodearrowLink, "job arrow link");
				Thread.sleep(7000);
				//function.enterDataUsingwait(hourlyratetxtbox, "100", "100");

				function.clickUsingJavascript(addbutton, "add button");
				Thread.sleep(7000);
				function.clickUsingJavascript(addjobbutton, "add job code button");

				function.clickUsingJavascript(jobcodearrowLink, "job arrow link");

				function.clickUsingwait(developmentlink, "Devlopment Link");
				function.clickUsingJavascript(jobcodearrowLink, "job arrow link");
				Thread.sleep(7000);
				//function.enterDataUsingwait(hourlyratetxtbox, "150", "150");

				function.clickUsingJavascript(addbutton, "add button");
				Thread.sleep(9000);
				function.clickUsingJavascript(employeesmainmenuLink, "Employee main menu Link");
				Thread.sleep(5000);


			}


		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void checkTimeEntryAndShowPayrollHouurs()
	{



		try {
			Thread.sleep(25000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			Thread.sleep(5000);
			/*
			 * function.moveToElementbyreset(timetrackingLink, "");
			 * function.clickUsingJavascript(timetrackingLink, "Time Tracking");
			 * function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");
			 * function.clickUsingwait(biweeklyLink, "Select Bi-Weekly"); WebElement
			 * adamEELink=driver.findElement(By.xpath("//a[contains(.,'Adam')]"));
			 * function.clickUsingJavascript(adamEELink, "Adam EE Link");
			 * function.isElementPresent(page.showtimeentriesbutton,
			 * "Show Time Entries button");
			 * function.clickUsingJavascript(page.showtimeentriesbutton,
			 * "Show Time Entries button");
			 * function.isElementPresent(page.showpayrollhoursbutton,
			 * "Show Payroll Hours button"); function.clickUsingJavascript(page.backbutton,
			 * "Back button ");
			 */
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(employeesTimesheetLink, "Timesheet Link");
			function.moveToElementbyreset(payfrequencydd, "");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(5000);

			WebElement aldrichEELink=driver.findElement(By.xpath("//a[contains(.,'Aldrich')]"));
			function.clickUsingJavascript(aldrichEELink, "Aldrich EE Link");
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			WebElement adddedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]]"));
			function.isElementPresent(adddedrow, "Row added sucessfully");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void checkAllValidationMessage()
	{


		try {
			Thread.sleep(25000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			Thread.sleep(5000);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(employeesTimesheetLink, "Employee Timesheet");
			function.moveToElementbyreset(payfrequencydd, "");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(5000);
			WebElement alexanderEELink=driver.findElement(By.xpath("//a[contains(.,'Alexander')]"));
			function.clickUsingJavascript(alexanderEELink, "Alexander EE Link");	
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");

			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "01:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			function.isElementPresent(clockinerrormessagetxt, "error message Your clock in time must occur before your clock out time.");

			function.enterDataWithClick(page.clockoutxtbox, "03:00", "entered clock out time");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(7000);
			//function.clickUsingJavascript(cancelLink, "cancel button");
			function.scrollIntoElement(page.addtimeentryLink, "");
			function.moveToElementbyreset(threedotLink, "");
			function.clickUsingwait(page.addtimeentryLink, "Add time entry Link");

			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");

			function.isElementPresent(overlaperrormessagetxt, "error message This time entry overlap with time you already entered.");
			function.clickUsingJavascript(cancelLink, "cancel Link");


			function.clickUsingJavascript(threedotLink, "");
			function.clickUsingJavascript(page.edittimeentry, "Edit time entry Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.editclocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.editclockoutxtbox, "03:30", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Modified Testing hours ", "Modifed Testing hours");
			function.clickUsingJavascript(savebutton, "Save Button");
			Thread.sleep(5000);

			WebElement modifiedtestingrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'1h 30m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 30m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]]"));
			function.isElementPresent(modifiedtestingrow, "Row added for Modified Testing data sucessfully");
			//WebElement modifieddata=driver.findElement(By.xpath("//tr/td[div[@class='tableCard']/div[contains(text(),'1h 30m')]/span[contains(.,'(02:00 IST - 03:30 IST)')]]/div[@class='tableCard']/div[2][div[contains(.,'003 - Testing')]][div[starts-with(.,'Modified Testing hours')]]"));
			function.isElementPresent(row3datatxt, "modified data present");
			function.isElementPresent(page.modifiedtxt, "Modified abbr. found");


			function.clickUsingJavascript(threedot3button, "Three dot icon Alexander bar");
			Thread.sleep(7000);
			function.clickUsingJavascript(deletetimeentry2btn, "Delete time entry Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.yesbtn, "yes button");
			Thread.sleep(9000);

			int size=driver.findElements(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'1h 30m'))]][div[div[contains(text(),'Regular')] and (contains(.,'1h 30m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]]")).size();
			if(size==0) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Deleted Break data from UI ", ExtentColor.GREEN));
			} else {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Deleted Break data from UI ", ExtentColor.RED));

			}
			getScreenshot("timeTrackingDeletedEntry");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	public void validateNoesTestScenario()
	{

		try {
			Thread.sleep(25000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");

			WebElement alexanderLink=driver.findElement(By.xpath("//a[contains(.,'Alexander')]"));
			function.clickUsingJavascript(alexanderLink, "Alexander EE Link");	

			function.clickUsingJavascript(page.showtimeentriesbutton, "Show Time Entries button");
			function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for Alexander bar");
			function.clickUsingJavascript(page.deletetimeentry1btn, "Delete time entry Link");
			function.clickUsingJavascript(page.yesbtn, "yes button");
			function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for Alexander bar");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "04:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Notes", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for Alexander bar");
			function.clickUsingJavascript(viewNotesLink, "View Notes Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(notesbyviewnotestxt, "Notes text");
			function.clickUsingJavascript(closenoteLink, "Close Note Link");
			function.clickUsingJavascript(page.threedoteebutton, "Three dot icon ");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "04:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "05:00", "entered clock out time");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			function.clickUsingJavascript(page.breakthreedoteebutton, "Three dot icon ");
			function.isElementPresent(tootltipdisablenotestxt, "No Notes to Display for disable view Notes");
			function.clickUsingJavascript(page.backbutton, "Back button ");	

			function.isElementPresent(overviewtab, "Overview Tab");
			function.isElementPresent(settingtab, "Setting Tab");


		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	public void validateOTAndDOTEffect()
	{

		try {
			Thread.sleep(25000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(employeesTimesheetLink, "Employee TimeSheet Link");
			function.moveToElementbyreset(payfrequencydd, "");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(5000);
			WebElement axanderEELink=driver.findElement(By.xpath("//a[contains(.,'Alexander')]"));
			function.clickUsingJavascript(axanderEELink, "Alexander EE Link");
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "01:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "15:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(10000);
			WebElement rule1appliedData=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'2h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
			function.isElementPresent(rule1appliedData, "Data As per Rule Validated sucessfully");
			//WebElement row1Data=driver.findElement(By.xpath("//tr/td[div[@class='tableCard']/div[contains(text(),'14h 00m')]/span[contains(.,'(01:00 IST - 15:00 IST)')]]/div[@class='tableCard']/div[2][div[contains(.,'003 - Testing')]][div[starts-with(.,'Testing')]]/div[3][contains(.,'Web Manual')]"));
			//function.isElementPresent(row1Data, "Row Data added sucessfully");

           getScreenshot("1");
			//function.clickUsingJavascript(timetrackinglink, "TimetrackingLink");
			Thread.sleep(10000);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(employeesTimesheetLink, "click on timetracking");
			function.moveToElementbyreset(payfrequencydd, "");
			function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(5000);
			WebElement aldrichEELink=driver.findElement(By.xpath("//a[contains(.,'Aldrich')]"));
			function.clickUsingJavascript(aldrichEELink, "Aldrich EE Link");
			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			Thread.sleep(7000);
			function.clickUsingwait(page.testingLink, "Testing Link");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clocktimeintxtbox, "04:00", "Entered clock in time");
			Thread.sleep(7000);
			function.enterDataWithClick(page.clockoutxtbox, "19:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(10000);
			WebElement rule2appliedData=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Hours')] and (contains(.,'4h 00m'))]][div[div[contains(text(),'Regular')] and (contains(.,'4h 00m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
			function.isElementPresent(rule2appliedData, "Data As per Rule Validated sucessfully");
		//	WebElement row2Data=driver.findElement(By.xpath("//tr/td[div[@class='tableCard']/div[contains(text(),'15h 00m')]/span[contains(.,'(04:00 IST - 19:00 IST)')]]/div[@class='tableCard']/div[2][div[contains(.,'003 - Testing')]][div[starts-with(.,'Testing')]]/div[3][contains(.,'Web Manual')]"));

			//function.isElementPresent(row2Data, "Row Data added sucessfully");
			getScreenshot("2");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void addTimeEntryForPerf()
	{
		try {
			Thread.sleep(20000);
			ProductionTimeTrackingPage page = PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			function.moveToElementbyreset(timetrackingLink, "");
			function.clickUsingJavascript(timetrackingLink, "click on timetracking");
			function.clickUsingJavascript(employeesTimesheetLink, "Employees Timesheet");

			//function.moveToElementbyreset(payfrequencydd, "");
			//function.clickUsingJavascript(payfrequencydd, "Select Payfreequency ");	
			//function.clickUsingwait(biweeklyLink, "Select Bi-Weekly");
			Thread.sleep(5000);
			//function.clickUsingJavascript(page.adamBarLink, "Adam Bar employee link");
			//function.clickUsingJavascript(page.showtimeentriesbutton, "Show Time Entries button");
			//function.isElementPresent(page.showpayrollhoursbutton, "Show Payroll Hours button");
			//function.clickUsingJavascript(page.threedoteebutton, "Three dot icon for adam bar");
			for(int i=0;i<1000;i++)
			{
				//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(50));
				//wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[@class='visibleOnHover']/button[contains(text(),'Add Time Entry')])[10]")));
                  getScreenshot("check");
                  Thread.sleep(18000);
				WebElement ele1=driver.findElement(By.xpath("(//div[@class='visibleOnHover']/button[contains(text(),'Add Time Entry')])[10]"));
				function.moveToElementbyreset(ele1, "");
			function.clickUsingJavascript(ele1, "Add time entry Link");
			Thread.sleep(12000);
			//function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			WebElement duration=driver.findElement(By.xpath("//label[@for='entryDuration']"));
			function.clickUsingJavascript(duration, "");
			//function.clickUsingwait(page.breakLink, "Testing Link");
			WebElement cb=driver.findElement(By.xpath("//label[contains(.,'Break')]"));
			function.clickUsingJavascript(cb, "");
			WebElement ddlink=driver.findElement(By.xpath("(//span[contains(text(),'00')])[1]"));
			function.clickUsingwait(ddlink, "");
			WebElement timelink=driver.findElement(By.xpath("(//li/div[contains(text(),'01')])[1]"));
			function.clickUsingwait(timelink, "");
			Thread.sleep(7000);
			//function.enterDataWithClick(page.clocktimeintxtbox, "02:00", "Entered clock in time");
			//Thread.sleep(7000);
			//function.enterDataWithClick(page.clockoutxtbox, "03:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(9000);
			WebElement nexteelink=driver.findElement(By.xpath("//div[@ng-click='nextEmployeeDetail()']"));
			function.clickUsingJavascript(nexteelink, "Next Button");
			Thread.sleep(1000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}




}

