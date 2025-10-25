package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollEEChangeFITPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollEETab;


	@FindBy(xpath = "//button[contains(.,'Edit')]")
	public WebElement editPencilIcon;

	@FindBy(xpath = "//label[@for='futaExemptYes']")
	public WebElement futaexmptyesrb;

	@FindBy(xpath = "//label[@for='ficaSSTExemptYes']")
	public WebElement ficaSSTExemptYesrb;

	@FindBy(xpath = "//label[@for='ficaMedicareExemptYes']")
	public WebElement ficaMedicareExemptYesrb;

	@FindBy(xpath = "//label[@for='ficaAddlMedicareExemptYes']")
	public WebElement ficaAddlMedicareExemptYesrb;

	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updateBtn;
	
	@FindBy(xpath = "(//button[contains(.,'Save')])[1]")
	public WebElement saveBtn;
	
	@FindBy(xpath = "(//button[contains(.,'Save')])[2]")
	public WebElement save2Btn;

	@FindBy(xpath = "(//select[@id='federalWithholdingExemtion']/following-sibling::span[1]/span[1])[1]")
	public WebElement futaddarrowLink;

	@FindBy(xpath = "(//select[@id='federalWithholdingExemtion']/following-sibling::span[1]/span[1])[2]")
	public WebElement ficamedicareddarrowLink;

	@FindBy(xpath = "(//select[@id='federalWithholdingExemtion']/following-sibling::span[1]/span[1])[3]")
	public WebElement ficamedicaredarrowLink;

	@FindBy(xpath = "(//select[@id='federalWithholdingExemtion']/following-sibling::span[1]/span[1])[4]")
	public WebElement additionalddarrowLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Exempt')][not(contains(.,'Not'))]")
	public WebElement exemptddvalue;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'Exempt')][contains(.,'Not')]")
	public WebElement notexemptddvalue;

	@FindBy(xpath = "//button[contains(.,'Edit Tax Exemptions')]")
	public WebElement edittaxemptionsLink;

	@FindBy(xpath = "//a[span[contains(.,'Tax Exemptions')]]")
	public WebElement taxexemptionsLink;



	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public boolean changeFITTax(String userName) {

		boolean flag=false;
		try {
			Thread.sleep(10000);
			function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
			Thread.sleep(17000);
			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
			Thread.sleep(10000);
			driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]")).click();
			Thread.sleep(7000);
			function.clickUsingJavascript(payrollEETab, "Payroll Tab for EE");
			Thread.sleep(15000);
			function.clickUsingJavascript(taxexemptionsLink, "Tax Exemptions Link");
			function.clickUsingJavascript(edittaxemptionsLink, "Edit Tax Exemptions Link");
			function.clickUsingJavascript(futaddarrowLink, "Federal Unemployment Tax arrow link");
			function.clickUsingwait(exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(ficamedicareddarrowLink, "FICA Social Security Tax arrow link");
			function.clickUsingwait(exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(ficamedicaredarrowLink, "FICA Medicare arrow link");
			function.clickUsingwait(exemptddvalue, "Exempt drop down value");
			function.clickUsingJavascript(additionalddarrowLink, "Additional Medicare arrow link");
			function.clickUsingwait(exemptddvalue, "Exempt drop down value");


			/*
			function.clickUsingJavascript(editPencilIcon, "Edit Pencil Icon");
			Thread.sleep(15000);
			function.clickUsingJavascript(futaexmptyesrb, "Federal Unemployment Tax Yes radio button");
			function.clickUsingJavascript(ficaSSTExemptYesrb, "FICA Yes radio button");
			function.clickUsingJavascript(ficaMedicareExemptYesrb, "Medicare Yes radio button");
			function.clickUsingJavascript(ficaAddlMedicareExemptYesrb, "Additional Medicare Yes radio button");

			 */
			function.clickUsingJavascript(updateBtn, "Update Button");
			Thread.sleep(7000);
			WebElement futaddarrow=driver.findElement(By.xpath("(//select[@id='federalWithholdingExemtion']/following-sibling::span)[1]/span[1]"));
			function.clickUsingJavascript(futaddarrow, "FUTA Date arrow drop down");
			WebElement datefirstLink=driver.findElement(By.xpath("(//ul[@aria-hidden='false'][@id='federalWithholdingExemtion-menu']/li[1])[1]/div"));
			function.clickUsingwait(datefirstLink, "Date First Link");
			getScreenshot("FITPage");
			Thread.sleep(3000);
			function.clickUsingJavascript(saveBtn, "Save Button");
			Thread.sleep(3000);

			flag=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;


	} 	
	
	@FindBy(xpath = "(//span[contains(@id,'federalWithholdingExemtion')]/span[1])[5]")
	public WebElement sutaexemptarrowLink;

	
	public boolean changeSUTAAndFITTax(String userName) {

		boolean flag=false;
		try {
			Thread.sleep(10000);
			function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
			Thread.sleep(17000);
			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
			Thread.sleep(10000);
			driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]")).click();
			Thread.sleep(7000);
			function.clickUsingJavascript(payrollEETab, "Payroll Tab for EE");
			Thread.sleep(15000);
			function.clickUsingJavascript(taxexemptionsLink, "Tax Exemptions Link");
			function.clickUsingJavascript(edittaxemptionsLink, "Edit Tax Exemptions Link");
			function.clickUsingJavascript(futaddarrowLink, "Federal Unemployment Tax arrow link");
			function.clickUsingwait(notexemptddvalue, "Not Exempt drop down value");
			
			
			function.clickUsingJavascript(sutaexemptarrowLink, "SUTA arrow link");
			function.clickUsingwait(exemptddvalue, "Not Exempt drop down value");
			
		
			function.clickUsingJavascript(updateBtn, "Update Button");
			Thread.sleep(7000);
			WebElement futaddarrow=driver.findElement(By.xpath("(//select[@id='federalWithholdingExemtion']/following-sibling::span)[1]/span[1]"));
			function.clickUsingJavascript(futaddarrow, "FUTA Date arrow drop down");
			WebElement datefirstLink=driver.findElement(By.xpath("(//ul[@aria-hidden='false'][@id='federalWithholdingExemtion-menu']/li[1])[1]/div"));
			function.clickUsingwait(datefirstLink, "Date First Link");
			getScreenshot("TaxExemptions");
			Thread.sleep(3000);
			function.clickUsingJavascript(saveBtn, "Save Button");
			Thread.sleep(3000);

			flag=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;


	} 	



}
