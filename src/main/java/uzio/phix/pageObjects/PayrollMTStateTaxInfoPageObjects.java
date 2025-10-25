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
public class PayrollMTStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollMTStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement wasutaTaxRate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement mtsutaTaxRate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement waStateExmept_TaxRate;
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[4]")
	WebElement wa1StateExmept_TaxRate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement waStateExmept_effectiveDate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[4]")
	WebElement wa1StateExmept_effectiveDate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement wasutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement mtsutaEffectiveDate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement sc2StateExmept_effectiveDate;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'montana')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statemtarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'washington')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statewaarrowLink;


	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_WA']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement wasaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_MT']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement mtsaveBtn;

	@FindBy(xpath = "(//div[contains(text(),'Yes')])[3]")
	public WebElement yes1textLink;

	@FindBy(xpath = "//select[@id='WA_Q0']/following-sibling::span/span[1]")
	public WebElement wapaidfamilyleavedd;

	@FindBy(xpath = "(//div[contains(text(),'Yes')])[2]")
	public WebElement yes2textLink;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	public WebElement effectivedatesecondarystatedd;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	public WebElement effectivedatethirdstatedd;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[4]")
	public WebElement effectivedatefourthstatedd;

	@FindBy(xpath = "//select[@name='WA_EffDt_0']")
	public WebElement waeffctivedate;

	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {


			//WA
			PayrollWAStateTaxInfoPageObjects page=PageFactory.initElements(driver, PayrollWAStateTaxInfoPageObjects.class);
			function.clickUsingJavascript(page.stateWAarrowLink, "");

			 function.scrollIntoElement(wa1StateExmept_TaxRate, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(page.wasutaeffectivepercentagetxtbox));
			page.wasutaeffectivepercentagetxtbox.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(page.effectivedatefourth1statedd,"Effective Date selected");
			WebElement dateseven=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			dateseven.click();
			
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(page.waadminemploymentercentagetxtbox));
			page.waadminemploymentercentagetxtbox.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatethirdstatedd,  "Effective Date selected");
			WebElement datefifth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefifth.click();
			//wa1StateExmept_effectiveDate.click();
			//wa1StateExmept_effectiveDate.sendKeys(map.get("SutaEffectiveDate"));
			function.clickUsingJavascript(wapaidfamilyleavedd, "");
			yes2textLink.click();
			/*
			 * function.clickUsingJavascript(waeffectivedatedd, "Effective Date selected");
			 * WebElement datesixth=driver.findElement(By.xpath(
			 * "//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get(
			 * "SutaEffectiveDate")+"')]")); datesixth.click();
			 */
			function.clickUsingJavascript(page.wapfmldd, "");
			WebElement datesixth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesixth.click();
			uipage.checkappliedforcheckbox();
			wasaveBtn.click();
           //Thread.sleep(3000);			
           //yesbtn.click();
           Thread.sleep(3000);	
			//Thread.sleep(5000);	
			//MT

			function.clickUsingJavascript(statemtarrowLink, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(mtsutaTaxRate_secondstate));
			mtsutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");

			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			wasutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");

			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			uipage.checkappliedforcheckbox();
			mtsaveBtn.click();
			//Thread.sleep(5000);	
			//yesbtn.click();
			Thread.sleep(10000);	


		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}