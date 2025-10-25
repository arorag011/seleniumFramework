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
public class PayrollDCStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollDCStateTaxInfoPageObjects(WebDriver driver) {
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
	
	@FindBy(xpath = "//div[span[contains(.,'maryland')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateMDarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'Washington DC')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateDCarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'arkansas')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateARarrowLink;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_AR']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement arsaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_MD']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement mdsaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_DC']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement dcsaveBtn;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	   public WebElement effectivedateprimarystatedd;
	   
	   @FindBy(xpath = "//button[contains(.,'Yes')]")
	   public WebElement yesbtn;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	   public WebElement effectivedatesecondarystatedd;
	
	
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
		//Thread.sleep(5000);
		//MD 
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateMDarrowLink));
		function.clickUsingJavascript(stateMDarrowLink, "");

		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_firststate));
		sutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
		function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
		WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
		datesecond.click();
		uipage.checkappliedforcheckbox();
		mdsaveBtn.click();
		Thread.sleep(3000);
		//yesbtn.click();
		//Thread.sleep(3000);
		
		//DC 
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(stateDCarrowLink));
		function.clickUsingJavascript(stateDCarrowLink, "");

		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
		sutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
		function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
		WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
		datefirst.click();
		uipage.checkappliedforcheckbox();
		dcsaveBtn.click();
		Thread.sleep(3000);
		//yesbtn.click();
		//Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	public void addDCStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_firststate));
		sutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
		sutaEffectiveDate_firststate.click();
		sutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
		
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
		sutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
		sutaEffectiveDate_secondstate.click();
		sutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
		
		saveBtn.click();
	}
	
	
	
	
	
	
	
	
	public void addNYStateTaxInfo() {
		
		
		
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_firststate));
		sutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
		sutaEffectiveDate_firststate.click();
		sutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
		
		String value=map.get("SutaTaxRate");
		int updatedvalue=2*Integer.parseInt(value);
		
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
		sutaTaxRate_secondstate.sendKeys(String.valueOf(updatedvalue));
		sutaEffectiveDate_secondstate.click();
		sutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
		
		
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(nyStateExmept_TaxRate));
		nyStateExmept_TaxRate.sendKeys(String.valueOf(updatedvalue));
		nyStateExmept_effectiveDate.click();
		nyStateExmept_effectiveDate.sendKeys(map.get("SutaEffectiveDate"));
		
		saveBtn.click();
	}
	
	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}