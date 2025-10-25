package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class NewHirePayrollSavePage extends BaseTestClass {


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

	@FindBy(xpath = "//p[contains(.,'SOC code is missing in the system')]")
	public List<WebElement> soccodemissingText;

	@FindBy(xpath = "(//p[contains(.,'SOC code is missing in the system')]/../p/a)[1]")
	public WebElement sococdeEELink;;

	ApplicationCommonFunction function=new ApplicationCommonFunction();



	public void saveSOCCode()
	{
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		uipage.payrollDashboard();
		NewERCreationPage page=PageFactory.initElements(driver, NewERCreationPage.class);
		long time=System.currentTimeMillis();
		String str=String.valueOf(time);
		int count=soccodemissingText.size();
		for(int i=0;i<count;i++)
		{
			if(soccodemissingText.size()>0)
			{
				function.clickUsingJavascript(sococdeEELink, "");
				ApplicationCommonFunction.waitForElement(5);
				page.soccodetextbox.sendKeys(str.substring(0, 5));
				ApplicationCommonFunction.waitForElement(7);
				String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
				page.soccodedatetextbox.sendKeys(todayDate);
				function.clickUsingJavascript(savebtn, "Save button");
				ApplicationCommonFunction.waitForElement(3);
				uipage.clickonpayrollDashboardonly();
			}
		}
	}

	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}


	public void clickOnEmployeesMenu()
	{
		try {
			saveSOCCode();
			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu");
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void savePayrollPage(String empName,int i)
	{

		try {
			driver.findElement(By.xpath("//a[contains(.,'"+empName.split(" ")[0]+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully click on "+empName+" Link ", ExtentColor.GREEN));
			function.clickUsingJavascript(payrollTabForEElink, "Payroll Tab");
			function.clickUsingJavascript(paymentMethodSidemnuLink, "Payment Side Menu Link");
			PayrollEmployeeDirectdepPageObjects directDep = PageFactory.initElements(driver, PayrollEmployeeDirectdepPageObjects.class);
			directDep.setupPaymentMethod(i);
			Thread.sleep(5000);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Entered Payment details For "+empName+" Link ", ExtentColor.GREEN));
			function.clickUsingJavascript(cancelBtn, "Cancel Button");
			Thread.sleep(9000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void changeEEWorkLocation(String empName)
	{

		try {
			driver.findElement(By.xpath("//a[contains(.,'"+empName.split(" ")[0]+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully click on "+empName+" Link ", ExtentColor.GREEN));
			function.clickUsingJavascript(jobLink, "Job Link Side menu Tab");
			function.clickUsingJavascript(editeeBtn, "Edit EE Link");
			function.clickUsingJavascript(yesButton, "Yes button");
			Thread.sleep(3000);
			function.scrollIntoElement(wlarrowLink, "");
			function.clickUsingJavascript(wlarrowLink, "Work Location arrow ");
			function.clickUsingwait(headquarterLink, "Headquarter Link");
			function.clickUsingJavascript(updatebtn, "Update button");
			Thread.sleep(3000);

			int size=driver.findElements(By.xpath("//button[contains(.,'Save')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(savebtn, "Save button");
			}
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public boolean verifyEmployeeTaxWithholdingInfo(String ee6,String ee7)
	{
		boolean flag=false;
		try {

			boolean flagEE1FederalTax=driver.findElement(By.xpath("//span[contains(.,'Federal Tax withholding (W4 Information) is missing...')]/a[contains(.,'"+ee6.split(" ")[0]+"')]")).isDisplayed();
			boolean flagEE2FederalTax=driver.findElement(By.xpath("//span[contains(.,'Federal Tax withholding (W4 Information) is missing...')]/a[contains(.,'"+ee7.split(" ")[0]+"')]")).isDisplayed();

			boolean flagEE1StateTax=driver.findElement(By.xpath("//span[contains(.,'State Tax withholding is missing...')]/a[contains(.,'"+ee6.split(" ")[0]+"')]")).isDisplayed();
			boolean flagEE2StateTax=driver.findElement(By.xpath("//span[contains(.,'State Tax withholding is missing...')]/a[contains(.,'"+ee7.split(" ")[0]+"')]")).isDisplayed();
			if(flagEE1FederalTax && flagEE2FederalTax && flagEE1StateTax && flagEE2StateTax)
			{
				flag=true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;



	}

}
