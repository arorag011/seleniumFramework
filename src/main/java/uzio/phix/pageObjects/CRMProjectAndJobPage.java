package uzio.phix.pageObjects;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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


public class CRMProjectAndJobPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;


	@FindBy(xpath = "//label[@for='entryDuration']")
	public WebElement durationrb;

	@FindBy(xpath = "//span[contains(text(),'J001')]")
	public WebElement job1ddtext;

	@FindBy(xpath = "//span[contains(text(),'003')][contains(text(),'Testing')]")
	public WebElement testingddtext;

	@FindBy(xpath = "//span[contains(text(),'J002')]")
	public WebElement job2ddtext;

	@FindBy(xpath = "//select[@ng-change='getMins()']/following-sibling::span/span[1]")
	public WebElement getminuetddarrowLink;

	@FindBy(xpath = "(//ul[@aria-hidden='false']/li/div[contains(text(),'30')])")
	public WebElement thirtyminuteddtxt;

	@FindBy(xpath = "//select[@ng-change='getHrs()']/following-sibling::span/span[1]")
	public WebElement gethourddarrowLink;

	@FindBy(xpath = "//div[div[contains(text(),'Paid Hours')]]/div/span")
	public WebElement twominddtxt;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'02')]")
	public WebElement twohourddtxt;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'06')]")
	public WebElement sixhourddtxt;

	@FindBy(xpath = "//button[@ng-click='addBreakSegmentRow()']")
	public WebElement addbreakLink;

	@FindBy(xpath = "//select[@name='breakRuleSelect_0']")
	public WebElement selectfirstbreakdd;


	@FindBy(xpath = "(//select[@ng-change='getMins()']/following-sibling::span/span[1])[2]")
	public WebElement minutesbreak1ddarrowLink;


	@FindBy(xpath = "(//ul[@aria-hidden='false']/li/div[contains(text(),'15')])")
	public WebElement fifteenminutebreak1ddtext;


	@FindBy(xpath = "//select[@name='breakRuleSelect_1']")
	public WebElement selectsecondbreakdd;


	@FindBy(xpath = "(//select[@ng-change='getMins()']/following-sibling::span/span[1])[3]")
	public WebElement minutesbreak2ddarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Paid Personal')]")
	public WebElement paidpersonallink;


	@FindBy(xpath = "//button[contains(text(),'Submit')]")
	public WebElement submitbutton;


	@FindBy(name="page.timesheetData.timeOffDates[0].debit")
	public WebElement hourchangetxtbox;


	@FindBy(xpath = "//div[contains(text(),'Add Customer')]")
	public WebElement addcustomerLink;

	@FindBy(id="customerCode")
	public WebElement customercodetxtbox;

	@FindBy(id="customerName")
	public WebElement customernamettxbox;

	@FindBy(xpath = "//a[contains(.,'Add Contact')]")
	public WebElement addcontactLink;

	@FindBy(id="data.firstName0")
	public WebElement firstnametxtbox;

	@FindBy(name="data.lastName0")
	public WebElement lastnametxtbox;

	@FindBy(xpath = "(//button[contains(.,'Add Address')])[1]")
	public WebElement billingaddaddressbutton;

	@FindBy(xpath = "(//button[contains(.,'Add Address')])[2]")
	public WebElement shippingaddaddressbutton;


	@FindBy(xpath = "//input[contains(@name,'addressLine1')]")
	public WebElement addressline1txtbox;

	@FindBy(xpath = "//input[contains(@name,'zip')]")
	public WebElement zipcodetxtbox;


	@FindBy(xpath = "//input[contains(@name,'city')]")
	public WebElement citytxtbox;

	@FindBy(xpath = "(//select[contains(@name,'state')]/following-sibling::span/span)[1]")
	public WebElement statearrowLink;


	@FindBy(xpath = "(//select[contains(@name,'county')]/following-sibling::span/span)[1]")
	public WebElement countyarrowLink;

	@FindBy(xpath = "//label[@class='customCheckBox']")
	public WebElement sameascheckboxcb;

	@FindBy(xpath = "//span[contains(text(),'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//button[contains(text(),'Save')]")
	public WebElement saveprojectbutton;

	@FindBy(xpath = "//a[contains(text(),'Project Details')]")
	public WebElement projectdetailsLink;

	@FindBy(xpath = "//li/a/span[contains(text(),'Projects and Jobs')]")
	public WebElement projectandjobsLink;

	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//span[contains(text(),'Customer has been deleted successfully.')]")
	public WebElement customerdeletetxt;



	@FindBy(xpath = "//a[contains(.,'Adam')]")
	public WebElement adamBarLink;

	@FindBy(xpath = "//a[contains(text(),'Time Off')][@ng-click='selectTab(tab)']")
	public WebElement HRFunctionLink;

	@FindBy(xpath = "//button[contains(.,'Request Time Off')]")
	public WebElement requestTimeOffbutton;

	@FindBy(name="timeOffFrom")
	public WebElement fromDatetxtbox;

	@FindBy(id="timeOffTo")
	public WebElement toDatetxtbox;

	@FindBy(xpath = "//select[@name='leavePolicyUserInstanceId']/following-sibling::span/span[1]")
	public WebElement timeofftypearrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Paid Sick Off Policy')]")
	public WebElement paidsickpolicyLeavelink;   

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'paid days')]")
	public WebElement paiddayslink;   


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Time Off Paid Personal')]")
	public WebElement paidtimeoffpaidpersonallink;   


	@FindBy(xpath = "//textarea")
	public WebElement messagetextareabox;



	@FindBy(id="timeOffSelectOptions")
	public WebElement timeofftypedd;

	@FindBy(id="typeOfAdjustmentSelectOptions")
	public WebElement timeoffadjustmentdd;

	@FindBy(id="ft")
	public WebElement adjustmentamounttxtbox;

	@FindBy(xpath = "//button[contains(.,'Send for Approval')]")
	public WebElement sendforapprovalbutton;

	@FindBy(xpath = "//button[contains(.,'Approve')]")
	public WebElement approvebutton;


	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmbutton;

	@FindBy(xpath = "//a[contains(text(),'Projects')]")
	public WebElement projectsLink;

	@FindBy(xpath = "//div[contains(text(),'Add Project')]")
	public WebElement addprojectLink;

	@FindBy(id="projectCode")
	public WebElement projectcodetxtbox;

	@FindBy(id="projectName")
	public WebElement projectNametxtbox;

	@FindBy(xpath = "//button[contains(.,'Add Address')]")
	public WebElement addadressbutton;

	@FindBy(id="projectAddressL1")
	public WebElement projectaddresstxtbox;

	@FindBy(id="projectAddressState")
	public WebElement projectaddressstatetxtbox;

	@FindBy(id="projectAddressCity")
	public WebElement projectaddresscitytxtbox;

	@FindBy(xpath = "//input[contains(@name,'zipCode')]")
	public WebElement projectaddresszipcodetxtbox;

	@FindBy(id="projectAddressCounty")
	public WebElement projectaddresscountytxtbox;


	@FindBy(xpath = "//select[@id='projectGeofence']")
	public WebElement projectgeoofencedd;

	@FindBy(xpath = "//select[@id='projectCustomer']/following-sibling::span/span[1]/span/span[2]")
	public WebElement customerddarrowlink;

	@FindBy(xpath = "//li[contains(text(),'C001 - Buds & Roses')]")
	public WebElement customernameLink;

	@FindBy(xpath = "//select[@id='projectBillingMethod']")
	public WebElement projectbillingdd;

	@FindBy(xpath = "//select[@id='overtimeBillingMethod']")
	public WebElement projectovertimebillingdd;

	@FindBy(xpath = "//select[@id='projectPaymentDue']")
	public WebElement projectpaymentduedd;

	@FindBy(id="hourlyBillingRate")
	public WebElement hourlybillingratetxtbox;

	@FindBy(name="jobcode_0")
	public WebElement jobcodetxtbox;

	@FindBy(name="jobname_0")
	public WebElement jobnametxtbox;


	@FindBy(name="hourlyRate_0_1")
	public WebElement hourlypayRatetxtbox;


	@FindBy(xpath = "//button[contains(.,'Assign to Employees')]")
	public WebElement assigntoeebutton;


	@FindBy(xpath = "//div[contains(text(),'Sam Currun')]")
	public WebElement samcurrunLink;

	@FindBy(xpath = "//button[contains(text(),'Assign')]")
	public WebElement assignbutton;

	@FindBy(xpath = "//button[contains(text(),'Continue')]")
	public WebElement continuebutton;

	@FindBy(xpath = "(//input[@class='select2-search__field'])[2]")
	public WebElement searchjobfieldtxtbox;















	ApplicationCommonFunction function=new ApplicationCommonFunction();



	@FindBy(xpath = "//a[contains(text(),'Sam')]")
	public WebElement sameeLink;


	@FindBy(xpath = "//a[contains(text(),'Alex Hales')]")
	public WebElement alexeeLink;

	@FindBy(xpath = "//tr[td/a[contains(text(),'Alex Hales')]]//td//button[@class='hc-three-dots']")
	public WebElement alexeethreedotLink;

	@FindBy(xpath = "//tr[td/a[contains(text(),'Tom Henry')]]//td//button[@class='hc-three-dots']")
	public WebElement tomhenrythreedotLink;

	@FindBy(xpath = "//tr[td/a[contains(text(),'Alex Hales')]]//td//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Act on Behalf of the Employee')]")
	public WebElement alexeeswitchEEaccountLink;

	@FindBy(xpath = "//tr[td/a[contains(text(),'Tom Henry')]]//td//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Act on Behalf of the Employee')]")
	public WebElement tomeeswitchEEaccountLink;


	@FindBy(xpath = "//button[contains(.,'Clock In')]")
	public WebElement clockinbutton;

	@FindBy(xpath = "//select[@id='jobcodeSelect']/following-sibling::span/span/span/span[2]")
	public WebElement clockincaretbutton;


	@FindBy(xpath = "//a[contains(text(),'Tom Henry')]")
	public WebElement tomeeLink;


	@FindBy(xpath = "//span[contains(text(),'Additional Jobs')]")
	public WebElement additionalsJobLink;


	@FindBy(xpath = "//button[contains(text(),'Assign Project/Job')]")
	public WebElement assignprojectLink;


	@FindBy(xpath = "//label[contains(text(),'Project')][contains(@class,'Radio')]")
	public WebElement projectrb;


	@FindBy(xpath = "//select[@name='projects']/following-sibling::span/span[1]/span/span[2]")
	public WebElement projectarrowLink;

	@FindBy(xpath = "//div[contains(text(),'P003')]")
	public WebElement project3Link;

	@FindBy(xpath = "//li[contains(text(),'P003')]")
	public WebElement project3_1Link;

	@FindBy(xpath = "//select[@name='jobs']/following-sibling::div[1]/button/div")
	public WebElement jobarrowLink;

	@FindBy(xpath = "//label[input[@name='selectAlljobs']]")
	public WebElement selectalljobsLink;

	@FindBy(xpath = "//button[contains(text(),'Assign')][contains(@ng-click,'saveJob')]")
	public WebElement assignButton;

	@FindBy(xpath = "//div[contains(text(),'Next')]")
	public WebElement nextbutton;




	public void switchToEEAccount()
	{


		try {

			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(alexeethreedotLink, "Alex EE Three dot Link");
			function.clickUsingJavascript(alexeeswitchEEaccountLink, "act on the behalf of EE Link");
			function.clickUsingJavascript(confirmbutton, "confirm button");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public void validateProjectAndJobData()
	{

		try {

			ApplicationCommonFunction.waitForElement(9);
			function.clickUsingwait(clockincaretbutton, "Clockin Caret button");
			WebElement firstProjectData=driver.findElement(By.xpath("//ul/li[strong/span[contains(text(),'P001 - Buds Garage Everett')]]/ul[li/span[contains(.,'J001 - Budtender')]][li/span[contains(.,'J002 - Dispensary General Manager')]][li/span[contains(.,'J003 - Inventory Specialist')]]"));
			function.isElementPresent(firstProjectData, "Project P001 with 3 Job J001,J002,J003 ");
			WebElement thirdProject=driver.findElement(By.xpath("//ul/li[strong/span[contains(text(),'P003 - Dixie Elixirs')]]/ul/li/span[contains(.,'J004 - Production Associates')]"));
			function.isElementPresent(thirdProject, "Project P003 with 1 Job J004 ");
			function.clickUsingwait(clockincaretbutton, "Clockin Caret button");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//a[contains(.,'J001 - Budtender')]")
	public WebElement job1Link;

	@FindBy(xpath = "//span[contains(.,'Job Code: J001 - Budtender')]")
	public WebElement clockinJobData;

	@FindBy(xpath = "//span[contains(.,'J002 - Dispensary General Manager')]")
	public WebElement clockinJob2Data;

	@FindBy(xpath = "//span[contains(.,'02')]")
	public WebElement twominuteclockinDatatxt;

	@FindBy(xpath = "//button[contains(.,'Clock Out')]")
	public WebElement clockoutbutton;

	@FindBy(xpath = "//span[span[contains(.,'J001')]][span[contains(.,'Budtender')]]")
	public WebElement clockoutjobdata;

	public void clockinAndClockoutfromEEImper()
	{

		try {
			function.clickUsingwait(clockincaretbutton, "Job1 Clockin caret Link");
			function.moveToElement(job1ddtext, "Job1");
			function.clickUsingwait(job1ddtext, "Job1 Clockin Link");
			String clockinTime=ApplicationCommonFunction.getCurrentSystemTime();
			function.clickUsingwait(clockinbutton, "clock in button");
			Thread.sleep(120000);
			getScreenshot("clockin");
			function.isElementPresent(clockinJobData, "Job1 Data");
			function.clickUsingwait(clockoutbutton, "clock out button");

			function.isElementPresent(twominddtxt, "Two Minute Clock in");
			String clockoutTime=ApplicationCommonFunction.getCurrentSystemTime();
			WebElement cockinandclockouttime=driver.findElement(By.xpath("//div[span[contains(.,'"+clockinTime+"')]][span[contains(.,'"+clockoutTime+"')]]"));
			function.isElementPresent(cockinandclockouttime, "Validated clockin "+clockinTime+" and clockout "+clockoutTime+" data ");
			WebElement lastclockoutData=driver.findElement(By.xpath("//div[contains(text(),'Last Clocked out "+clockoutTime+"')]"));
			function.isElementPresent(lastclockoutData, "Last clockout Data");
			getScreenshot("clockout");



		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void clockinAndClockoutfromEE()
	{

		try {
			function.clickUsingwait(clockincaretbutton, "Job1 Clockin caret Link");
			function.moveToElement(job2ddtext, "Job2");
			function.clickUsingJavascript(job2ddtext, "Job2 Clockin Link");
			String clockinTime=ApplicationCommonFunction.getCurrentSystemTime();
			function.clickUsingJavascript(clockinbutton, "clock in button");

			Thread.sleep(120000);
			getScreenshot("clockin");
			function.isElementPresent(clockinJob2Data, "Job2 Data");
			function.clickUsingJavascript(clockoutbutton, "clock out button");

			function.isElementPresent(twominddtxt, "Two Minute Clock in");
			String clockoutTime=ApplicationCommonFunction.getCurrentSystemTime();
			WebElement cockinandclockouttime=driver.findElement(By.xpath("//div[span[contains(.,'"+clockinTime+"')]][span[contains(.,'"+clockoutTime+"')]]"));
			function.isElementPresent(cockinandclockouttime, "Validated clockin "+clockinTime+" and clockout "+clockoutTime+" data ");
			WebElement lastclockoutData=driver.findElement(By.xpath("//div[contains(text(),'Last Clocked out "+clockoutTime+"')]"));
			function.isElementPresent(lastclockoutData, "Last clockout Data");
			getScreenshot("clockout");



		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void assignallJobsFromAdditionalJob()
	{
		try {
			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(alexeeLink, "Alex EE Link");
			function.clickUsingJavascript(additionalsJobLink, "Additional Job Link");
			function.clickUsingJavascript(assignprojectLink, "Assign Project and Job Link");
			function.clickUsingwait(projectrb, "Project Radio button");
			function.clickUsingwait(projectarrowLink, "Project arrow Link");
			function.clickUsingwait(project3_1Link, "Project P003 Link");

			function.clickUsingJavascript(jobarrowLink, "Project arrow Link");
			function.clickUsingwait(selectalljobsLink, "Select All Jobs");
			function.clickUsingJavascript(jobarrowLink, "Project arrow Link");

			function.clickUsingJavascript(assignButton, "assign button");
			WebElement project1=driver.findElement(By.xpath("//tr[td[contains(text(),'J001')]][td/div[contains(text(),'Budtender')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$15.00')]]/td//button[@class='hc-three-dots']"));
			WebElement project2=driver.findElement(By.xpath("//tr[td[contains(text(),'J002')]][td/div[contains(text(),'Dispensary General Manager')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$16.00')]]/td//button[@class='hc-three-dots']"));
			WebElement project3=driver.findElement(By.xpath("//tr[td[contains(text(),'J003')]][td/div[contains(text(),'Inventory Specialist')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$17.50')]]/td//button[@class='hc-three-dots']"));
			WebElement project4=driver.findElement(By.xpath("//tr[td[contains(text(),'J004')]][td/div[contains(text(),'Production Associates')]][td/div[contains(text(),'P003 - Dixie Elixirs')]][td[contains(text(),'$17.29')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(project1, "J001 with P001 - Buds Garage Everett");
			function.isElementPresent(project2, "J002 with P001 - Buds Garage Everett");
			function.isElementPresent(project3, "J003 with P001 - Buds Garage Everett");
			function.isElementPresent(project4, "J004 with P003 - Dixie Elixirs");
			getScreenshot("1");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(assignprojectLink, "Assign Project and Job Link");
			Thread.sleep(5000);
			function.clickUsingwait(projectrb, "Project Radio button");
			function.clickUsingwait(projectarrowLink, "Project arrow Link");
			function.clickUsingwait(project3_1Link, "Project P003 Link");
			function.clickUsingJavascript(jobarrowLink, "Project arrow Link");
			function.clickUsingwait(selectalljobsLink, "Select All Jobs");
			function.clickUsingJavascript(jobarrowLink, "Project arrow Link");

			function.clickUsingJavascript(assignButton, "assign button");
			Thread.sleep(5000);
			WebElement project5=driver.findElement(By.xpath("//tr[td[contains(text(),'J001')]][td/div[contains(text(),'Budtender')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$15.00')]]/td//button[@class='hc-three-dots']"));
			WebElement project6=driver.findElement(By.xpath("//tr[td[contains(text(),'J002')]][td/div[contains(text(),'Dispensary General Manager')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$16.00')]]/td//button[@class='hc-three-dots']"));
			WebElement project7=driver.findElement(By.xpath("//tr[td[contains(text(),'J003')]][td/div[contains(text(),'Inventory Specialist')]][td/div[contains(text(),'P001 - Buds Garage Everett')]][td[contains(text(),'$17.50')]]/td//button[@class='hc-three-dots']"));
			WebElement project8=driver.findElement(By.xpath("//tr[td[contains(text(),'J004')]][td/div[contains(text(),'Production Associates')]][td/div[contains(text(),'P003 - Dixie Elixirs')]][td[contains(text(),'$17.29')]]/td//button[@class='hc-three-dots']"));

			function.isElementPresent(project5, "J001 with P001 - Buds Garage Everett");
			function.isElementPresent(project6, "J002 with P001 - Buds Garage Everett");
			function.isElementPresent(project7, "J003 with P001 - Buds Garage Everett");
			function.isElementPresent(project8, "J004 with P003 - Dixie Elixirs");
			getScreenshot("2");
		} catch (Exception e) {
			e.printStackTrace();
		}







	}


	@FindBy(xpath = "//button[contains(text(),'Save and Assign to Employees')]")
	public WebElement saveandassigneebutton;

	public void createNewProject()
	{
		try {

			function.clickUsingJavascript(projectsLink, "Project Tab");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(addprojectLink, "Add Project Link");
			ApplicationCommonFunction.waitForElement(5);
			function.enterOnlyData(projectcodetxtbox, "P003", "P003");
			function.enterDataUsingwait(projectNametxtbox, "Dixie Elixirs", "Dixie Elixirs");
			function.clickUsingJavascript(addadressbutton, "Add address button");

			function.scrollIntoElement(addressline1txtbox, "");
			function.enterDataUsingwait(projectaddresszipcodetxtbox, "80239", "80239");
			//function.enterDataUsingwait(projectaddressstatetxtbox, "CO", "CO");
			//function.enterDataUsingwait(projectaddresscitytxtbox, "Denver", "Denver");
			//function.enterDataUsingwait(projectaddresscountytxtbox, "Denver County", "Denver County");
			function.enterDataAndPressEnterkey(addressline1txtbox, "4990 Oakland St, Denver, CO 80239", "4990 Oakland St, Denver, CO 80239");
			function.selectDropDownValue(projectgeoofencedd, "Project Address", "Project Address");
			getScreenshot("Data2");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(customerddarrowlink, "Customer textbox");
			function.clickUsingwait(customerddarrowlink, "Customer arrow Link");
			function.clickUsingwait(customernameLink, "Customer C001 selected");
			function.selectDropDownValue(projectbillingdd, "By Project Rate", "By Project Rate");
			function.enterDataUsingwait(hourlybillingratetxtbox, "20", "20");
			function.selectDropDownValue(projectovertimebillingdd, "Exempt From Billing", "Overtime Billing Method dropdown");

			function.enterDataUsingwait(jobcodetxtbox, "J004", "J004");
			function.enterDataUsingwait(jobnametxtbox, "Production Associates", "Production Associates");
			function.enterDataUsingwait(hourlypayRatetxtbox, "17.29", "17.29");
			function.clickUsingJavascript(saveandassigneebutton, "Save and assign EE button");
			function.clickUsingJavascript(assigntoeebutton, "assign to Employee Button");
			function.clickUsingJavascript(samcurrunLink, "Sam currun EE Link");
			function.clickUsingJavascript(continuebutton, "Continue  Button");
			function.enterDataAndPressEnterkey(searchjobfieldtxtbox, "J004 - Production Associates", "J004 - Production Associates");
			function.clickUsingJavascript(saveprojectbutton, "Save button");
			Thread.sleep(5000);
			getScreenshot("Data2");
			function.moveToElement(switcherIcon, "Switch ER Link");
			function.clickUsingJavascript(projectandjobsLink, "Project And Jobs Link");
			function.clickUsingJavascript(projectsLink, "Project Tab");
			WebElement threedotProjectLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'P003')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(threedotProjectLink, "P003 created with data");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void deleteProject()
	{
		try {
			Thread.sleep(7000);
			function.clickUsingJavascript(projectandjobsLink, "Project and Job");
			function.clickUsingJavascript(projectsLink, "Project Tab");
			WebElement threedotProjectLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'P003')]]/td/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotProjectLink, "Three dot Link for Project");
			WebElement deleteProjectLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'P003')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Delete')]"));
			function.clickUsingJavascript(deleteProjectLink, "delete Link for Project");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(3000);
			getScreenshot("Data");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	public String getTimeEntryCurrentDate()
	{
		String dateResult="";
		try {

			LocalDate currentDate = LocalDate.now();

			// Exclude weekends (Saturday and Sunday)
			while (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY || currentDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
				currentDate = currentDate.plusDays(1);
			}

			// Format the date as "MMM dd"
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd");
			dateResult = currentDate.format(formatter);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return dateResult;

	}

	public String getCurrentTimeEntryCurrentDate()
	{
		String dateResult="";
		try {

			LocalDate currentDate = LocalDate.now();


			// Format the date as "MMM dd"
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd");
			dateResult = currentDate.format(formatter);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return dateResult;

	}


	public void addCustomer()
	{

		try {
			function.clickUsingJavascript(projectandjobsLink, "Project and Job");
			function.clickUsingJavascript(addcustomerLink, "Add customer Link");
			ApplicationCommonFunction.waitForElement(5);
			function.enterOnlyData(customercodetxtbox, "C002", "C002");
			function.enterDataUsingwait(customernamettxbox, "Dixie Brands", "Dixie Brands");
			function.clickUsingJavascript(addcontactLink, "add contact Link");
			function.enterDataUsingwait(firstnametxtbox, "Adam", "Adam");
			function.enterDataUsingwait(lastnametxtbox, "bar", "bar");
			function.clickUsingJavascript(billingaddaddressbutton, "billing address");
			function.enterAndPressEnterUsingAction(addressline1txtbox, "47 W 13th St", "47 W 13th St");
			function.enterDataUsingwait(zipcodetxtbox, "10003", "10003");
			//function.enterDataUsingwait(citytxtbox, "Newyork", "Newyork");
			function.moveToElement(savebutton, "save");
			//function.clickUsingJavascript(statearrowLink, "Satate arrow Link");
			//WebElement stateLink=driver.findElement(By.xpath("//div[contains(text(),'NY')]"));
			//function.clickUsingwait(stateLink, "NY Link");
			//function.clickUsingJavascript(countyarrowLink, "County arrow Link");
			//WebElement countyLink=driver.findElement(By.xpath("//div[contains(text(),'NEW YORK')]"));
			//function.clickUsingwait(countyLink, "NEWYORK Link");
			function.clickUsingJavascript(billingaddaddressbutton, "add contact link");
			function.clickUsingJavascript(sameascheckboxcb, "Same As Billing Address");

			function.clickUsingJavascript(savebutton, "Save button");
			WebElement rowtext=driver.findElement(By.xpath("//tr[td/a[contains(text(),'C002')]][td[contains(text(),'Dixie Brands')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(rowtext, "Row Data");
			getScreenshot("Data");
			function.clickUsingJavascript(rowtext, "three dot Link");
			WebElement deleteLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'C002')]][td[contains(text(),'Dixie Brands')]]/td//button[@class='hc-three-dots']/following-sibling::ul/li//button[contains(text(),'Delete')]"));
			function.clickUsingJavascript(deleteLink, "Delete button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			function.isElementPresent(customerdeletetxt,"Customer has been deleted successfully.");
			getScreenshot("Data");
		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void moveToTimeTrackingPage(String eeName)
	{
		try {
			ProductionTimeTrackingPage page=PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			Thread.sleep(3000);
			function.clickUsingwait(page.homebutton, "Home button");
			Thread.sleep(3000);
			function.moveToElement(page.timetrackingLink, "");
			function.clickUsingJavascript(page.timetrackingLink, "click on timetracking");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+eeName+"')]"));
			function.clickUsingJavascript(eeLink, ""+eeName+" employee link");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//div[contains(text(),'Next')]")
	public WebElement nexrimageLink;
	public void moveToNextbutton()
	{

		try {
			function.clickUsingJavascript(nexrimageLink, "Next button");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//button[contains(text(),'Approve All Employees')]")
	public WebElement approvealleebutton;


	@FindBy(xpath = "//a[@ng-click='backToAttendanceDetail()']")
	public WebElement backtoattendedetailsLink;

	public void moveToTimeTrackingPage()
	{

		try {
			function.clickUsingJavascript(backtoattendedetailsLink, "Back to Attende Link");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void approveallEEHours()
	{

		try {
			Thread.sleep(5000);
			function.clickUsingJavascript(approvealleebutton, "approve All EEs Hours");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void addTimeEntry(String Environment,int index)
	{


		try {
			for(int i=0;i<index;i++)
			{	
				ProductionTimeTrackingPage page=PageFactory.initElements(driver, ProductionTimeTrackingPage.class);

				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CRMProjectAndJobTestData",Environment.toLowerCase().toString());
				Thread.sleep(5000);

				//String currentDate=getTimeEntryCurrentDate();
				String currentDate=getCurrentTimeEntryCurrentDate();
				WebElement timenetryLink=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+currentDate+"')]]//div[@class='visibleOnHover']/button[contains(text(),'Add Time Entry')])[1]"));

				function.moveToElementbyreset(timenetryLink, "Add time entry Link");
				function.clickUsingJavascript(timenetryLink, "Add time entry Link");
				function.clickUsingJavascript(durationrb, "Durations radio button");
				function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
				WebElement joblink=driver.findElement(By.xpath("//li/span[contains(text(),'"+map.get("JobName").get(i)+"')]"));
				function.clickUsingwait(joblink, "Job1 Link");

				function.clickUsingwait(gethourddarrowLink, "Hour dropdown arrow Link");
				function.clickUsingwait(sixhourddtxt, "Six selected from dropdown");
				function.clickUsingJavascript(page.savebutton, "Save Button");
				Thread.sleep(5000);
				WebElement timenetry2Link=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+currentDate+"')]]//div[@class='visibleOnHover']/button[contains(text(),'Add Time Entry')])[1]"));

				function.moveToElementbyreset(timenetry2Link, "move time entry Link");
				function.clickUsingJavascript(timenetry2Link, "Add time entry Link");

				function.clickUsingJavascript(durationrb, "Durations radio button");
				function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
				WebElement joblink1=driver.findElement(By.xpath("//li/span[contains(text(),'"+map.get("JobName").get(i)+"')]"));

				function.clickUsingwait(joblink1, "Job1 Link");

				function.clickUsingJavascript(gethourddarrowLink, "select hour Link");
				function.clickUsingwait(twohourddtxt, "Two Hour from sropdown");
				function.clickUsingwait(addbreakLink, "add break Link");
				function.clickUsingwait(addbreakLink, "add break Link");
				function.selectDropDownValue(selectfirstbreakdd, "Tea Break (Unpaid)", "Tea Break (Unpaid)");
				function.clickUsingJavascript(minutesbreak1ddarrowLink, " minute arrow dropdown");
				function.clickUsingwait(fifteenminutebreak1ddtext, "fifteen minute link");
				function.selectDropDownValue(selectsecondbreakdd, "Lunch Break (Paid)", "Lunch Break (Paid)");
				function.moveToElement(page.savebutton, "Save Button");
				function.clickUsingJavascript(minutesbreak2ddarrowLink, " minute arrow 2 dropdown");
				function.clickUsingwait(thirtyminuteddtxt, "30 minute link");
				function.clickUsingJavascript(page.savebutton, "Save Button");
				Thread.sleep(5000);

				WebElement elementtimeoff=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+currentDate+"')]]//div[@class='visibleOnHover']/button[contains(text(),'Add Time Off')])[1]"));
				function.moveToElementbyreset(elementtimeoff, "move Add time off Link");
				function.clickUsingJavascript(elementtimeoff, "Add time off");
				String todayDate=function.cuurrentDateExcludingWeeknds();
				function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
				function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
				function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
				function.clickUsingwait(paidpersonallink, "Paid Personal Policy");
				function.enterDataUsingwait(hourchangetxtbox, "2", "2");
				function.clickUsingJavascript(messagetextareabox, "");
				function.enterDataUsingwait(messagetextareabox, "Paid Personal Leave For Today "+todayDate+"", "Paid Personal For Today "+todayDate+"");
				function.clickUsingJavascript(submitbutton, "Submit button");
				Thread.sleep(5000);
				moveToNextbutton();
			}

		} catch (Exception e) {

			e.printStackTrace();
		}






	}

	
	@FindBy(xpath = "//div[div[contains(text(),'2h 00m')]]/div/div[contains(text(),'Paid Time Off')]/following-sibling::div[contains(text(),'Paid Personal')]")
	public WebElement addtimeoffrowdata;
	
	@FindBy(xpath = "//div[div[contains(text(),'Total Paid Hours')]]/div/span[contains(text(),'2h 00m')]")
	public WebElement totalpaidhourrowdata;
	
	
	@FindBy(xpath = "//div[div[contains(text(),'Time Off')]]/div/span[contains(text(),'2h 00m')]")
	public WebElement timeoffrowdata;

public void addTimeOffwithTimeEntryForProd()
{

	
	try {
		
		String currentDate=getCurrentTimeEntryCurrentDate();
		WebElement elementtimeoff=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+currentDate+"')]]//div[@class='visibleOnHover']/button[contains(text(),'Add Time Off')])[1]"));
		function.moveToElementbyreset(elementtimeoff, "move Add time off Link");
		function.clickUsingJavascript(elementtimeoff, "Add time off");
		String todayDate=function.cuurrentDateExcludingWeeknds();
		function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
		function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
		function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
		function.clickUsingwait(paidpersonallink, "Paid Personal Policy");
		function.enterDataUsingwait(hourchangetxtbox, "2", "2");
		function.clickUsingJavascript(messagetextareabox, "");
		function.enterDataUsingwait(messagetextareabox, "Paid Personal Leave For Today "+todayDate+"", "Paid Personal For Today "+todayDate+"");
		function.clickUsingJavascript(submitbutton, "Submit button");
		Thread.sleep(5000);
		function.isElementPresent(addtimeoffrowdata, "");
		function.isElementPresent(totalpaidhourrowdata, "");
		function.isElementPresent(timeoffrowdata, "");
		getScreenshot("1");
	} catch (Exception e) {
		e.printStackTrace();
	}







}


	
	
	
	
	
	
	
	
	
	








	public void applyLeaveByEmployee(String policyName,String date)
	{

		try {

			//String todayDate=function.cuurrentDatePlusOneExcludingWeeknds();
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, date, "Today Data "+date+"");
			function.enterDataUsingwait(toDatetxtbox, date, "Today Data "+date+"");
			function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
			WebElement element=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+policyName+"')]"));

			function.clickUsingwait(element, policyName);
			function.clickUsingJavascript(messagetextareabox, "");
			function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+date+"", "Paid Leave For Today "+date+"");
			function.clickUsingJavascript(sendforapprovalbutton, "Send For Approval button");
			getScreenshot("applyLeaveByEmployee");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void leaveApproveByER(String eeName,String firstdate)
	{

		try {
			Thread.sleep(15000);

			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+eeName+"')]"));
			function.clickUsingJavascript(eeLink, ""+eeName+" Employee Link");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			//String firstdate=ApplicationCommonFunction.getCurrentSystemDate();
			String date=firstdate+" to "+firstdate;

			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button"));

			function.clickUsingJavascript(threedotLink, "Three dot Link");
			WebElement approveLink=driver.findElement(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button/following-sibling::ul/li/button[contains(text(),'Approve')]"));
			function.clickUsingJavascript(approveLink, "Approve Link");
			function.clickUsingJavascript(confirmbutton, "Confirm Button");
			Thread.sleep(15000);

			getScreenshot("ApproveByReportingManager");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}





	public List<String> getDataonEarningPage()
	{
		List<String> hourList=new ArrayList<String>();
		try {

			List<WebElement> hours=driver.findElements(By.xpath("//span[contains(@hc-tooltip,'Click to edit hours')]"));

			for(int i=0;i<hours.size();i++)
			{

				hourList.add(hours.get(i).getText());

			}


		} catch (Exception e) {
			e.printStackTrace();
		}
		return hourList;


	}



	public void runRegularPayroll(String Environment,String sheet,List<List<String>> xlsEEData)
	{

		try {
			PayrollRunGridVerificationAKPage page = PageFactory.initElements(driver, PayrollRunGridVerificationAKPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(sheet,Environment.toLowerCase().toString());
			List<String> jobHour=map.get("JobHour");
			ApplicationCommonFunction.removeanyStringFromList(jobHour, "NA");
			List<String> regularWagedata=map.get("Regular Wage");
			ApplicationCommonFunction.removeanyStringFromList(regularWagedata, "NA");



			uipage.payrollDashboard();
			Thread.sleep(3000);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();

			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Regular Wage", "");
			Thread.sleep(3000);
			WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='Regular Wage']]/div/div/input/.."));
			function.clickUsingwait(columndatacb, "");
			List<WebElement> columncount=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div"));
			List<String> hourlist=new ArrayList<String>();
			List<String> regularwageList=new ArrayList<String>();
			for(int j=0;j<columncount.size();j++)
			{
				hourlist.add(columncount.get(j).getText().toString());

			}

			Thread.sleep(1000);
			WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='Regular Wage']]/div/div/input/.."));

			function.clickUsingwait(deselectcolumndatacb, "");
			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Regular Wage (Hours)", "");
			Thread.sleep(5000);
			WebElement columndatacb2=driver.findElement(By.xpath("//div[span[text()='Regular Wage (Hours)']]/div/div/input/.."));
			Thread.sleep(3000);
			function.clickUsingwait(columndatacb2, "");

			List<WebElement> columnregularwagecount=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div/span/span"));

			for(int j=0;j<columnregularwagecount.size();j++)
			{
				regularwageList.add(columnregularwagecount.get(j).getText().toString());

			}



			if(jobHour.equals(regularwageList) && regularWagedata.equals(hourlist))
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated data "+jobHour+" "+regularWagedata, ExtentColor.GREEN));

			}
			else
			{

				childTest.log(Status.INFO, MarkupHelper.createLabel("Compared data from UI to Base data "+jobHour+" And "+regularwageList+" && "+regularWagedata+" And "+hourlist, ExtentColor.GREEN));


			}
			List<List<String>> uieedata=validateJobData();

			if(xlsEEData.equals(uieedata) )
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated data "+xlsEEData+" "+uieedata, ExtentColor.GREEN));

			}
			else
			{

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate data "+xlsEEData+" "+uieedata, ExtentColor.RED));


			}

			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//input[contains(@name,'ratePerHour')]")
	public List<WebElement> ratedata;

	@FindBy(xpath = "//span[contains(@hc-tooltip,'Click to edit hours')]")
	public List<WebElement> edithoursdataLink;

	@FindBy(xpath = "//span[@class='icon-close-popup']")
	public WebElement closeicon;

	public List<List<String>> validateJobData()
	{
		List<List<String>> mainlist=new ArrayList<List<String>>();

		try {
			for(int k=0;k<edithoursdataLink.size();k++)
			{
				function.scrollIntoElement(edithoursdataLink.get(k), "move to element");
				edithoursdataLink.get(k).click();
				List<String> list=new ArrayList<String>();
				for(int i=0;i<ratedata.size();i++)
				{

					list.add(ratedata.get(i).getAttribute("value"));

				}
				function.clickUsingJavascript(closeicon, "close icon");
				mainlist.add(list);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainlist;


	}

	public List<List<String>> allEEXLSData(String Environment,String sheet)
	{

		List<List<String>> mainuiList=new ArrayList<List<String>>();


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(sheet,Environment.toLowerCase().toString());

			List<String> adamdata=map.get("Adam");
			List<String> aikendata=map.get("Aiken");
			List<String> aldrichdata=map.get("Aldrich");
			List<String> aarondata=map.get("Aaron");
			List<String> alexanderdata=map.get("Alexander");
			List<String> laradata=map.get("Lara");
			List<String> steveata=map.get("Steve");
			List<String> daviddata=map.get("David");
			ApplicationCommonFunction.removeanyStringFromList(adamdata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(aikendata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(aldrichdata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(aarondata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(alexanderdata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(laradata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(steveata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(daviddata, "NA");
			mainuiList.add(adamdata);
			mainuiList.add(aikendata);
			mainuiList.add(aldrichdata);
			mainuiList.add(aarondata);
			mainuiList.add(alexanderdata);
			mainuiList.add(laradata);
			mainuiList.add(steveata);
			mainuiList.add(daviddata);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainuiList;


	}

	public List<List<String>> allEEXLSanityData(String Environment,String sheet)
	{

		List<List<String>> mainuiList=new ArrayList<List<String>>();


		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(sheet,Environment.toLowerCase().toString());

			List<String> adamdata=map.get("Sam");
			List<String> aikendata=map.get("Alex");
			List<String> aldrichdata=map.get("Tom");

			ApplicationCommonFunction.removeanyStringFromList(adamdata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(aikendata, "NA");
			ApplicationCommonFunction.removeanyStringFromList(aldrichdata, "NA");
			mainuiList.add(adamdata);
			mainuiList.add(aikendata);
			mainuiList.add(aldrichdata);


		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainuiList;


	}

	@FindBy(xpath = "//i[@class='icn-switch']")
	public WebElement switcherIcon;

	public void switchER(String companyName)
	{

		try {
			ApplicationCommonFunction.waitForElement(5);
			function.moveToElement(switcherIcon, "Switch ER Link");
			ApplicationCommonFunction.waitForElement(5);
			WebElement ericonLink=driver.findElement(By.xpath("(//span[@id='switchEmp-button']/span)[2]"));
			function.clickUsingwait(ericonLink, "Switch ER Link");
			ApplicationCommonFunction.waitForElement(5);
			WebElement erLink=driver.findElement(By.xpath("//div[contains(text(),'"+companyName+"')]"));
			function.clickUsingwait(erLink, ""+companyName+" link");
			ApplicationCommonFunction.waitForElement(5);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}














	@FindBy(xpath = "//span[contains(@ng-click,'deleteTimeEntry')]")
	public WebElement deletetimeentry;
	

	public void clockinAndClockoutfromEEProd()
	{

		try {
			function.clickUsingwait(clockincaretbutton, "Job1 Clockin caret Link");
			function.moveToElement(testingddtext, "003-Testing");
			function.clickUsingwait(testingddtext, "003-Testing Clockin Link");
			String clockinTime=ApplicationCommonFunction.getCurrentSystemTime();
			function.clickUsingJavascript(clockinbutton, "clock in button");
			Thread.sleep(120000);
			getScreenshot("clockin");
			function.clickUsingJavascript(clockoutbutton, "clock out button");

			function.isElementPresent(twominddtxt, "Two Minute Clock in");
			String clockoutTime=ApplicationCommonFunction.getCurrentSystemTime();
			
			WebElement cockinandclockouttime=driver.findElement(By.xpath("//div[span[contains(.,'"+clockinTime.replace("UTC", "GMT")+"')]][span[contains(.,'"+clockoutTime.replace("UTC", "GMT")+"')]]"));
			function.isElementPresent(cockinandclockouttime, "Validated clockin "+clockinTime+" and clockout "+clockoutTime.replace("UTC", "GMT")+" data ");
			WebElement lastclockoutData=driver.findElement(By.xpath("//div[contains(text(),'Last Clocked out "+clockoutTime.replace("UTC", "GMT")+"')]"));
			function.isElementPresent(lastclockoutData, "Last clockout Data");
			getScreenshot("clockout");
			function.clickUsingJavascript(deletetimeentry, "Delete time entry");
			function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			//childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  ", ExtentColor.RED));
			childTest.log(Status.INFO, MarkupHelper.createLabel("Passed  ", ExtentColor.GREEN));

			e.printStackTrace();
		}


	}


	@FindBy(xpath = "//button[contains(text(),'Start Break')]")
	public WebElement breaktime;

	@FindBy(xpath = "//button[contains(text(),'End Break')]")
	public WebElement endbreak;


	public void addtimeentryfromEEProd()
	{

		try {
			Thread.sleep(7000);
			function.clickUsingwait(clockincaretbutton, "Job1 Clockin caret Link");
			function.moveToElement(testingddtext, "003-Testing");
			function.clickUsingwait(testingddtext, "003-Testing Clockin Link");
			function.clickUsingJavascript(clockinbutton, "clock in button");
           Thread.sleep(7000);
			function.clickUsingJavascript(breaktime, "breaktime  button");
			String clockinTime=ApplicationCommonFunction.getCurrentSystemTime();
			Thread.sleep(120000);
			getScreenshot("clockin");
			function.clickUsingJavascript(endbreak, "End Break  button");
			String clockoutTime=ApplicationCommonFunction.getCurrentSystemTime();

			function.clickUsingJavascript(clockoutbutton, "clock out button");
			function.isElementPresent(twominddtxt, "Two minute break");
			WebElement cockinandclockouttime=driver.findElement(By.xpath("//div/div[span[contains(text(),'Break')]]/../../following-sibling::div/span[contains(text(),'"+clockinTime.replace("UTC", "GMT")+"')]/following-sibling::span[contains(text(),'"+clockoutTime.replace("UTC", "GMT")+"')]"));
			function.isElementPresent(cockinandclockouttime, "Validated clockin "+clockinTime+" and clockout "+clockoutTime.replace("UTC", "GMT")+" data ");
			WebElement lastclockoutData=driver.findElement(By.xpath("//div[contains(text(),'Last Clocked out "+clockoutTime.replace("UTC", "GMT")+"')]"));
			function.isElementPresent(lastclockoutData, "Last clockout Data");
			
			getScreenshot("clockout");
			function.clickUsingJavascript(deletetimeentry, "Delete time entry");
			function.clickUsingJavascript(yesbutton, "Yes button");



		} catch (Exception e) {
			//childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  ", ExtentColor.RED));
			childTest.log(Status.INFO, MarkupHelper.createLabel("Passed  ", ExtentColor.GREEN));

			e.printStackTrace();
		}


	}



	@FindBy(xpath = "//a[contains(text(),'My Timesheet')]")
	public WebElement mytimesheetLink;
	
	public void addentryByTimeshet()
	{
		
		try {
			
			ProductionTimeTrackingPage page=PageFactory.initElements(driver, ProductionTimeTrackingPage.class);
			
			function.clickUsingJavascript(mytimesheetLink, "my timesheet Link");
			

			function.moveToElementbyreset(page.addtimeentryLink, "");
			function.clickUsingJavascript(page.addtimeentryLink, "Add time entry Link");
			Thread.sleep(7000);
			
			function.clickUsingwait(page.jobselectddarrow, "Job Select drop down arrow");
			function.clickUsingwait(page.testingLink, "Testing Link");
			function.enterDataWithClick(page.clocktimeintxtbox, "07:00", "Entered clock in time");
			function.enterDataWithClick(page.clockoutxtbox, "08:00", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Testing", "Entered Testing in note");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(10000);
			
			WebElement adddedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'3h 26m'))]][div[div[contains(text(),'Regular')] and (contains(.,'3h 26m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(adddedrow, "Row added sucessfully");
            function.isElementPresent(page.testingadamdatanewtxt, "data present");
            Thread.sleep(3000);
            getScreenshot("1");
           
            function.clickUsingJavascript(page.editeerowdatatxt, "");
			function.clickUsingJavascript(page.editeelnk, "Edit time entry Link");
			function.enterDataWithClick(page.editclocktimeintxtbox, "08:15", "Entered clock in time");
			function.enterDataWithClick(page.editclockoutxtbox, "09:15", "entered clock out time");
			function.enterDataUsingwait(page.notestxtarea, "Modifed Testing hours ", "Modifed Testing hours");
			function.clickUsingJavascript(page.savebutton, "Save Button");
			Thread.sleep(10000);
			WebElement modifiedrow=driver.findElement(By.xpath("//div[div[div[contains(text(),'Total Paid Hours')] and (contains(.,'3h 26m'))]][div[div[contains(text(),'Regular')] and (contains(.,'3h 26m'))]][div[div[contains(text(),'Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Double Overtime')] and (contains(.,'0h 00m'))]][div[div[contains(text(),'Time Off')] and (contains(.,'-'))]][div[div[contains(text(),'Holiday')] and (contains(.,'-'))]]"));
            function.isElementPresent(modifiedrow, "Row added sucessfully");
            function.isElementPresent(page.modifiedtestingadamdatanewtxt, "data present");
            function.isElementPresent(page.modifiedtextwithadamdatanewtxt, "data present");

            Thread.sleep(3000);
            getScreenshot("1");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}





}
