package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ProductiondownloadCheckAndPaystubPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "(//a[contains(text(),'Adam')])[1]")
	public WebElement adameeLink;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[@ng-click='selectTab(tab)'][contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//span[contains(text(),'Pay Stubs')]")
	public WebElement paystubsEEProfileLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll History')]")
	public WebElement payrollhistoryLink;

	@FindBy(xpath = "(//button[@class='hc-three-dots'])[1]")
	public WebElement threedotLink;

	@FindBy(xpath = "(//button[contains(text(),'Download Check Stubs')])[1]")
	public WebElement downloadcheckstubLink;

	@FindBy(xpath = "//label[@for='checkStockTypeBlank']")
	public WebElement downloadblankcheckstockrb;
	
	@FindBy(xpath = "//label[@for='checkStockTypeUzio']")
	public WebElement downloadpreprintedcheckstockrb;

	@FindBy(id="checkNumberID")
	public WebElement checknumbertxtbox;

	@FindBy(xpath = "(//button[contains(text(),'Download Pay Stubs')])[1]")
	public WebElement downloadpaystubLink;
	
	@FindBy(xpath = "(//button[contains(text(),'Download')])[1]")
	public WebElement downloadLink;
	

	@FindBy(xpath = "//label[@for='payStubDownloadTypePdfsZip']")
	public WebElement sepratepdfrb;

	@FindBy(xpath = "(//a[contains(@href,'payslip')])[1]")
	public WebElement payslipLink;
	
	@FindBy(xpath = "(//a[contains(text(),'Download Pdf')])[1]")
	public WebElement downloadpdfLink;

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void downloadBlankCheckStub()
	{
		
		
		try {
			function.clickUsingJavascript(downloadblankcheckstockrb, "Blank Check Stock radio button");
			function.enterOnlyData(checknumbertxtbox, "1235", "1235");
			function.clickUsingJavascript(downloadcheckstubLink, "Check Stub Link");
			Thread.sleep(2000);
			getScreenshot("1");
			String path=System.getProperty("user.dir")+"\\downloadFolder";
			function.readFileName(path, "Check_Paystub");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  ", ExtentColor.RED));
			e.printStackTrace();
		}
		
	}
	public void downloadCheckAndPaystubFromPayrollHistory()
	{
		NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {
			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
            Thread.sleep(5000);
            function.moveToElement(uipage.payrollMenuLink, "Payroll main menu link");
    		function.clickUsingJavascript(uipage.payrollmainMenuLink, "Payroll Dashboard menu link");
			function.clickUsingJavascript(payrollhistoryLink, "Payroll History Link");
			function.clickUsingJavascript(threedotLink, "Three dot link for paycheck");
			function.clickUsingJavascript(downloadcheckstubLink, "Check Stub Link");
			function.clickUsingJavascript(downloadpreprintedcheckstockrb, "Preprinted Check Stock  radio button");
			function.clickUsingJavascript(downloadcheckstubLink, "Check Stub Link");
			Thread.sleep(1000);
			getScreenshot("1");
			String path=System.getProperty("user.dir")+"\\downloadFolder";
			function.readFileName(path, "Check_Paystub");
			
			function.clickUsingJavascript(threedotLink, "Three dot link for paycheck");
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(downloadpaystubLink, "Paystub  Link");
			function.clickUsingJavascript(downloadLink, "Download  Link");
			Thread.sleep(5000);
			getScreenshot("1");
			function.readFileName(path, "Paystub_Report_Regular");
			
			com.cleanDirecctory("downloadFolder");

			function.clickUsingJavascript(threedotLink, "Three dot link for paycheck");
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(downloadpaystubLink, "Paystub  Link");
			function.clickUsingJavascript(sepratepdfrb, "Separate PDF file for each selected employee  radio button");
			function.clickUsingJavascript(downloadLink, "Download  Link");
			Thread.sleep(5000);
			getScreenshot("1");
			function.readFileName(path, "Paystubs_Regular");
			
			com.cleanDirecctory("downloadFolder");
			
			function.clickUsingJavascript(eemainMenuLink, "EE Main Menu Link");
			
			function.clickUsingJavascript(eemainMenuLink, "EE Main Menu Link");
			function.clickUsingJavascript(adameeLink, "Adam EE Link");
			function.clickUsingJavascript(payrollMenuforEElink, "Payroll Tab");
			function.clickUsingJavascript(paystubsEEProfileLink, "Pay Stubs Link");
			//String paydatevalue=NewUIUXPayrollPage.payDate;
			//WebElement payslipupdateLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+paydatevalue+"')]]/td/a[contains(@href,'payslip')]"));
			WebElement payslipupdateLink=driver.findElement(By.xpath("(//td/a[contains(@href,'payslip')])[1]"));

			
			function.clickUsingJavascript(payslipupdateLink, "Pay Slip Link");
            function.moveToNewWindow();
			function.clickUsingJavascript(downloadpdfLink, "download Pdf Link");
			Thread.sleep(3000);
			function.readFileName(path, "PayStatement");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed  ", ExtentColor.RED));

			e.printStackTrace();
		}

	}




}
