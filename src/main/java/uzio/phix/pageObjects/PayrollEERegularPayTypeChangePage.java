package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollEERegularPayTypeChangePage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "(//li/a/span[contains(.,'Job')])[2]")
	public WebElement jobsideMenuLink;
	
	@FindBy(xpath = "//button[contains(.,'Edit Employee')]")
	public WebElement EditPencilIconLink;
	
	@FindBy(xpath = "//button[contains(.,'Edit Compensation Details')]")
	public WebElement editcompensationdetails;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesPopupbtn;
	
	@FindBy(xpath = "//span[@id='payType-button']/span[1]")
	public WebElement paytypeddarrowLink;
	
	@FindBy(xpath = "//ul[@id='payType-menu'][@aria-hidden='false']/li[contains(.,'Hourly')]")
	public WebElement ddhourlyValue;
	
	@FindBy(xpath = "//input[@name='employee.noOfHours']")
	public WebElement workinghrperweektxtbox;
	
	@FindBy(xpath = "//input[@name='employee.paymentDetail.hourlyRate_1']")
	public WebElement hourlypayratetxtbox;
	
	@FindBy(xpath = "//span[contains(.,'Update')]")
	public WebElement updatebtn;
	
	@FindBy(xpath = "(//span[contains(text(),'Update')])[2]")
	public WebElement updatenewbutton;
	
	@FindBy(xpath = "//input[@name='effectiveDate_0']")
	public WebElement hourlyRateDatepickertxtbox;
	
	@FindBy(xpath = "(//input[@name='effectiveDate'])[2]")
	public WebElement effectivedatenew;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelbtn;
	
	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//div[label[contains(.,'Pay Frequency')]]//span[2]")
	public WebElement payFrequencyarrowLink;
	
	@FindBy(xpath = "(//ul[@id='payFrequency-menu']/li[starts-with(.,'Weekly')])[2]")
	public WebElement weeklyPayFrequency;
	
	
	@FindBy(xpath = "//a[span[contains(text(),'Payroll')]]")
	public WebElement payrollMenuLink;
	
	@FindBy(xpath = "//a[contains(.,'Payroll Dashboard')]")
	public WebElement payrolldashboardLink;
	
	@FindBy(xpath = "//a/span[contains(text(),'Payroll')]")
	WebElement payrollmainMenuLink;
	
	ApplicationCommonFunction function =new ApplicationCommonFunction();

	public void payrollDashboard() throws InterruptedException {
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollmainMenuLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(payrolldashboardLink, "Payroll Dashboard menu link");
		Thread.sleep(3000);
	}
	
	public boolean modifyRegularHourlyPayType(String userName) {
		
		boolean flag=false;
		try {
			Thread.sleep(37000);
			payrollDashboard();
			Thread.sleep(37000);
			String upcomingpayrolltext=upcomingPayrollDate.getText();
			String data[]=upcomingpayrolltext.split("to");
			String startPayrollDate=data[0];
			System.out.println("Start Payroll Date ==> "+startPayrollDate);
			function.clickUsingJavascript(eemainMenuLink,"Employees Main Menu Link");
			Thread.sleep(5000);
			WebElement eenameLink=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(eenameLink, "");
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
			Thread.sleep(5000);
			
			function.clickUsingJavascript(jobsideMenuLink,"Job side Menu link");
			Thread.sleep(7000);
			function.clickUsingJavascript(editcompensationdetails,"Edit Pencil Icon");
			Thread.sleep(15000);
 
			function.scrollIntoElement(paytypeddarrowLink, "Pay Type dropdown ");
			function.clickUsingwait(paytypeddarrowLink,"Pay Type dropdown ");
			Thread.sleep(17000);
			function.moveToElement(ddhourlyValue, "");
			function.clickUsingJavascript(ddhourlyValue,"Hourly Value from Pay Type Drop down");
			Thread.sleep(10000);
			function.enterData(workinghrperweektxtbox, "40","Working Hours per Week ");
			function.enterData(hourlypayratetxtbox, "100","Hourly Pay Rate");
			function.clickUsingwait(updatenewbutton,"Update button");
			Thread.sleep(7000);
			function.enterDataUsingwait(effectivedatenew,startPayrollDate.trim(),"Pay Type ");
			function.clickUsingwait(savebtn,"Save Button");

			Thread.sleep(15000);
			//WebElement elemeneteditbutton=driver.findElement(By.xpath("//button[contains(.,'Edit Employee')]"));
			function.clickUsingJavascript(editcompensationdetails,"Edit Pencil Icon");
			Thread.sleep(7000);
			//function.clickUsingwait(yesPopupbtn,"Yes button For Popup");
			Thread.sleep(3000);
			function.scrollIntoElement(paytypeddarrowLink, "Pay Type dropdown ");
			function.clickUsingwait(paytypeddarrowLink,"Pay Type dropdown ");
			function.moveToElement(ddhourlyValue, "");
			function.clickUsingJavascript(ddhourlyValue,"Hourly Value from Pay Type Drop down");
			String secondDate=function.changedDateForBiWeekly(startPayrollDate);
			Thread.sleep(10000);
			function.enterData(workinghrperweektxtbox, "40","Working Hours per Week ");
			function.enterData(hourlypayratetxtbox, "200","Hourly Pay Rate");
			function.clickUsingwait(updatenewbutton,"Update button");
			Thread.sleep(3000);
			function.enterDataUsingwait(effectivedatenew, secondDate,"Pay Type");
			function.clickUsingwait(savebtn,"Save Button");

			
			Thread.sleep(15000);
			function.clickUsingJavascript(editcompensationdetails,"Edit Pencil Icon");
			Thread.sleep(7000);
			//function.clickUsingwait(yesPopupbtn,"Yes button For Popup");
			Thread.sleep(3000);
			function.scrollIntoElement(paytypeddarrowLink, "Pay Type dropdown ");
			function.clickUsingwait(paytypeddarrowLink,"Pay Type dropdown ");
			function.moveToElement(ddhourlyValue, "");
			function.clickUsingJavascript(ddhourlyValue,"Hourly Value from Pay Type Drop down");
			Thread.sleep(10000);
			function.enterData(workinghrperweektxtbox, "40","Working Hours per Week ");
			function.enterData(hourlypayratetxtbox, "300","Hourly Pay Rate");
			String thirdDate=function.changedDateForBiWeekly(secondDate);

			function.clickUsingwait(updatenewbutton,"Update button");
			Thread.sleep(3000);
			function.enterDataUsingwait(effectivedatenew, thirdDate,"Pay Type");
			function.clickUsingwait(savebtn,"Save Button");
			Thread.sleep(10000);
			flag=true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	} 	
	
	




	
	
}
