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
public class PayrollDEStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollDEStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement njsutaTaxRate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement deisutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement nj2StateExmept_TaxRate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement njsutaEffectiveDate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement desutaEffectiveDate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement nj2StateExmept_effectiveDate;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//div[span[contains(.,'delaware')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statedearrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'new jersey')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statemenjrowLink;
	
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_NJ']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement njsaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_DE']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement desaveBtn;
	
	@FindBy(xpath = "//select[@name='NJplanType1']/following-sibling::span/span[1]")
	public WebElement plantype1_dd;
	
	@FindBy(xpath = "//select[@name='NJplanType2']/following-sibling::span/span[1]")
	public WebElement plantype2_dd;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	   public WebElement effectivedateprimarystatedd;
	   
	   @FindBy(xpath = "//button[contains(.,'Yes')]")
	   public WebElement yesbtn;
	   
	   @FindBy(id="NJsutaTaxEffectiveDate1")
	   public WebElement njsutaeffectivedate;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	   public WebElement effectivedatesecondarystatedd;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	   public WebElement effectivedatethirdstatedd;
	
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[4]")
	   public WebElement effectivedatefourstatedd;
	   
	   @FindBy(xpath = "//select[@name='NJsutaTaxEffectiveDate2']")
	   public WebElement njsutaeffectivedate2;
	
	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {
		
			//NJ
			function.clickUsingJavascript(statemenjrowLink, "");
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(njsutaTaxRate_firststate));
			njsutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			
			function.clickUsingJavascript(effectivedatethirdstatedd, "Effective Date selected");
			WebElement datethird=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datethird.click();
			Thread.sleep(7000);
			function.clickUsingJavascript(plantype1_dd, "Selected Plan Type value from dropdown");
			Thread.sleep(7000);
			WebElement type1=driver.findElement(By.xpath("(//div[contains(text(),'Other')])[1]"));
			function.clickUsingwait(type1, "");

			String value=map.get("SutaTaxRate");
			int updatedvalue=2*Integer.parseInt(value);
			
			nj2StateExmept_TaxRate.sendKeys(String.valueOf(updatedvalue));
			function.clickUsingJavascript(effectivedatefourstatedd, "Effective Date selected");
			WebElement datefour=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefour.click();
			Thread.sleep(7000);
			function.clickUsingJavascript(plantype2_dd, "Selected Plan Type value from dropdown");
			Thread.sleep(7000);
			WebElement type2=driver.findElement(By.xpath("(//div[contains(text(),'Other')])[2]"));
			function.clickUsingwait(type2, "");
			function.selectDropDownValue(njsutaeffectivedate2, map.get("SutaEffectiveDate"), "Effective Date selected");
          uipage.checkappliedforcheckbox();
			//uipage.checkappliedforcheckbox();
			njsaveBtn.click();
			 //Thread.sleep(3000);
			// yesbtn.click();
		       Thread.sleep(7000);	
			 //DE
				function.clickUsingJavascript(statedearrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(deisutaTaxRate_secondstate));
			deisutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			uipage.checkappliedforcheckbox();
			//uipage.checkappliedforcheckbox();
			desaveBtn.click();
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