package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class EditRegularEarningPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//a[contains(.,'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollTabForEElink;
	
	@FindBy(xpath = "//a[span[contains(.,'Payment Method')]]")
	public WebElement paymentMethodSidemnuLink;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelBtn;
	
	@FindBy(xpath = "//a[span[contains(.,'Job')]]")
	public WebElement jobLink;
	
	@FindBy(xpath = "//button[@title='Edit Employee']")
	public WebElement editeeBtn;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesButton;
	
	@FindBy(xpath = "//select[@id='workLocation']/following-sibling::span/span[1]")
	public WebElement wlarrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(text(),'Headquarters')]")
	public WebElement headquarterLink;
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebtn;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;
	
	@FindBy(xpath = "//a[span[contains(.,'Job')]]")
	public WebElement joblink;
	
	@FindBy(xpath = "//button[@title='Edit Employee']")
	public WebElement editeeLink;
	
	@FindBy(name="employee.annualSalary_1")
	public WebElement employeehourlyrate_txtbox;
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	
	public void clickOnEmployeesMenu()
	{
		function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu");
	}
	
	public void editRegularWageByChangingWageSalary(String empName,int i)
	{
		
		try {
			driver.findElement(By.xpath("//a[contains(.,'"+empName+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully click on "+empName+" Link ", ExtentColor.GREEN));

			function.clickUsingJavascript(joblink, "Job Link");
			function.clickUsingJavascript(editeeLink, "Edit Job Icon");
			function.clickUsingJavascript(yesButton, "Yes button");
            function.clickUsingwait(employeehourlyrate_txtbox, "");
			function.enterDataUsingwait(employeehourlyrate_txtbox, "7000", "Hourly Rate");
            function.clickUsingJavascript(updatebtn, "Update button");
            Thread.sleep(3000);
			function.clickUsingJavascript(savebtn, "Save button");
			Thread.sleep(9000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
}
