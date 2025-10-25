package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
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
public class PayrollWYStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollWYStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement sdsutaTaxRate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement sdsutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement wyisutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement sdsutaEffectiveDate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement sdstateExmept_effectiveDate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement wysutaEffectiveDate_secondstate;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//div[span[contains(.,'wyoming')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statewyarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'dakota')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statesdarrowLink;
	
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_SD']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement sdsavebtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_WY']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement wysaveBtn;
	
	
	  @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	   public WebElement effectivedateprimarystatedd;
	   
	   @FindBy(xpath = "//button[contains(.,'Yes')]")
	   public WebElement yesbtn;
	   
	   @FindBy(xpath = "(//button[contains(.,'Save')])[1]")
	   public WebElement savebutton;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	   public WebElement effectivedatesecondarystatedd;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	   public WebElement effectivedatethirdstatedd;
	
	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
		
			//SD
			function.clickUsingJavascript(statesdarrowLink, "");

			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sdsutaTaxRate_firststate));
			sdsutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			//sdsutaEffectiveDate_firststate.click();
			//sdsutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			sdsutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			sdsavebtn.click();
			 //Thread.sleep(3000);
			 //yesbtn.click();
			 Thread.sleep(9000);
			 
			 //WY
			 
				function.clickUsingJavascript(statewyarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(wyisutaTaxRate_secondstate));
			wyisutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatethirdstatedd, "Effective Date selected");
			WebElement datethird=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datethird.click();
			wysaveBtn.click();
            Thread.sleep(3000);	
            savebutton.click();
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