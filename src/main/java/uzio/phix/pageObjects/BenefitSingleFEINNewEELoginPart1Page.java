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

public class BenefitSingleFEINNewEELoginPart1Page extends BaseTestClass {
	
	
	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//td/a[contains(@href,'employee')]")
	public WebElement alleeListLink;
	
	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement logoutarrowLink;
	
	@FindAll({
				@FindBy(xpath = "//button[contains(.,'Log Out')]"),
				@FindBy(xpath = "//a[contains(.,'Log Out')]")
			})
	public WebElement logoutLink;
	
	
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

	
	public void checkimpersonatedERPage()
	{
		
		try {
			
			int size=driver.findElements(By.xpath("//td/a[contains(@href,'employee')]")).size();
			if(size==10)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Impersonated Employer login and have total "+size+" employee ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Impersonate Employer login and have total "+size+" employee", ExtentColor.GREEN));
	
			}
			
		} catch (Exception e) {
          e.printStackTrace();
		}
		
		
	}
	
	
	public void clickSkipTour()
	{
		try {
			
			int size=driver.findElements(By.xpath("//button[contains(.,'Skip the tour')]")).size();
			if(size>0)
			{
				
				driver.findElement(By.xpath("//button[contains(.,'Skip the tour')]")).click();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void logoutEmployee()
	{
		try {
			function.clickUsingJavascript(logoutarrowLink, "Logout Arrow");
			
			function.clickUsingJavascript(logoutLink, "Logout Link");
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void checkemployeePageimpersonatedbyER(String eename,String erCompanyName)
	{
		
		try {
			  Thread.sleep(15000);
			String employeename="uzio "+eename;
			WebElement employeeDetails=driver.findElement(By.xpath("//div[contains(@class,'alert')][contains(.,'You are acting as')][contains(.,'"+employeename+"')]"));
			function.isElementPresent(employeeDetails, "Employee Home Page ");
			
		} catch (Exception e) {
		e.printStackTrace();
		}
		
		
	}
	
	public void checkemployeePage(String eename,String erCompanyName)
	{
		
		try {
			String employeename="uzio "+eename;
			WebElement employeeDetails=driver.findElement(By.xpath("//span[contains(.,'Welcome')][contains(.,'"+employeename+"')]"));
			function.isElementPresent(employeeDetails, "Employee Home Page ");
			
		} catch (Exception e) {
		e.printStackTrace();
		}
		
		
	}
	
}
