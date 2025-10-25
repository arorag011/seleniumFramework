package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class TerminateEEPage extends BaseTestClass {
	
	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//div[@class='action-menu open']//button[contains(.,'Terminate Employee')]")
    public WebElement terminateEELink;
	
	@FindBy(xpath = "//label[@for='terminate_type_1']")
	public WebElement retirementradioBtn;
	
	@FindBy(id="terminationDate")
	public WebElement terminateDate;
	
	@FindBy(xpath = "//label[@for='terminate_yes']")
	public WebElement terminateYesBtn;
	
	@FindBy(xpath = "//a[contains(.,'Terminate')]")
	public WebElement terminateEEBtn;
	
	@FindBy(xpath = "//tr[td/strong[contains(.,'Total Employees')]]/td[contains(.,'5')]")
	public WebElement terminateEECounttext;
	
	@FindBy(xpath = "//tr[td/strong[contains(.,'Total Employees')]]/td[contains(.,'6')]")
	public WebElement terminatesixEECounttext;
	@FindBy(xpath = "(//tr[td//strong[contains(.,'Separation')]])[2]//td[contains(.,'1')]")
	public WebElement terminateseprationEECounttext;
	
	@FindBy(xpath = "//tr[td/strong[contains(.,'Total Employees')]]/td[contains(.,'5')]")
	public WebElement terminateEEMNCounttext;
	
	@FindBy(xpath = "//tr[td/strong[contains(.,'Total Employees')]]/td[contains(.,'12')]")
	public WebElement terminateEECountPAtext;
	
	@FindBy(xpath = "//button[contains(.,'ll do later')]")
	public WebElement noiwilldoitlaterbutton;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	public void verifyEECount()
	{
		 try {
			 Thread.sleep(7000);
			function.isElementPresent(terminateEECounttext, "For Terminated Employee ");
			function.isElementPresent(terminateseprationEECounttext, "For Sepration Employee ");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void verifyEECountVA()
	{
		 try {
			 Thread.sleep(7000);
			function.isElementPresent(terminatesixEECounttext, "For Terminated Employee ");
			function.isElementPresent(terminateseprationEECounttext, "For Sepration Employee ");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void verifyEECountPA()
	{
	
	 function.isElementPresent(terminateEECountPAtext, "For Terminated Employee ");
		
	}
	public void verifyEECountMN()
	{
	
	 function.isElementPresent(terminateEEMNCounttext, "For Terminated Employee ");
		
	}

	public boolean verifyTerminateEEName(String empName)
	{
		boolean flag=false;
		try {
			int count=driver.findElements(By.xpath("//tr[td/a[contains(.,'"+empName.split(" ")[0]+"')]]")).size();
			if(count==0)
			{
				flag=true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	public String getPayrollDate()
	{
		
		String upcomingpayrolltext = null;
		try {
			upcomingpayrolltext = upcomingPayrollDate.getText();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return upcomingpayrolltext;
		
	}
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	public void clickOnTerminateButton()
	{
		try {
			function.clickUsingwait(terminateEEBtn, "Terminate Employee button");
			Thread.sleep(7000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	

	
	public void clickOnNoWillDoItLater()
	{
		try {
			function.clickUsingwait(noiwilldoitlaterbutton, "No i'will do it later button");
			Thread.sleep(7000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	public void clickOnEmployeesMenu()
	{
		function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu");
	}
	
	
	public void clickOnThreeDotActions(String userName)
	{
		try {
			ApplicationCommonFunction.waitForElement(7);
			driver.findElement(By.xpath("//tr[td[contains(.,'"+userName.split(" ")[0]+"')]]//button[@class='hc-three-dots']")).click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void clickOnTerminate()
	{
		
		try {
			ApplicationCommonFunction.waitForElement(7);
			function.clickUsingwait(terminateEELink, "Terminate Employee Link");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnTerminateReasonRetirement()
	{
		
		function.clickUsingwait(retirementradioBtn, "Retirement Radio button");
	}
	
	
	public String fetchTerminateDate(String date)
	{
	  String updateddate=function.changedDate2DayBack(date);
	  return updateddate;
		
	}
	public void enterTerminateDate()
	{
		String todaydate=ApplicationCommonFunction.getCurrentSystemDate();
		function.enterDataUsingwait(terminateDate, todaydate, "Entered Terminate Date");
	}
	
	public void clickonYesButton()
	{
		
		function.clickUsingwait(terminateYesBtn, "Yes Radio button");
		
	}
	
	
	
}
