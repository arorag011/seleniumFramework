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
public class PayrollILStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollILStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement mosutaTaxRate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement ilisutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement utStateExmept_TaxRate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement mosutaEffectiveDate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement ilsutaEffectiveDate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement StateExmept_effectiveDate;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//div[span[contains(.,'illinois')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateILarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'missouri')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statemoarrowLink;
	
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_MO']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement mosaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_IL']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement ilsaveBtn;
	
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
		
			//MO
			function.clickUsingJavascript(statemoarrowLink, "");
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(mosutaTaxRate_firststate));
			mosutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
   			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
   			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datesecond.click();
			//mosutaEffectiveDate_firststate.click();
			//mosutaEffectiveDate_firststate.sendKeys(map.get("SutaEffectiveDate"));
			uipage.checkappliedforcheckbox();
   			mosaveBtn.click();
			 Thread.sleep(3000);
			 //yesbtn.click();
			 //Thread.sleep(3000);
			 //IL
				function.clickUsingJavascript(stateILarrowLink, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(ilisutaTaxRate_secondstate));
			ilisutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
   			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");

   			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datefirst.click();
			uipage.checkappliedforcheckbox();
   			ilsaveBtn.click();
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