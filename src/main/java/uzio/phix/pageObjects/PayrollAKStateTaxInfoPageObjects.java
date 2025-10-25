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
public class PayrollAKStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollAKStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement mesutaTaxRate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement akisutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement utStateExmept_TaxRate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement mesutaEffectiveDate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement aksutaEffectiveDate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement StateExmept_effectiveDate;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//div[span[contains(.,'alaska')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateakarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'maine')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statemearrowLink;
	
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_ME']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement mesaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_AK']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement aksaveBtn;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	public WebElement effectivedatesecondarystatedd;

	
	@FindBy(xpath = "//span[@id='ME_Q0-button']/span[1]")
	public WebElement mePFMLarrowLink;
	
	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]")
	public WebElement yescommonbutton;
	
	
	@FindBy(xpath = "//span[@id='WA_EffDt_0-button']/span[1]")
	public WebElement mepfmldateLink;
	
	
	
	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//ME
			function.clickUsingJavascript(statemearrowLink, "");
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(mesutaTaxRate_firststate));
			mesutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			//mesutaEffectiveDate_firststate.click();
			//mesutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			function.clickUsingJavascript(uipage.applied1forcb, "");
			
			function.clickUsingJavascript(mePFMLarrowLink, "");
			function.clickUsingwait(yescommonbutton, "");
			function.clickUsingJavascript(mepfmldateLink, "");
			WebElement datepmfl=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datepmfl.click();
			mesaveBtn.click();
			// Thread.sleep(3000);
			 //yesbtn.click();
			 Thread.sleep(3000);
			
			 //AK
			 function.clickUsingJavascript(stateakarrowLink, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(akisutaTaxRate_secondstate));
			akisutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			//aksutaEffectiveDate_secondstate.click();
			//aksutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
			//uipage.checkappliedforcheckbox();
			aksaveBtn.click();
            Thread.sleep(3000);	
            //yesbtn.click();
			 //Thread.sleep(3000);
			
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	
	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}