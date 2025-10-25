package uzio.phix.pageObjects;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class EditOneTimeDeductionPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(name="oneTimeDedAmount4")
	public WebElement onetimedeductiontxtbox;
	
	@FindBy(xpath = "//a[contains(.,'Save')]")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//i[@class='fa fa-exclamation-triangle green offsetT2']")
	public WebElement triangleIcon;
	
	@FindBy(xpath = "//input[@name='amount3'][@disabled='disabled']")
	public WebElement garnishmentAmountdisable_txtbox;
	
	@FindBy(xpath = "//input[@name='oneTimeDedAmount3'][@disabled='disabled']")
	public WebElement garnishmentonetimedeductiondisable_txtbox;
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public void editOneTimeDeductionAndVerify()
	{
		try {
			Thread.sleep(3000);
			function.scrollIntoElement(driver.findElement(By.xpath("(//div/span[contains(.,'Ded')][contains(@ng-click,'editDeduction')])[1]")), "");
			WebElement element=driver.findElement(By.xpath("(//div/span[contains(.,'Ded')][contains(@ng-click,'editDeduction')])[1]"));
			function.clickUsingJavascript(element, "Edit deduction");
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on Edit deduction for Adam EE", ExtentColor.GREEN));

			Thread.sleep(3000);
			function.enterDataUsingwait(onetimedeductiontxtbox, "11", "One time deduction");
			Thread.sleep(3000);
			function.clickUsingJavascript(saveBtn, "Save button");
			Thread.sleep(5000);
			WebElement element_editdeduction=driver.findElement(By.xpath("(//div/span[contains(.,'Ded')][contains(@ng-click,'editDeduction')])[1]"));
			function.clickUsingJavascript(element_editdeduction, "Edit deduction");
			String value=onetimedeductiontxtbox.getAttribute("value");
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully fetched one time deduction Amount "+value+"", ExtentColor.GREEN));

			if(value.equals("11.00"))
			{
				Assert.assertTrue(true);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully verified one time deduction Amount "+value+"", ExtentColor.GREEN));

			}
			else
			{
				Assert.assertTrue(false);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Unable to verified one time deduction Amount "+value+"", ExtentColor.RED));

			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	
	public void verifyGarnishment()
	{
		
		try {
			
			function.isElementPresent(garnishmentAmountdisable_txtbox, "For Garnishment Amount disable textbox ");
			function.isElementPresent(garnishmentonetimedeductiondisable_txtbox, "For Garnishment One Time Deduction Amount disable text box");
			function.clickUsingJavascript(saveBtn, "Save button");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	public void verifyOneTimeDeduction(String userName)
	{
		
		try {
			
			driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on user name  "+userName, ExtentColor.GREEN));

			boolean flag=function.isElementPresent(triangleIcon, "Triangle Icon After One time Deduction Save");
			Assert.assertTrue(flag);
			
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully verified Triangle Icon After One time Deduction Save "+flag, ExtentColor.GREEN));

			
			
			
			
		} catch (Exception e) {
			childTest.log(Status.PASS, MarkupHelper.createLabel("Unable to verified Triangle Icon After One time Deduction Save ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	



}
