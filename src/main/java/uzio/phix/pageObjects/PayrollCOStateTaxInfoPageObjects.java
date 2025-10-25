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
 * @author gaurav.arora
 *
 */
public class PayrollCOStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollCOStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement cosutaTaxRate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement utsutaTaxRate_secondstate;


	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement cosutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement utsutaEffectiveDate_secondstate;


	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'colorado')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateCOarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'utah')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateUTarrowLink;


	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_CO']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement cosaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_UT']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement utsaveBtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[4]")
	public WebElement effectivedatesecondarystatedd;

	@FindBy(xpath = "//span[contains(@id,'CO')]/span[1]")
	public WebElement pfmlarrowlink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]")
	public WebElement pfmlyeslink;

	@FindBy(xpath = "(//select[contains(@name,'CO_E')]/following-sibling::span/span)[1]")
	public WebElement pfmldatearrowlink;

	@FindBy(xpath = "//span[contains(@id,'CO')]/span[1]")
	public WebElement pfmldatelink;

	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {

//CO
			
			function.clickUsingJavascript(stateCOarrowLink, "");
			
			PayrollNVStateTaxInfoPageObjects nvpage=PageFactory.initElements(driver, PayrollNVStateTaxInfoPageObjects.class);
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(nvpage.cosutaTaxRate_firststate));
			nvpage.cosutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd,"Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			
			
			nvpage.nvsutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(nvpage.effectivedatesecondstatedd,"Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			
			nvpage.utStateExmept_TaxRate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(nvpage.effectivedatethirdstatedd,"Effective Date selected");
			WebElement datethird=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datethird.click();
			
			
			function.clickUsingJavascript(pfmlarrowlink,"PFML arrow link");
			function.clickUsingwait(pfmlyeslink,"Yes Link");
			function.clickUsingJavascript(pfmldatearrowlink, "");
			WebElement datefifth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefifth.click();
			uipage.checkappliedforcheckbox();
			cosaveBtn.click();
			 //Thread.sleep(3000);
			 //yesbtn.click();
			 Thread.sleep(3000);

			//UT
			function.clickUsingJavascript(stateUTarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(nvpage.cosutaTaxRate_secondstate));
			nvpage.cosutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingwait(effectivedatesecondarystatedd, "Effective Date selected");
			WebElement datesixth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesixth.click();
			uipage.checkappliedforcheckbox();
			utsaveBtn.click();
			//Thread.sleep(3000);
			//yesbtn.click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}