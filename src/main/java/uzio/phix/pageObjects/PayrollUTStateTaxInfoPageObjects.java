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
public class PayrollUTStateTaxInfoPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of StateTaxInfoPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollUTStateTaxInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(name="COsutaTaxRate0_1")
	WebElement cosutaTaxRate_firststate;
	
	@FindBy(name="COsutaTaxRate1_1")
	WebElement cosutaTaxRate_secondstate;
	
	@FindBy(name="COsutaTaxRate2_1")
	WebElement cosutaTaxRate_thirdstate;

	@FindBy(name="UTsutaTaxRate0_1")
	WebElement utsutaTaxRate_secondstate;

	@FindBy(xpath = "(//span[contains(@id,'sutaTaxEffectiveDate')]/span[1])[3]")
	WebElement utStateExmept_TaxRate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[1]")
	WebElement cosutaEffectiveDate_firststate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[2]")
	WebElement utsutaEffectiveDate_secondstate;

	@FindBy(xpath = "(//div[label[contains(.,'Date')]][label[contains(.,'Effective')]]//input[contains(@name,'TaxEffective')])[3]")
	WebElement StateExmept_effectiveDate;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Save')]")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;

	@FindBy(xpath = "//div[span[contains(.,'utah')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateutarrowLink;

	@FindBy(xpath = "//div[span[contains(.,'colorado')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
	public WebElement stateCOarrowLink;


	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_CO']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement cosaveBtn;

	@FindBy(xpath = "//div[form[@id='statesTaxSetupForm_UT']]//button[not (contains(@disabled,'disabled'))][span[contains(text(), 'Save')]]")
	public WebElement utsaveBtn;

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

	@FindBy(xpath = "//select[@id='CO_Q0']/following-sibling::span/span[1]")
	public WebElement eeexmptpfmlarrowLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Yes')]")
	public WebElement yesbutton;



	@FindBy(xpath = "//select[@id='CO_EffDt_0']/following-sibling::span/span[1]")
	public WebElement selectpfmldateLink;


	public void addStateTaxInfo() {
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);

		try {

			//CO
			function.clickUsingJavascript(stateCOarrowLink, "");
			map = ExcelUtils.getPayrollSetupData("PayrollSetupData","StateTaxationInfo");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cosutaTaxRate_firststate));
			cosutaTaxRate_firststate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedateprimarystatedd,"Effective Date selected");

			WebElement datesecond=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datesecond.click();
			function.clickUsingJavascript(eeexmptpfmlarrowLink, "");
			function.clickUsingwait(yesbutton, "");
			function.clickUsingJavascript(selectpfmldateLink, "");
			WebElement datefourth=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefourth.click();
			uipage.checkappliedforcheckbox();
			cosutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatesecondarystatedd,"Effective Date selected");

			WebElement datefifith=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefifith.click();
			cosutaTaxRate_thirdstate.sendKeys(map.get("SutaTaxRate"));
			function.clickUsingJavascript(effectivedatethirdstatedd,"Effective Date selected");

			WebElement dateseven=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			dateseven.click();
			cosaveBtn.click();
			Thread.sleep(3000);
			//yesbtn.click();
			//Thread.sleep(3000);	
			//UT

			function.clickUsingJavascript(stateutarrowLink, "");

			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(utsutaTaxRate_secondstate));
			utsutaTaxRate_secondstate.sendKeys(map.get("SutaTaxRate"));
			//utsutaEffectiveDate_secondstate.click();
			//utsutaEffectiveDate_secondstate.sendKeys(map.get("SutaEffectiveDate"));
			function.clickUsingJavascript(effectivedatefourthstatedd, "Effective Date selected");

			WebElement datefirst=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+map.get("SutaEffectiveDate")+"')]"));
			datefirst.click();
			uipage.checkappliedforcheckbox();
			utsaveBtn.click();
			Thread.sleep(3000);	
			//yesbtn.click();
			//Thread.sleep(12000);	


		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	public void cancelStateTaxInfo() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(cancelBtn));
		cancelBtn.click();
	}
}