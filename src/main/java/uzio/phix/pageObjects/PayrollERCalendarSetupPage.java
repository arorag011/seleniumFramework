package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class PayrollERCalendarSetupPage extends BaseTestClass {

	

	
	@FindBy(xpath = "//a[@ng-click='goToPayrollCalendar()']")
	public WebElement payrollCalendarLink;
	
	@FindBy(xpath = "//button[contains(.,'Add Payroll Calendar')]")
	public WebElement addPayrollCalendarbtn;
	
	@FindBy(xpath = "//select[@name='year']/following-sibling::span/span[1]")
	public WebElement yeararrowdd;
	
	@FindBy(xpath = "//select[@name='payPeriodTypeName']/following-sibling::span/span[1]")
	public WebElement payPeriodarrowdd;
	
	@FindAll({
	@FindBy(xpath = "//select[@name='dayOfWeek']/following-sibling::span/span[1]"),
	@FindBy(xpath = "//select[@name='dateOfMonthFirst']/following-sibling::span/span[1]"),
	
	})
	public WebElement dayofWeekarrowdd;
	
	@FindBy(xpath = "//select[@name='firstPayDate']/following-sibling::span/span[1]")
	public WebElement firstPayDatearrowdd;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;
	
	@FindBy(name="firstPeriodEndDate")
	public WebElement firstpayPeriodEndDatetxtbox;
	
	@FindBy(xpath = "//button[contains(.,'Generate Calendar')]")
	public WebElement generateCalendarbtn;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yespopupBtn;
	
	@FindBy(xpath = "//a[contains(.,'Back')]")
	public WebElement backBtn;
	
	@FindBy(xpath = "//button[contains(.,'Ok Got It')]")
	public WebElement okgotitbtn;
	
	@FindBy(xpath = "//select[@name='payPeriodTypeName']/following-sibling::span/span[1]")
	public WebElement payperiodtypearrowlink;
	
	@FindBy(xpath = "//select[@name='dayOfWeek']/following-sibling::span/span[1]")
	public WebElement dayofweekarrowlink;
	
	@FindBy(xpath = "//select[@name='firstPayDate']/following-sibling::span/span[1]")
	public WebElement firstpaydatearrowlink;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void navigateTopayrollCalendarLink() {
		
		try {
			Thread.sleep(5000);
			function.clickUsingJavascript(payrollCalendarLink, "");
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}
	
	public void clickonTaddPayrollCalendarButton() {
		
		try {
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addPayrollCalendarbtn));
			Thread.sleep(5000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(addPayrollCalendarbtn, "");
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
     public void clickonBackButton() {
		
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(backBtn));
		function.clickUsingJavascript(backBtn, "Back button");

	}
	
	
    public void clickongenerateCalendarButton() {
		
    	
		try {
			
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(generateCalendarbtn));
			function.clickUsingJavascript(generateCalendarbtn, "");
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}
	
    public void clickOnsaveButton() {
		
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(savebtn));
		function.clickUsingJavascript(savebtn, "");

	}
	
	
	public void payrollCalendarSetup(int index)
	{
		
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "PayrollCalendar");
			Thread.sleep(5000);
			clickonTaddPayrollCalendarButton();
			Thread.sleep(7000);
			yeararrowdd.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li/div[contains(text(),'"+map.get("Year").get(index)+"')][not(contains(text(),'/'))]")).click();
			payPeriodarrowdd.click();
			driver.findElement(By.xpath("//li/div[starts-with(text(),'"+map.get("PayPeriod").get(index)+"')]")).click();
			Thread.sleep(5000);
			dayofWeekarrowdd.click();
			driver.findElement(By.xpath("//li/div[starts-with(text(),'"+map.get("DayofWeek").get(index)+"')]")).click();
			Thread.sleep(5000);
			firstPayDatearrowdd.click();
			Thread.sleep(9000);
			WebElement element=driver.findElement(By.xpath("//li/div[starts-with(text(),'"+map.get("FirstPayDate").get(index)+"')]"));
			function.scrollIntoElement(element, "");
			element.click();
			Thread.sleep(5000);
			//firstpayPeriodEndDatetxtbox.clear();
			firstpayPeriodEndDatetxtbox.click();
			firstpayPeriodEndDatetxtbox.sendKeys(map.get("FirstPayPeriodEndDate").get(index).toString());
			clickongenerateCalendarButton();
			Thread.sleep(5000);
			okgotitbtn.click();
			Thread.sleep(5000);
			clickOnsaveButton();
			Thread.sleep(1000);
			//yespopupBtn.click();
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public void payrollmultiCalendarSetup(int index)
	{
		
		try {
			Actions ac=new Actions(driver);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", "PayrollCalendar");
			Thread.sleep(9000);
			clickonTaddPayrollCalendarButton();
			Thread.sleep(7000);
			function.clickUsingJavascript(yeararrowdd, "");
			Thread.sleep(5000);
			WebElement yearee=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("Year").get(index)+"')][not(contains(text(),'/'))]"));
			ac.moveToElement(yearee).click(yearee).build().perform();
			Thread.sleep(5000);
			function.clickUsingJavascript(payperiodtypearrowlink, "");
			Thread.sleep(7000);
			WebElement payperiodee=driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("PayPeriod").get(index)+"')]"));
			
			ac.moveToElement(payperiodee).click(payperiodee).build().perform();
			function.clickUsingJavascript(dayofweekarrowlink, "");
			WebElement dayofweekee=driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("DayofWeek").get(index)+"')]"));
			ac.moveToElement(dayofweekee).click(dayofweekee).build().perform();
			function.clickUsingJavascript(firstpaydatearrowlink, "");
			WebElement firstpaydate=driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("FirstPayDate").get(index)+"')]"));
			function.clickUsingwait(firstpaydate, "");
			
			firstpayPeriodEndDatetxtbox.clear();
			firstpayPeriodEndDatetxtbox.sendKeys(map.get("FirstPayPeriodEndDate").get(index).toString());
			clickongenerateCalendarButton();
			Thread.sleep(5000);
			okgotitbtn.click();
			Thread.sleep(5000);
			clickOnsaveButton();
			//Thread.sleep(1000);
			//yespopupBtn.click();
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	public void payrollCalendarTimeOffSetup(int index)
	{
		
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "PayrollCalendar");
			Thread.sleep(5000);
			clickonTaddPayrollCalendarButton();
			Thread.sleep(7000);
			yeararrowdd.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li[@class='ui-menu-item'][contains(text(),'"+map.get("Year").get(index)+"')][not(contains(text(),'/'))]")).click();
			payPeriodarrowdd.click();
			driver.findElement(By.xpath("//li[starts-with(text(),'"+map.get("PayPeriod").get(index)+"')]")).click();
			Thread.sleep(5000);
			dayofWeekarrowdd.click();
			driver.findElement(By.xpath("//li[starts-with(text(),'"+map.get("DayofWeek").get(index)+"')]")).click();
			Thread.sleep(5000);
			firstPayDatearrowdd.click();
			WebElement element=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'Select')]/following-sibling::li[1]"));
			String date=element.getText();
			String FirstPayPeriodEndDate= function.oneDayBackAnyDate(date);
			element.click();
			//driver.findElement(By.xpath("//li[starts-with(text(),'"+map.get("FirstPayDate").get(index)+"')]")).click();
			firstpayPeriodEndDatetxtbox.clear();
			firstpayPeriodEndDatetxtbox.click();
			firstpayPeriodEndDatetxtbox.sendKeys(FirstPayPeriodEndDate);
			clickongenerateCalendarButton();
			okgotitbtn.click();
			Thread.sleep(3000);
			clickOnsaveButton();
			//Thread.sleep(1000);
			//yespopupBtn.click();
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public void payrollCalendarSetupwithAll(int index)
	{
		
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "PayrollCalendarAllType");
			Thread.sleep(5000);
			clickonTaddPayrollCalendarButton();
			Thread.sleep(7000);
			yeararrowdd.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//li/div[contains(text(),'"+map.get("Year").get(index)+"')][not(contains(text(),'/'))]")).click();
			payPeriodarrowdd.click();
			driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("PayPeriod").get(index)+"')]")).click();
			Thread.sleep(5000);
			dayofWeekarrowdd.click();
			driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("DayofWeek").get(index)+"')]")).click();
			Thread.sleep(5000);
			firstPayDatearrowdd.click();
			driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("FirstPayDate").get(index)+"')]")).click();
			firstpayPeriodEndDatetxtbox.clear();
			firstpayPeriodEndDatetxtbox.click();
			firstpayPeriodEndDatetxtbox.sendKeys(map.get("FirstPayPeriodEndDate").get(index).toString());
			clickongenerateCalendarButton();
			okgotitbtn.click();
			Thread.sleep(3000);
			clickOnsaveButton();
			//Thread.sleep(1000);
			//yespopupBtn.click();
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	
}
