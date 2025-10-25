package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class APITimeOffPage extends BaseTestClass {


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

	@FindBy(xpath = "(//div/p/a[contains(text(),'Approve')])[1]")
	public WebElement approveemailLink;


	@FindBy(xpath = "//a[span[contains(.,'Reports')]]")
	public WebElement reportsLink;

	@FindBy(xpath = "//button[contains(.,'Accept')]")
	public WebElement acceptbutton;

	@FindBy(xpath = "//h4[contains(.,'Time Off and Time Tracking Reports')]")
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
	
	@FindBy(xpath = "//textarea")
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
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();


	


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
			function.isElementPresent(alertmessagebyeerequesttxt, "Alert message Your time off request has been sent for approval. with cross icon");
			getScreenshot("applyLeaveByEmployee");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void LeaveDenyByER(String eeName,String firstdate)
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
			WebElement denyLink=driver.findElement(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button/following-sibling::ul/li/button[contains(text(),'Deny')]"));
			function.clickUsingJavascript(denyLink, "Deny Link");
			function.clickUsingJavascript(confirmbutton, "Confirm Button");
			Thread.sleep(15000);
            
			getScreenshot("ApproveByReportingManager");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	@FindBy(xpath = "//button[contains(text(),'Time Off History')]")
	public WebElement timeoffhistoryLink;
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;
	
	
	public void LeaveCancelByEE(String firstdate)
	{

		try {
			Thread.sleep(15000);
            
			function.clickUsingJavascript(timeoffhistoryLink, "Time Off History Link");
			String date=firstdate+" to "+firstdate;

			A:while(true)
			{
				List<WebElement> threedotLinklist=driver.findElements(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button"));

			if(threedotLinklist.size()>0)
			{
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button"));
			
			function.clickUsingJavascript(threedotLink, "Three dot Link");
			break A;
			}
			
			else
			{
				WebElement elementnext=driver.findElement(By.xpath("(//li/a[contains(text(),'Next')])[1]"));
				function.clickUsingJavascript(elementnext, "Next Link");
				
				
				
			}
			}
			
			WebElement cancelLink=driver.findElement(By.xpath("//tr[td/div[contains(text(),'"+date+"')]][td[contains(text(),'Requested')]]/td/div/button/following-sibling::ul/li/button[contains(text(),'Cancel')]"));
			function.clickUsingJavascript(cancelLink, "Cancel Link");
			function.clickUsingJavascript(yesbutton, "Yes Button");
			Thread.sleep(15000);
			getScreenshot("ApproveByReportingManager");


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
	
	
}
