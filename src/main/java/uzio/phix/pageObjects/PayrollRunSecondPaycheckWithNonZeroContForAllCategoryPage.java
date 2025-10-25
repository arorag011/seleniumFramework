package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollRunSecondPaycheckWithNonZeroContForAllCategoryPage extends BaseTestClass {
	
	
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
	
	@FindBy(xpath = "(//a[contains(text(),'Edit Deduction')])[2]")
	public WebElement editdeductionLink;

	@FindBy(xpath = "(//a[contains(text(),'Edit Contribution')])[2]")
	public WebElement editcontributionLink;

	@FindBy(xpath = "(//a[contains(text(),'Cancel')])[1]")
	public WebElement cancelLink;
	
	@FindBy(xpath = "//a[contains(.,'Save')]")
	public WebElement savebutton;

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	public void clickOnStartRegularPayroll()
	{
		function.clickUsingwait(startRegularPayrollBtn, "StartRegularPayroll");
	}
	
	
	
	public void modifyContributionAndDeduction()
	{
		
		try {
			
			function.clickUsingJavascript(editdeductionLink, "Edit Deduction Link");
			Thread.sleep(15000);
			List<WebElement> deductiononetimeamount=driver.findElements(By.xpath("//input[contains(@name,'oneTimeDedAmount')]"));
			
			for(int i=0;i<deductiononetimeamount.size();i++)
			{
				
				function.enterDataUsingwait(deductiononetimeamount.get(i), "10", "One Time Deduction Amount ");
				
			}
			
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(editcontributionLink, "Edit contribution Link");

			Thread.sleep(7000);
			List<WebElement> contributiononetimeamount=driver.findElements(By.xpath("//input[contains(@name,'oneTimeContrAmount')]"));
			
			for(int i=0;i<contributiononetimeamount.size();i++)
			{
				
				function.enterDataUsingwait(contributiononetimeamount.get(i), "10", "One Time contribution  Amount ");
				
			}
			function.clickUsingJavascript(savebutton, "Save button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	

	
}
