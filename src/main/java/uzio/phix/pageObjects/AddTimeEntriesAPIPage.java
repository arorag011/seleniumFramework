package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class AddTimeEntriesAPIPage extends BaseTestClass {@FindBy(xpath = "(//select[@name='ttPayFrequency']/following-sibling::span/span)[1]")
public WebElement payfrequencyLink;

@FindBy(xpath = "//li/div[starts-with(text(),'Weekly')]")
public WebElement weeklyddLink;

@FindBy(xpath = "//li/div[contains(text(),'Bi-Weekly')]")
public WebElement biweeklyddLink;

@FindBy(xpath = "//li/div[starts-with(text(),'Monthly')]")
public WebElement monthlyddLink;


@FindBy(xpath = "//a[contains(text(),'Aiken')]")
public WebElement aikenLink;

@FindBy(xpath = "//a[contains(text(),'Adam')]")
public WebElement adamLink;

@FindBy(xpath = "//a[contains(text(),'Alexander')]")
public WebElement alexanderLink;

@FindBy(xpath = "//a[contains(text(),'Aaron')]")
public WebElement aaronLink;

@FindBy(xpath = "//a[@ng-click='backToAttendanceDetail()']")
public WebElement backtoattendenceLink;


ApplicationCommonFunction function=new ApplicationCommonFunction();











public void weeklyDataValidation()
{

	try {
		
		function.clickUsingJavascript(payfrequencyLink, "Pay Frequency Arrow Link");
		function.clickUsingwait(weeklyddLink, "Weekly Link");
		Thread.sleep(3000);
		function.clickUsingJavascript(aikenLink, "Aiken Link");
		Thread.sleep(5000);
		WebElement element=driver.findElement(By.xpath("//div/div[span[contains(text(),'(02:00 EDT - 21:00 EDT)')]][contains(text(),'19h 00m')]/following-sibling::div[div[contains(.,'Job Code2 - Job Name2')]]/div/span[contains(text(),'API')]"));
		function.isElementPresent(element, "Validated Weekly Data After POST Call");
		function.clickUsingJavascript(backtoattendenceLink, "Back to attendence Link");
		Thread.sleep(3000);

	} catch (Exception e) {

		e.printStackTrace();
	}
}
@FindBy(xpath = "//div[@ng-click='nextEmployeeDetail()']")
public WebElement nextLink;

@FindBy(xpath = "(//select[@name='payPeriodSelect']/following-sibling::span/span)[1]")
public WebElement payperioddropdownLink;



public void biweeklyDataValidation()
{

	try {
		
		function.clickUsingJavascript(payfrequencyLink, "Pay Frequency Arrow Link");
		function.clickUsingwait(biweeklyddLink, "Bi-Weekly Link");
		function.clickUsingJavascript(adamLink, "Adam Link");
		Thread.sleep(5000);
		WebElement element1=driver.findElement(By.xpath("//div/div[contains(text(),'1h 30m')]/following-sibling::div[div[contains(.,'001 - Primary Job')]]/div/span[contains(text(),'API')]"));
		function.isElementPresent(element1, "Validated Bi-Weekly Data After POST Call");

		function.clickUsingwait(nextLink, "Next Link");
		Thread.sleep(5000);
		WebElement element2=driver.findElement(By.xpath("//div/div[span[contains(text(),'(02:00 GMT+05:00 - 03:00 GMT+05:00)')]][contains(text(),'1h 00m')]/following-sibling::div[div[contains(.,'001 - Primary Job')]][div[contains(.,'test123')]]/div/span[contains(text(),'API')]"));
		function.isElementPresent(element2, "Validated Bi-Weekly Data for Alexande EE After POST Call");

		function.clickUsingJavascript(backtoattendenceLink, "Back to attendence Link");
		Thread.sleep(5000);

	} catch (Exception e) {

		e.printStackTrace();
	}
}


public void monthlyDataValidation()
{

	try {
		
		function.clickUsingJavascript(payfrequencyLink, "Pay Frequency Arrow Link");
		function.clickUsingwait(monthlyddLink, "Monthly Link");
		Thread.sleep(3000);
		function.clickUsingJavascript(aaronLink, "Aaron Link");
		Thread.sleep(5000);
		WebElement element=driver.findElement(By.xpath("//div/div[contains(text(),'23h 00m')]/following-sibling::div[div[contains(.,'001 - Primary Job')]]/div[contains(text(),'test123')]/following-sibling::div/span[contains(text(),'API')]"));
		function.isElementPresent(element, "Validated Monthly Data After POST Call");
		function.clickUsingJavascript(backtoattendenceLink, "Back to attendence Link");
		Thread.sleep(5000);
	} catch (Exception e) {

		e.printStackTrace();
	}
}

public void clickonTimeTracking()
{
	try {
		TimeTrackingFunctionalPage page=PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);
		Thread.sleep(10000);
		function.moveToElementbyreset(page.timetrackingLink, "");
		function.clickUsingJavascript(page.timetrackingLink, "click on timetracking");
		function.moveToElementbyreset(page.employeesTimesheetLink, "Employees Timesheet");
		function.clickUsingJavascript(page.employeesTimesheetLink, "Employees Timesheet");
		Thread.sleep(5000);
	} catch (Exception e) {
		e.printStackTrace();
	}
	

}
}
