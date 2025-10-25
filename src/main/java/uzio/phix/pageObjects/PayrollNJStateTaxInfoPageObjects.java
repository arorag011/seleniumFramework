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
public class PayrollNJStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollNJStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement mosutaTaxRate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement sutaTaxRate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement njStateExmept_TaxRate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement mosutaEffectiveDate_firststate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement sutaEffectiveDate_secondstate;
	
	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement StateExmept_effectiveDate;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//div[span[contains(.,'jersey')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateNJarrowLink;
	
	@FindBy(xpath = "//div[span[contains(.,'missouri')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateMOarrowLink;
	
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_NJ']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement njsaveBtn;
	
	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_MO']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement mosaveBtn;
	
	@FindBy(xpath = "//select[@name='NJplanType1']/following-sibling::span/span[1]")
	public WebElement plantype1_dd;
	
	@FindBy(xpath = "//select[@name='NJplanType2']/following-sibling::span/span[1]")
	public WebElement plantype2_dd;
	
	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	   public WebElement effectivedateprimarystatedd;
	   
	   @FindBy(xpath = "//button[contains(.,'Yes')]")
	   public WebElement yesbtn;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	   public WebElement effectivedatesecondarystatedd;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	   public WebElement effectivedatethirdstatedd;
	   
	   @FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[4]")
	   public WebElement njsuta2effective;
	   
	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		
		try {
		ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(stateNJarrowLink, "");
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);


			Thread.sleep(3000);
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(sutaTaxRate_secondstate));
			sutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
   			function.clickUsingJavascript(effectivedatesecondarystatedd, "Effective Date selected");
   			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datefirst.click();
   			Thread.sleep(7000);
			function.clickUsingJavascript(plantype1_dd, "Selected Plan Type value from dropdown");
			Thread.sleep(7000);
			WebElement type1=driver.findElement(By.xpath("(//div[contains(text(),'Other')])[1]"));
			function.clickUsingwait(type1, "");

			String value=map.get("SutaTaxRate");
			int updatedvalue=2*Integer.parseInt(value);
			
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(njStateExmept_TaxRate));
			njStateExmept_TaxRate.sendKeys(String.valueOf(updatedvalue));
   			function.clickUsingJavascript(effectivedatethirdstatedd,"Effective Date selected");
   			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datesecond.click();
   			Thread.sleep(7000);
			function.clickUsingJavascript(plantype2_dd, "Selected Plan Type value from dropdown");
			Thread.sleep(7000);
			WebElement type2=driver.findElement(By.xpath("(//div[contains(text(),'Other')])[2]"));
			function.clickUsingwait(type2, "");
   			function.clickUsingJavascript(njsuta2effective, "Effective Date selected");
   			WebElement datethird=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datethird.click();
   			uipage.checkappliedforcheckbox();
			njsaveBtn.click();
			 Thread.sleep(3000);
			// yesbtn.click();
			 //Thread.sleep(3000);
				function.clickUsingJavascript(stateMOarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(mosutaTaxRate_firststate));
			mosutaTaxRate_firststate.sendKeys(String.valueOf(updatedvalue));
   			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
   			WebElement datefifth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
   			datefifth.click();
   			uipage.checkappliedforcheckbox();
			mosaveBtn.click();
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