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
public class PayrollPAStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollPAStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[1]")
	WebElement nysutaTaxRate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[2]")
	WebElement pasutaTaxRate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Tax Rate')]]//input[@type='text'])[3]")
	WebElement utStateExmept_TaxRate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement nysutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement pasutaEffectiveDate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement StateExmept_effectiveDate;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'pennsylvania')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement statepaarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'new york')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateNYarrowLink;


	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_NY']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement nysaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_PA']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement pasaveBtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[1]")
	public WebElement effectivedateprimarystatedd;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[2]")
	public WebElement effectivedatesecondarystatedd;

	@FindBy(xpath = "(//label[contains(text(),'Applied For')])[1]")
	public WebElement appliednyforcb;
	
	@FindBy(xpath = "(//label[contains(text(),'Applied For')])[2]")
	public WebElement appliedpaforcb;
	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {

			//NY

			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			
			function.clickUsingJavascript(stateNYarrowLink, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(nysutaTaxRate_firststate));
			nysutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd, "Effective Date selected");
			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			appliednyforcb.click();
			nysaveBtn.click();
			
			//Thread.sleep(3000);
			//yesbtn.click();
			Thread.sleep(9000);

			//PA
			function.clickUsingJavascript(statepaarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(pasutaTaxRate_secondstate));
			pasutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd,"Effective Date selected");
			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			function.moveToElement(appliedpaforcb, "");
			appliedpaforcb.click();
			pasaveBtn.click();
			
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