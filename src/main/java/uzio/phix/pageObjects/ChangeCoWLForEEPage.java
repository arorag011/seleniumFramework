package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ChangeCoWLForEEPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
    @FindBy(xpath = "//a[starts-with(.,'Job')]")
    public WebElement jobsLink;
    
	@FindBy(xpath = "//button[@title='Edit Employee']")
	public WebElement editeeLink;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//select[@id='workLocation']/following-sibling::span/span[1]")
	public WebElement wlrrowLink;
	
	
	@FindBy(xpath = "//li[contains(.,'Denver')]")
	public WebElement deneverStateLink;
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
    public WebElement updatebutton;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;
	
	
	@FindBy(xpath = "//button[contains(.,'Resume Regular Payroll')]")
	public WebElement resumeregularpayrollbutton;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startregularpayrollbutton;
	
	@FindBy(xpath = "//a[contains(.,'Cancel')]")
	public WebElement cancelbutton;
	
	@FindBy(xpath = "(//label[@id='selectAllHeader'])[3]")
	public WebElement selectAllHeadercb;
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	
	public void clickOnEmployeesMenu()
	{
		function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu");
	}
	
	
	
	public void cancelPayroll()
	{
		
		
		try {
			
			function.clickUsingJavascript(payrollMainMenuLink, "Payroll Link");
			function.clickUsingJavascript(resumeregularpayrollbutton, "Resume Regular payroll");
			function.clickUsingJavascript(cancelbutton, "cancel button");
			function.clickUsingJavascript(yesbutton, "Yes button");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void PayrollAndStartRegularPayroll()
	{
		
		
		try {
			function.scrollIntoElement(payrollMainMenuLink, "");
			function.clickUsingJavascript(payrollMainMenuLink, "Payroll Link");
			function.clickUsingJavascript(startregularpayrollbutton, "Start Regular payroll");
			

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void modifyEmployee6RegularPayType()
	{
		
		try {
			Actions action=new Actions(driver);
			 WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[6]/td[5]//input"));
	         element.click();
	         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
	         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
	         element.sendKeys("500");
	         action.click(element).sendKeys(Keys.TAB).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully entered data 500 for Regular Pay type", ExtentColor.GREEN));

			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Enter Regular PayType Data For Employee ", ExtentColor.RED));

			e.printStackTrace();
			
		}
		
	}
	
	
	
	public void validateFirstIterationOPTTaxForERAndEE()
	{
		
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void validateSecondIterationOPTTaxForERAndEE()
	{
		
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void modifyseconditerationEmployee6RegularPayType()
	{
		
		try {
			Actions action=new Actions(driver);
			 WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[6]/td[5]//input"));
	         element.click();
	         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
	         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
	         element.sendKeys("200");
	         action.click(element).sendKeys(Keys.TAB).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully entered data 200 for Regular Pay type", ExtentColor.GREEN));

			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Enter Regular PayType Data For Employee ", ExtentColor.RED));

			e.printStackTrace();
			
		}
		
	}
	
	public void selectEmployeeCheckbox(String empName)
	{
		try {
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//tbody/tr[td[contains(text(),'"+empName.split(" ")[0].toString()+"')]]/td/div[@class='checkbox']/label)[2]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on checkbox for "+empName+" ", ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To clicked on checkbox for "+empName+" ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	
	public void deslectAllHeaderCheckbox()
	{
		try {
			Thread.sleep(3000);
			function.clickUsingJavascript(selectAllHeadercb, "SelectAll header checkbox");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void changeWLForEE6(String Environment)
	{
		
		try {
			String ee6=Reusables.DevPropReader("EEUSERNAME_EIGHT", Environment);
		    driver.findElement(By.xpath("//a[contains(.,'"+ee6.split(" ")[0]+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully click on "+ee6+" Link ", ExtentColor.GREEN));
			function.clickUsingJavascript(jobsLink, "Job Link");
			function.clickUsingJavascript(editeeLink, "Edit Employee Link");
			function.clickUsingJavascript(yesbutton, "yes button");
			function.scrollIntoElement(wlrrowLink, "");
			function.clickUsingJavascript(wlrrowLink, "worklocation arrow Link");
			function.clickUsingwait(deneverStateLink, "Denver state Link");
			function.clickUsingJavascript(updatebutton, "Update button");
			function.clickUsingJavascript(savebutton, "Save button");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
