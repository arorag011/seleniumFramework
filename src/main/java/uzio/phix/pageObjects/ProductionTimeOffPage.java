package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class ProductionTimeOffPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;

	@FindBy(xpath = "//a[contains(.,'Adam Bar')]")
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

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Policy For ER Admin')]")
	public WebElement policyforerAdminlink;   


	@FindBy(xpath = "//textarea")
	public WebElement messagetextareabox;

	@FindBy(xpath = "//button[contains(.,'Submit')]")
	public WebElement submitbutton;

	@FindBy(xpath = "//div[button][contains(.,'Time off request for Adam Bar is approved.')]/button")
	public WebElement alertmessagebyeradmin;

	@FindBy(xpath = "//div[button][contains(.,'Your time off request has been sent for approval.')]/button")
	public WebElement alertmessagebyeerequesttxt;

	@FindBy(xpath = "//button[contains(.,'Adjust Balance')]")
	public WebElement adjustBalanceLink;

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
	
	@FindBy(xpath = "(//div[@class='timeoff-heading']//button[contains(.,'Approve')])[5]")
	public WebElement approveupdatedbutton;

	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmbutton;

	@FindBy(id="inbox_field")
	public WebElement tofieldtxtbox;

	@FindBy(xpath = "(//button[contains(.,'GO')])[2]")
	public WebElement gobutton;

	@FindBy(xpath = "//a[contains(.,'here')]")
	public WebElement hereLink;

	@FindBy(xpath = "//h4[contains(.,'Leave Approved!')][span[@class='icon-hc-tick-white']]")
	public WebElement leaveapprovedtxt;

	@FindBy(xpath = "//button[contains(.,'No Thanks')]")
	public WebElement nothanksbutton;

	//@FindBy(xpath = "(//div/p/a[contains(text(),'Approve')])[1]")
	//public WebElement approveemailLink;
	
    @FindAll({
	@FindBy(xpath = "(//a[contains(text(),'Approve')][contains(@href,'mailinator')])"),
	@FindBy(xpath = "(//p/a[contains(text(),'Approve')])[1]")
    })
	public WebElement approveemailLink;

	@FindBy(xpath = "//a[contains(@href,'/reports')]")
	public WebElement reportsLink;

	@FindBy(xpath = "//button[contains(text(),'Allow all')]")
	public WebElement acceptbutton;

	@FindBy(xpath = "//h4[contains(.,'Time Reports')]")
	public WebElement timeoffReportLink;

	@FindBy(xpath = "//a[contains(.,'Time Off Balance Report')]")
	public WebElement timeoffbalancereportLink;

	@FindBy(xpath = "(//select[@id='selectEmployers']/following-sibling::div/button/span)[1]")
	public WebElement timeoffpolicyarrowlink;

	@FindBy(xpath = "(//label[input[@name='selectAllmultiselect{{filter.filterName}}']])[1]")
	public WebElement timeoffpolicyselectAllcb;

	@FindBy(xpath = "(//select[@id='selectEmployers']/following-sibling::div/button/span)[2]")
	public WebElement selectemployeearrowlink;

	@FindBy(xpath = "(//label[input[@name='selectAllmultiselect{{filter.filterName}}']])[2]")
	public WebElement selectemployeeSelectAllcb;

	@FindBy(id="rangeFrom")
	public WebElement rangefromtxtbox;

	@FindBy(name="to")
	public WebElement rangetotxtbox;

	@FindBy(xpath = "//button[contains(.,'Run Report')]")
	public WebElement runreportbutton;

	@FindBy(xpath = "//tr[td[contains(.,'Time Off Balance Report')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']")
	public WebElement timeoffbalancereportrow;

	@FindBy(xpath = "//tr[td[contains(.,'Time Off Used and Scheduled Report')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']")
	public WebElement timeoffusedAndscheduledreportrow;


	@FindBy(xpath = "//a[contains(.,'Time Off Used and Scheduled Report')]")
	public WebElement timeoffusedAndScheduledReportLink;


	@FindBy(id="user_email")
	public WebElement useremailtxtbox;

	@FindBy(id="user_password")
	public WebElement passwordtxtbox;

	@FindBy(xpath = "//a[contains(.,'Next')]")
	public WebElement nextbutton;

	@FindBy(name="commit")
	public WebElement logininbutton;

	@FindBy(name="quick_filter")
	public WebElement quickfiltersearchbutton;

	@FindBy(xpath = "(//a[span[contains(.,'Adam Bar requested time off')]])[1]")
	public WebElement searchEELinked;


	@FindBy(xpath = "(//a[contains(.,'Approve')])[1]")
	public WebElement approveEEbutton;
	
	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmupdatedbutton;
	
	@FindBy(xpath = "//textarea[contains(@ng-model,'comment')]")
	public WebElement leaveapproveoptionaltext;
	
	@FindBy(xpath = "//li/a[contains(text(),'Completed')]")
	public WebElement completedlink;
	
	@FindBy(xpath = "(//div[div[contains(text(),'Leave Approved by reporting Manager')]][div[contains(.,'Approved')]])[2]")
	public WebElement leaveapprovebyreportingmanagertxt;
	
	@FindBy(xpath = "(//div[contains(@ng-repeat,'leaveRequest in timeoff.pageData.leaveRequestsList')]/div/div/div/div/span[contains(text(),'Time Off Paid Personal')])[15]")
	public WebElement leaveapprovedlink;

	@FindBy(xpath = "//button[contains(.,'Add a comment')]")
	public WebElement addacommentbutton;
	@FindBy(xpath = "//button[contains(.,'Ok')]")
	public WebElement okbutton;
	
	//@FindBy(xpath = "//li[a/span[contains(text(),'Time Off')]]")
	//public WebElement timeoffhoverLink;
	
	@FindBy(xpath = " //a[contains(text(),'Policies')]")
	public WebElement timeoffPoliciesLink;
	
	@FindBy(xpath = "//button[contains(text(),'Action')]")
	public WebElement actionLink;
	
	@FindBy(xpath = "//button[contains(text(),'Add Time Off Policy')]")
	public WebElement addpolicyLink;
	
	@FindBy(id="policyName")
	public WebElement policyNametxtbox;
	
	@FindBy(id="policyStartDate")
	public WebElement policystartDatetxtbox;
	
	@FindBy(xpath = "//select[@id='accrualMethod']/following-sibling::span/span[1]")
	public WebElement accrualmehodarrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Weekly')]")
	public WebElement weeklylnktxt;
	
	
	@FindBy(xpath = "//span[@id='dayOfWeek-button']/span[1]")
	public WebElement dayofweekarrowLink;
	
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Monday')]")
	public WebElement mondaylnktxt;
	
	@FindBy(id="accrualAmount")
	public WebElement accrualamounttxtboxElement;
	
	@FindBy(xpath = "//span[@id='carryOverOnStrategy-button']/span[1]")
	public WebElement accrualbalanceresetarrowLink;
	
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Calendar')]")
	public WebElement calendarlnktxt;
	

	@FindBy(xpath = "//span[@id='approver-button']/span[1]")
	public WebElement whoapprovearrowLink;
	
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Employer Administrator')]")
	public WebElement eradminlnktxt;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Flat Amount on Hours Worked')]")
	public WebElement flatamounthourlnktxt;
	
	
	@FindBy(xpath = "//button/span[contains(text(),'Save and Continue')]")
	public WebElement saveandcontinuebutton;
	
	
	@FindBy(xpath = "//div[h4[contains(text(),'Automation Testing Paid Policy')]]/button")
	public WebElement automationdeletePolicyLink;
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//label[input[@id='isMaximumUsageLimit_no']]")
	public WebElement maxuagelimtnorb;
	
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	
	public void createLeavePolicy()
	{
		
		try {
			ApplicationCommonFunction.waitForElement(10);
			function.scrollIntoElement(timeoffhoverlink, "Time off hover");
			function.moveToElement(timeoffhoverlink, "Time off hover");
			function.clickUsingJavascript(timeoffhoverlink, "Time off hover");
			function.clickUsingJavascript(timeoffPoliciesLink, "Time off Plicies Link");
			//function.clickUsingJavascript(actionLink, "Action Link");
			function.clickUsingJavascript(addpolicyLink, "Add Time Off Policy Link");
			function.enterDataUsingwait(policyNametxtbox, "Automation Testing Paid Policy", "Automation Testing Paid Policy");
			function.enterDataUsingwait(policystartDatetxtbox, "01/01/2024", "01/01/2024");
			function.clickUsingJavascript(accrualmehodarrowLink, "Accrual Method Link");
			function.clickUsingwait(weeklylnktxt, "Weekly Link");
			function.clickUsingJavascript(dayofweekarrowLink, "Day Of week arrow Link");
			function.clickUsingwait(mondaylnktxt, "Monday Link");
			function.enterDataUsingwait(accrualamounttxtboxElement, "0.5", "0.5");
			
			function.clickUsingJavascript(accrualbalanceresetarrowLink, "Accrual Balance arrow Link");
			function.clickUsingwait(calendarlnktxt, "Calendar anniversary Link");
			
			function.clickUsingJavascript(whoapprovearrowLink, "Who approves Arrow Link");
			function.clickUsingwait(eradminlnktxt, "Employer Administrator Link");
			function.clickUsingwait(maxuagelimtnorb, "Is there a maximum usage limit? No");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(5000);
			getScreenshot("1");
			function.isElementPresent(automationdeletePolicyLink, "Sucessfully Created Policy");
			function.clickUsingJavascript(automationdeletePolicyLink, "delete Policy Link");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			getScreenshot("1");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}


	public void applyLeaveByEmployerAdmin()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paidtimeoffpaidpersonallink, "Paid Sick Off Policy");
			Thread.sleep(7000);
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			function.isElementPresent(alertmessagebyeradmin, "Alert message Time off request for Adam Bar is approved. with cross icon");
			function.clickUsingJavascript(alertmessagebyeradmin, "Alert message cross icon");
			String datemessage=todayDate+" to "+todayDate;
			WebElement elementAddedLeaverow=driver.findElement(By.xpath("//tr[td[contains(.,'"+datemessage+"')]][td[contains(.,'1.00 Days')]][td[contains(.,'Approved')]][td/div/button[@class='hc-three-dots']][td[contains(.,'Time Off Paid Personal')]]"));
			function.isElementPresent(elementAddedLeaverow, "Verify Newly add time off request row with approved status By employer Admin");
			getScreenshot("applyLeaveByEmployerAdmin");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void adjustLeaveBalance()
	{

		try {
			function.clickUsingJavascript(adjustBalanceLink, "Adjust Balance Link");
			String currentBalanceleavevaluetxt=driver.findElement(By.xpath("//div[div[contains(text(),'Current Balance')]]/div/span[1]/..")).getText();
			String adjustleavevaluetxt=driver.findElement(By.xpath("//div[div[contains(text(),'Adjustment')]]/div/span[1]/..")).getText();
			System.out.println(currentBalanceleavevaluetxt+" "+adjustleavevaluetxt);
			String updatedcurrentBalance=currentBalanceleavevaluetxt.replace("(", "").replace(")", "").replace("Days", "").trim().replace(" ", "");
			String updatedadjustmentalance=adjustleavevaluetxt.replace("(", "").replace(")", "").replace("Days", "").trim().replace(" ", "");
			System.out.println(updatedadjustmentalance+" "+updatedcurrentBalance);
			double value=Double.parseDouble(updatedadjustmentalance)+Double.parseDouble(updatedcurrentBalance);
			String updatedvalue= String.valueOf(value)+"0";
			System.out.println(updatedvalue);
			String newBalanceleavevaluetxt=driver.findElement(By.xpath("//div/div[div/span[contains(text(),'New Balance:')]]/div/following-sibling::div")).getText();
			String updatednewBalanceleavevaluetxt=newBalanceleavevaluetxt.replace("(", "").replace(")", "").replace("Days", "").trim().replace(" ", "");
			System.out.println(updatednewBalanceleavevaluetxt);

			if(updatednewBalanceleavevaluetxt.contentEquals(updatedvalue))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated Adjust Leave Balance and updated value "+updatednewBalanceleavevaluetxt+" " , ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Adjust Leave Balance and updated value "+updatednewBalanceleavevaluetxt+" " , ExtentColor.GREEN));


			}
			getScreenshot("adjustLeaveBalance");


		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	public void applyLeaveByEmployee()
	{

		try {

			String todayDate=function.cuurrentDatePlusOneExcludingWeeknds();
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paidtimeoffpaidpersonallink, "Paid Sick Off Policy");
			function.clickUsingJavascript(messagetextareabox, "");
			function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(sendforapprovalbutton, "Send For Approval button");
			function.isElementPresent(alertmessagebyeerequesttxt, "Alert message Your time off request has been sent for approval. with cross icon");
			getScreenshot("applyLeaveByEmployee");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void applyLeaveFromEEForERAdmin()
	{

		try {

			String todayDate=function.cuurrentDatePlusSevenDays();
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			Thread.sleep(3000);
			function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(policyforerAdminlink, "Policy For ER Admin");
			function.clickUsingJavascript(messagetextareabox, "");
			function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(sendforapprovalbutton, "Send For Approval button");
			getScreenshot("applyLeaveByEmployee");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void ApproveByReportingManagerorByERAdmin()
	{

		try {
			Thread.sleep(15000);
            
			function.enterDataUsingwait(leaveapproveoptionaltext, "Leave Approved by reporting Manager", "Leave Approved by reporting Manager");
			function.clickUsingJavascript(addacommentbutton, "Add a comment button");
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(15000);
            
			getScreenshot("ApproveByReportingManager");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	@FindBy(xpath = "//li[@class='dropdown active']/a[1]")
	public WebElement switchERarrowLink;
	
	
	@FindBy(xpath = "//a[contains(.,'Switch to Employer Account')]")
	public WebElement switchERaccountLink;
	
	@FindBy(xpath = "//a/span[contains(.,'Time Off')]")
	public WebElement timeofflink;
	
	@FindBy(xpath = "(//a[contains(.,'Time Off')])[1]")
	public WebElement timeoffhoverlink;
	
	@FindBy(xpath = "//a[contains(.,'Employees Time Off')]")
	public WebElement eetimeofflink;
	
	@FindBy(xpath = "(//button[contains(.,'Approve')])[1]")
	public WebElement approveerbutton;
	
	public void leaveApproveByReportingManager()
	{

		try {
			
			function.clickUsingJavascript(switchERarrowLink, "Arrow Link");
			function.clickUsingJavascript(switchERaccountLink, "Switch ER account Link");
			Thread.sleep(10000);
			function.scrollIntoElement(timeoffhoverlink, "Time off hover");
			function.moveToElement(timeoffhoverlink, "Time off hover");
			function.clickUsingJavascript(timeoffhoverlink, "Time off hover");
			Thread.sleep(5000);
			function.scrollIntoElement(eetimeofflink, "");
			function.clickUsingJavascript(eetimeofflink, "Employee Time Off Link");
			
			function.clickUsingJavascript(approveerbutton, "Approve Button");
			Thread.sleep(17000);
			
			function.enterDataUsingwait(leaveapproveoptionaltext, "Leave Approved by reporting Manager", "Leave Approved by reporting Manager");
			function.clickUsingJavascript(confirmupdatedbutton, "confirm button");
			Thread.sleep(17000);
			function.clickUsingJavascript(completedlink, "Completed Link");
			//function.clickUsingJavascript(leaveapprovedlink, "leave approved link");
			
			//function.isElementPresent(leaveapprovebyreportingmanagertxt, "Leave Approved with symbol");
			getScreenshot("ApproveByReportingManager");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	

	public void applyLeaveByEmployeeForEmail()
	{

		try {

			Thread.sleep(9000);
			String todayDate=function.cuurrentDatePlus2ExcludingWeeknds();
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			Thread.sleep(9000);
			function.enterDataUsingwait(fromDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, todayDate, "Today Data "+todayDate+"");
			function.clickUsingwait(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paidtimeoffpaidpersonallink, "Paid Sick Off Policy");
			Thread.sleep(9000);
			function.clickUsingJavascript(messagetextareabox, "");
			function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(sendforapprovalbutton, "Send For Approval button");
			function.isElementPresent(alertmessagebyeerequesttxt, "Alert message Your time off request has been sent for approval. with cross icon");
			getScreenshot("applyLeaveByEmployeeForEmail");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void approverequestbyReportingManagerEmail(String rmEmail)
	{

		try {
			Thread.sleep(60000);
			driver.get("https://www.mailinator.com/v4/public/inboxes.jsp?");
			function.enterDataUsingwait(tofieldtxtbox, rmEmail, "Search for approve employee request");
			function.clickUsingJavascript(gobutton, "GO Button");
			WebElement element=driver.findElement(By.xpath("(//td[contains(@onclick,'"+rmEmail.replace("@mailinator.com", "")+"')][contains(@onclick,'showTheMessage')])[1]"));
			function.clickUsingJavascript(element, "Team Uzio link");
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			function.clickUsingAction(approveemailLink, "Approve Link");
			function.moveToNewWindow();
			getScreenshot("approverequestbyReportingManagerEmail");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	

	public void approverequestviaERAdminEmail(String EREmail)
	{

		try {
			Thread.sleep(60000);
			driver.get("https://www.mailinator.com/v4/public/inboxes.jsp?");
			function.enterDataUsingwait(tofieldtxtbox,EREmail, "Search for approve employee request");
			function.clickUsingJavascript(gobutton, "GO Button");
			Thread.sleep(9000);
			WebElement element=driver.findElement(By.xpath("(//td[contains(@onclick,'"+EREmail.replace("@mailinator.com", "")+"')][contains(@onclick,'showTheMessage')])[1]"));
			function.clickUsingJavascript(element, "Team Uzio link");
			Thread.sleep(9000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			function.moveToElement(approveemailLink, "");
			function.clickUsingAction(approveemailLink, "Approve Link");
			Thread.sleep(9000);
			function.moveToNewWindow();
			getScreenshot("approverequestbyReportingManagerEmail");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void downloadAndVerifyTimeOffReport()
	{


		try {
			Thread.sleep(10000);
			//function.moveToElement(reportsLink, "");
			function.scrollIntoElement(reportsLink, "");
			function.clickUsingwait(reportsLink, "Report Link");
			function.clickUsingJavascript(timeoffReportLink, "Time Reports Link");
			function.clickUsingJavascript(timeoffbalancereportLink, "Time Off Balance Reports Link");

			function.clickUsingJavascript(timeoffpolicyarrowlink, "Time of policy arrow Link");
			function.clickUsingJavascript(timeoffpolicyselectAllcb, "Time of policy Select All checkbox");
			function.clickUsingJavascript(timeoffpolicyarrowlink, "Time of policy arrow Link");
			//function.clickUsingJavascript(selectemployeearrowlink, "Select All employee Arrow link");
			//function.clickUsingwait(selectemployeeSelectAllcb, "Select employee Select All checkbox ");
			//function.clickUsingJavascript(selectemployeearrowlink, "Select All employee Arrow link");
			function.enterDataUsingwait(rangefromtxtbox, "01/01/2024", "entered from date 01/01/2024 ");
			function.enterDataUsingwait(rangetotxtbox, "12/30/2024", "entered from date 12/30/2024 ");
			function.clickUsingJavascript(runreportbutton, "Run Reports");
			Thread.sleep(5000);
			function.isElementPresent(timeoffbalancereportrow, "Time Off Balance report downloaded sucessfully");
			function.clickUsingJavascript(timeoffusedAndScheduledReportLink, "Time Off Used and Scheduled Report");

			function.clickUsingJavascript(timeoffReportLink, "Time Reports Link");
			function.clickUsingJavascript(timeoffpolicyarrowlink, "Time of policy arrow Link");
			function.clickUsingJavascript(timeoffpolicyselectAllcb, "Time of policy Select All checkbox");
			function.clickUsingJavascript(timeoffpolicyarrowlink, "Time of policy arrow Link");
			//function.clickUsingJavascript(selectemployeearrowlink, "Select All employee Arrow link");
			//function.clickUsingwait(selectemployeeSelectAllcb, "Select employee Select All checkbox ");
			function.enterDataUsingwait(rangefromtxtbox, "01/01/2024", "entered from date 01/01/2024 ");
			function.enterDataUsingwait(rangetotxtbox, "12/30/2024", "entered from date 01/01/2024 ");
			function.clickUsingJavascript(runreportbutton, "Run Reports");
			Thread.sleep(5000);
			function.isElementPresent(timeoffusedAndscheduledreportrow, "Time Off Used and Scheduled Report report downloaded sucessfully");
			getScreenshot("downloadAndVerifyTimeOffReport");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void approveleaveByERAdminEmail(String email)
	{

		try {

			driver.get("https://mailtrap.io/inboxes/1092341/messages");
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.enterDataUsingwait(passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(logininbutton, "login button");
			Thread.sleep(7000);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(quickfiltersearchbutton, email, "searched email");
			Thread.sleep(25000);
			
			WebElement eereportinglink=driver.findElement(By.xpath("(//span[contains(text(),'"+email+"')])[1]"));
			function.clickUsingJavascript(eereportinglink, "Email Link for leave approve");
			Thread.sleep(5000);
			WebElement threedotLink=driver.findElement(By.xpath("//button[@title='Delete email']/following-sibling::div/button"));
			function.clickUsingJavascript(threedotLink, "three dot Link");
			
			WebElement htmlviewlink=driver.findElement(By.xpath("//a[contains(@class,'email_responsive')]"));
			function.clickUsingJavascript(htmlviewlink, "HTML View Link");
			 function.moveToNewWindow();
			Thread.sleep(17000);
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			function.clickUsingJavascript(approveEEbutton, "click on Approve button");
			Thread.sleep(7000);
            function.moveToNewWindow();
       

		} catch (Exception e) {
			e.printStackTrace();
		}



	}
	public void mailTrapForEELeaveEmail()
	{

		try {

			driver.get("https://mailtrap.io/inboxes/1092341/messages");
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.enterDataUsingwait(passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(logininbutton, "login button");
			Thread.sleep(7000);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(quickfiltersearchbutton, "aikenemp987uat@mailinator.com", "searched email");
			Thread.sleep(25000);
			
			WebElement eereportinglink=driver.findElement(By.xpath("(//span[contains(text(),'aikenemp987uat@mailinator.com')])[1]"));
			function.clickUsingJavascript(eereportinglink, "Email Link for leave approve");
			Thread.sleep(5000);
			WebElement threedotLink=driver.findElement(By.xpath("//button[@title='Delete email']/following-sibling::div/button"));
			function.clickUsingJavascript(threedotLink, "three dot Link");
			
			WebElement htmlviewlink=driver.findElement(By.xpath("//a[contains(@class,'email_responsive')]"));
			function.clickUsingJavascript(htmlviewlink, "HTML View Link");
			 function.moveToNewWindow();
			Thread.sleep(17000);
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			function.clickUsingJavascript(approveEEbutton, "click on Approve button");
			Thread.sleep(7000);
            function.moveToNewWindow();
       

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void applyLeaveforperf1()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=200;i<250;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void applyLeaveforperf2()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=260;i<310;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	public void applyLeaveforperf3()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=320;i<370;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void applyLeaveforperf4()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=360;i<410;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	

	public void applyLeaveforperf5()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=410;i<460;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	

	public void applyLeaveforperf6()
	{

		try {
			String todayDate=function.cuurrentDateExcludingWeeknds();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			//function.clickUsingJavascript(adamBarLink, "Adam Bar Employee Link");
			for(int i=460;i<500;i++)
			{
			WebElement arrowlink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingJavascript(arrowlink, "");
			WebElement txtbox=driver.findElement(By.xpath("//input[@id='searchForFocus']"));
			String name="first"+String.valueOf(i);
			function.enterDataAndPressEnterkey(txtbox, name, "");
			WebElement eelink=driver.findElement(By.xpath("//a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, "");
			function.clickUsingJavascript(HRFunctionLink, "HR Function Link");
			function.clickUsingJavascript(requestTimeOffbutton, "Reuest Time Off");
			function.enterDataUsingwait(fromDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.enterDataUsingwait(toDatetxtbox, "04/26/2023", "Today Data "+todayDate+"");
			function.clickUsingJavascript(timeofftypearrowLink, "Time Off arrow Link");
			function.clickUsingwait(paiddayslink, "Paid Sick Off Policy");
			//function.enterDataUsingwait(messagetextareabox, "Paid Leave For Today "+todayDate+"", "Paid Leave For Today "+todayDate+"");
			function.clickUsingJavascript(submitbutton, "Submit button");
			WebElement ele=driver.findElement(By.xpath("//a[@ng-click='backToListing()']"));
			function.clickUsingJavascript(ele, "");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

}
