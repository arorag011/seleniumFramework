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
public class PayrollVAStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollVAStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement sutaTaxRate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement sutaTaxRate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement nyStateExmept_TaxRate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement sutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement sutaEffectiveDate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement nyStateExmept_effectiveDate;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'virginia')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateVAarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'Washington DC')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateDCarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'arkansas')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateARarrowLink;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_AR']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement arsaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_VA']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement vasaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_DC']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement dcsaveBtn;


	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	public WebElement effectivedatesecondarystatedd;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	public WebElement effectivedatethirdstatedd;


	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {
			//AR

			function.clickUsingJavascript(stateARarrowLink, "");
			uipage.checkappliedforcheckbox();
			arsaveBtn.click();
			Thread.sleep(3000);
			//yesbtn.click();
			//Thread.sleep(3000);

			//VA
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateVAarrowLink));
			function.clickUsingJavascript(stateVAarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_firststate));
			sutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");

			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datefirst.click();
			function.clickUsingJavascript(uipage.applied2forcb, "");
			vasaveBtn.click();
			Thread.sleep(3000);
		//	yesbtn.click();
			//Thread.sleep(3000);

			//DC 
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateDCarrowLink));
			function.clickUsingJavascript(stateDCarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
			sutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");

			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datesecond.click();
			function.clickUsingJavascript(uipage.applied3forcb, "");
			dcsaveBtn.click();
			Thread.sleep(3000);
			//yesbtn.click();
			//Thread.sleep(3000);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void addVAStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {

			//VA
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateVAarrowLink));
			function.clickUsingJavascript(stateVAarrowLink, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_firststate));
			uipage.checkappliedforcheckbox();
			sutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");

			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datefirst.click();
			//sutaEffectiveDate_firststate.click();
			//sutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
			vasaveBtn.click();
			Thread.sleep(3000);
			//yesbtn.click();
			//Thread.sleep(3000);

			//DC 
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateDCarrowLink));
			stateDCarrowLink.click();
			uipage.checkappliedforcheckbox();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
			sutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");

			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'01/01/2024')]"));
			datesecond.click();
			//sutaEffectiveDate_secondstate.click();
			//sutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
			dcsaveBtn.click();
			Thread.sleep(3000);
			//yesbtn.click();
			//Thread.sleep(3000);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}





	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}