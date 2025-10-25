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


public class PayrollERLevelExemptionTXPage extends BaseTestClass {





	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updateBtn;


	@FindBy(xpath = "//span[contains(.,'State Tax Withholding')]")
	public WebElement stateTaxwithholdingLink;

	@FindBy(xpath = "//label[@for='worklocationSUTAExemptNo']")
	public WebElement taxStateNoRb;

	@FindBy(xpath = "//button[contains(.,'State Tax Withholding Set up')]")
	public WebElement stateTaxEditIcon;

	@FindBy(xpath = "//button[contains(.,'Edit Federal Tax Withholding')]")
	public WebElement federalTaxEditIcon;


	@FindBy(xpath = "//button[contains(.,'Edit')]")
	public WebElement editPencilIcon;

	@FindBy(xpath = "//li/a[span[contains(.,'Employees')]]")
	public WebElement employeesMainmenuLink;

	@FindBy(xpath = "//li/a[span[contains(.,'Payroll')]]")
	public WebElement payrollMainmenuLink;


	@FindBy(xpath = "//a[contains(.,'Federal Taxation')]")
	public WebElement federaltaxationLink;

	@FindBy(xpath = "//button[@title='Edit']")
	public WebElement erLeveleditpencilIcon;

	@FindBy(xpath = "//a[contains(.,'State Taxation')]")
	public WebElement statetaxationLink;

	@FindBy(xpath = "//div[label[contains(.,'FUTA Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
	public WebElement futaexemptarrow;

	@FindBy(xpath = "//ul[@id='futaExempted-menu']/li[contains(.,'Yes')]")
	public WebElement futayesddValue;

	@FindBy(xpath = "//ul[@id='federalWithholdingExemtion-menu']/li[contains(.,'Yes')]")
	public WebElement fityesddValue;

	@FindBy(xpath = "//div[label[contains(.,'Medicare Tax Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
	public WebElement medicareexemptarrow;

	@FindBy(xpath = "//ul[@id='medicareExempted-menu']/li[contains(.,'Yes')]")
	public WebElement medicareyesddValue;

	@FindBy(xpath = "//div[label[contains(.,'Social Security Tax Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
	public WebElement sstaexemptArrow;

	@FindBy(xpath = "//ul[@id='sstExxempted-menu']/li[contains(.,'Yes')]")
	public WebElement sstayesddValue;

	@FindBy(id="TXsutaExemption0")
	public WebElement sutaexmptdd;

	@FindBy(xpath = "//a[contains(.,'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollTabLink;

	@FindBy(xpath = "//span[@id='federalWithholdingExemtion-button']/span[1]")
	public WebElement federaltaxexemptarrow;

	@FindBy(id = "TXsutaExemption0")
	public WebElement sutamainexmptdd;

	@FindBy(xpath = "//select[@id='federalWithholdingExemtion']/following-sibling::span/span[1]")
	public WebElement fitarrowLink;

	@FindBy(xpath = "//div[contains(text(),'Yes')]")
	public WebElement fityesdd;

	@FindBy(xpath = "//div//h4[contains(.,'texas')]//button[contains(.,'Edit')]")
	public WebElement stateTXTaxEditIcon;

	@FindBy(xpath = "//div[span[contains(.,'texas')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateTXarrowLink;

	@FindBy(xpath = "//div//button[contains(.,'Update')][not(contains(@disabled,'disabled'))]")
	public WebElement txupdateBtn;

	@FindBy(xpath = "//a[contains(.,'Tax Exemption Setup')]")
	public WebElement taxexemptionsetupLink;

	@FindBy(xpath = "(//button[@title='Edit'])[2]")
	public WebElement editbutton;

	@FindBy(xpath = "(//select[@id='futaExempted']/following-sibling::span[1]/span[1])[1]")
	public WebElement futaexemptddarrowLink;

	@FindBy(xpath = "//select[@id='sstExempted']/following-sibling::span[1]/span[1]")
	public WebElement ficasocialsecurityddarrowLink;

	@FindBy(xpath = "//select[@id='medicareExempted']/following-sibling::span[1]/span[1]")
	public WebElement medicareddarrowLink;

	@FindBy(xpath = "(//button[contains(.,'Save')])[2]")
	public WebElement txsavebutton;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//select[@id='texarkanaResidentTX']/following-sibling::span/span[1]")
	public WebElement textasstatearrowLink;

	@FindBy(xpath = "//li[contains(.,'Yes')]")
	public WebElement yesdd;

	@FindBy(xpath = "//a[span[contains(.,'Tax Exemptions')]]")
	public WebElement taxexemptionsLink;

	@FindBy(xpath = "//button[contains(.,'Edit Tax Exemptions')]")
	public WebElement edittaxexemptionbutton;

	@FindBy(xpath = "//div[label[contains(.,'State Unemployment Tax')]]//select[@id='federalWithholdingExemtion']/following-sibling::span/span[1]")
	public WebElement sutaarrowdd;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[starts-with(.,'Not Exempt')]")
	public WebElement notexemptLink;

	@FindBy(xpath = "//select[@name='TXsutaTaxEffectiveDate0']")
	public WebElement txsutaeffectivedate;

	@FindBy(xpath = "//select[@name='Federal Unemployment TaxfederalTaxEffectiveDate0']")
	public WebElement fiteffectivedateforexemptdd;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaExemption')]/span[1])[1]")
	public WebElement sutaexmptarrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Yes')]")
	public WebElement yesLink;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement sutaeffectivedatearrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2021')]")
	public WebElement dateLink;
	
	@FindBy(xpath = "//div//button[contains(.,'Update')][not(contains(@disabled,'disabled'))]")
	public WebElement paupdateBtn;



	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void ChangeSutaAsExempt()
	{

		try {

			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.mouseOverOnPayrollSetup();

			function.clickUsingJavascript(statetaxationLink, "State Taxation Link");
			function.clickUsingJavascript(stateTXarrowLink, "Texas State expand Arrow Link");
			function.clickUsingJavascript(stateTXTaxEditIcon, "Edit Pencil Icon");
			Thread.sleep(7000);
			Thread.sleep(3000);
			uipage.changesutaexemptandEffectiveDate();
			function.clickUsingJavascript(paupdateBtn, "clicked on Update button");
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void changeFITByCSRLogin()
	{
		try {
			ApplicationCommonFunction.waitForElement(9);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			PayrollEEChangeFITPage page = PageFactory.initElements(driver, PayrollEEChangeFITPage.class);
			uipage.payrollSetup();
			function.clickUsingJavascript(federaltaxationLink, "Federal Taxation Link");
			function.clickUsingJavascript(taxexemptionsetupLink, "Tax Exemption Set Up Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(editbutton, "Edit button");
			Thread.sleep(7000);
			WebElement input=driver.findElement(By.xpath("//input[@class='select2-search__field']"));
			function.clickUsingwait(input, "");
			function.clickUsingJavascript(futaexemptddarrowLink, "Federal Unemployment Tax arrow link");
			Thread.sleep(5000);
			function.clickUsingwait(page.exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(ficasocialsecurityddarrowLink, "FICA Social Security Tax arrow link");
			Thread.sleep(5000);
			function.clickUsingwait(page.exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(medicareddarrowLink, "FICA Medicare arrow link");
			Thread.sleep(5000);
			function.clickUsingwait(page.exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(page.save2Btn, "clicked on save button");
			Thread.sleep(5000);
		int size=driver.findElements(By.xpath("(//button[contains(.,'Save')])[1]")).size();
		if(size>0)
		{
			function.selectDropDownbyIndex(fiteffectivedateforexemptdd, 1, "Effective date 01/01/2021 selected");
			function.clickUsingJavascript(page.saveBtn, "clicked on save button");
			Thread.sleep(5000);
		}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}


	public void changeERStateTax(String userName) {


		try {

			Thread.sleep(5000);
			function.clickUsingJavascript(employeesMainmenuLink, "Employees Main Menu Link");
			driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on link for "+userName+"", ExtentColor.GREEN));
			function.clickUsingJavascript(payrollTabLink, "clicked on Payroll Tab Link");
			function.clickUsingJavascript(federalTaxEditIcon, "Edit Pencil Icon");
			Thread.sleep(7000);
			function.clickUsingwait(fitarrowLink, "Federal Income Tax Withholding Exempt arrow Link");
			Thread.sleep(7000);
			function.clickUsingwait(fityesdd, "Yes Value from Drop down");
			function.clickUsingwait(updateBtn, "Update Button");
			Thread.sleep(3000);

			function.clickUsingJavascript(taxexemptionsLink, "Tax Exemption Link");
			function.clickUsingJavascript(edittaxexemptionbutton, "Edit Tax Exemptions button");
			function.clickUsingJavascript(sutaarrowdd, "State Unemployment Tax arrow");
			function.clickUsingwait(notexemptLink, "Select Exempt for SUTA");
			Thread.sleep(3000);
			function.clickUsingwait(updateBtn, "Update Button");
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}


	} 	




}
