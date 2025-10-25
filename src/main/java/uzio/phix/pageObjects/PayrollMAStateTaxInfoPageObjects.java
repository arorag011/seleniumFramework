package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * 
 * This class contains all the page object of state tax info setup screen at the time of payroll setup.
 * 
 *
 */
public class PayrollMAStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollMAStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement nysutaTaxRate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement maisutaTaxRate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement maisutaTaxRate_thirdstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement nysutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement masutaEffectiveDate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement maStateExmept_effectiveDate;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'massachusetts')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statemaarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'new york')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statenyarrowLink;


	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_NY']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement nysaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_MA']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement masaveBtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "//select[@name='MAsutaTaxEffectiveDate0']/following-sibling::span/span[1]")
	public WebElement effectivedatesecondarystatedd;

	@FindBy(xpath = "//select[@name='NYsutaTaxEffectiveDate0']/following-sibling::span/span[1]")
	public WebElement effectivedatethirdstatedd;

	@FindBy(xpath = "//select[@name='MAsutaTaxEffectiveDate1']/following-sibling::span/span[1]")
	public WebElement maeffectivedatedd;	


	@FindBy(name="NYsutaTaxRate0_1")
	public WebElement nysutaeffectiveratetxtbox;

	@FindBy(id="MAsutaTaxRate2_1")
	public WebElement macontrsutatxtbox;

	@FindBy(xpath = "//select[@name='MAsutaTaxEffectiveDate2']/following-sibling::span/span[1]")
	public WebElement macontrsutaeffectivedatedd;

	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {
			//NY

			function.clickUsingJavascript(statenyarrowLink, "");
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(nysutaeffectiveratetxtbox));
			nysutaeffectiveratetxtbox.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatethirdstatedd, "Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));

			function.clickUsingwait(datefirst, "");
			//WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			//datefirst.click();
			//nysutaEffectiveDate_firststate.click();
			//nysutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
			uipage.checkappliedforcheckbox();
			nysaveBtn.click();
			Thread.sleep(7000);
			//yesbtn.click();
			//Thread.sleep(9000);

		//MA

			function.clickUsingJavascript(statemaarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(maisutaTaxRate_secondstate));
			maisutaTaxRate_secondstate.sendKeys(".02");
			//masutaEffectiveDate_secondstate.click();
			//masutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'0/01/2023')]"));
			datesecond.click();
			maisutaTaxRate_thirdstate.sendKeys(".02");
			//maStateExmept_effectiveDate.click();
			//maStateExmept_effectiveDate.sendKeys(map.get("SutaEffectiveDate"));
			WebElement elea=driver.findElement(By.xpath("//select[@name='MAsutaTaxEffectiveDate0']/following-sibling::span/span[1]"));
			function.clickUsingJavascript(elea, "Effective Date selected");
			WebElement datethird=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datethird.click();

			ModifyMAStateTaxationAdvanceSetUpPage maPage = PageFactory.initElements(driver, ModifyMAStateTaxationAdvanceSetUpPage.class);
			maPage.modifyAdvanceSetUpForFirstPaycheck();
			function.clickUsingJavascript(maeffectivedatedd, "Effective Date selected");


			macontrsutatxtbox.sendKeys(".02");
			Thread.sleep(5000);
			function.clickUsingJavascript(macontrsutaeffectivedatedd, "Effective Date selected");
			Thread.sleep(3000);	
			WebElement datefifth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datefifth.click();
			Thread.sleep(5000);	
			WebElement pfmlarrowlink=driver.findElement(By.xpath("//span[@id='MA_Q0-button']/span[1]"));
			function.clickUsingJavascript(pfmlarrowlink, "");
			WebElement yes=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'Yes')]"));
			yes.click();
			Thread.sleep(5000);	
			WebElement datedd=driver.findElement(By.xpath("//select[@id='MA_EffDt_0']"));
			function.selectDropDownValue(datedd, "01/01/2024", "");
			WebElement datesxith=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));

			datesxith.click();
			uipage.checkappliedforcheckbox();
			masaveBtn.click();
			//Thread.sleep(5000);	
			//yesbtn.click();
			Thread.sleep(9000);



		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}