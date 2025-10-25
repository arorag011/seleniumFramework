package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * This class contains all the page objects of add company earning form at the time of payroll setup
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollAddCompanyEarningPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of AddCompanyEarningPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollAddCompanyEarningPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.XPATH, using = "//form[@name='companyEarningForm']")
	WebElement companyEarningForm;

	@FindBy(how=How.ID, using = "earningType")
	WebElement earningTypeDropDown;

	@FindBy(how = How.XPATH, using = "//input[@name='earningName']")
	WebElement earningName;

	@FindBy(how = How.XPATH, using = "//input[@name='displayOrder']")
	WebElement displayOrder;

	@FindBy(how = How.XPATH, using = "//label[@for ='Yes_frequentlyUsed']")
	WebElement yesForFrequentlyUsed;

	@FindBy(how = How.XPATH, using = "//label[@for ='No_frequentlyUsed']")
	WebElement noForFrequentlyUsed;

	@FindBy(how = How.XPATH, using = "//select[@name='taxabilityType']")
	WebElement taxabilityType;
	
	@FindBy(how = How.XPATH, using = "//select[@name='w2box']")
	WebElement w2Box;

	@FindBy(how = How.XPATH, using = "//label[@for ='Yes_paidEarning']")
	WebElement yestForPaidEarning;

	@FindBy(how = How.XPATH, using = "//label[@for ='No_paidEarning']")
	WebElement noForPaidEarning;

	@FindBy(how= How.XPATH, using = "//label[@for ='Yes_timeBounded']")
	WebElement yesForHourlyEarning;

	@FindBy(how = How.XPATH, using = "//label[@for ='No_timeBounded']")
	WebElement noForHourlyEarning;

	@FindBy(how = How.XPATH, using = "//label[@for ='Yes_disposable']")
	WebElement yesForDisposable;

	@FindBy(how = How.XPATH, using = "//label[@for ='No_disposable']")
	WebElement noForDisposable;

	@FindBy(how = How.XPATH, using = "//button[text()='Save & Add more']")
	WebElement saveAndAddMoreBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Save & Exit']")
	WebElement saveAndExitBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Cancel']")
	WebElement cancelBtn;
	
	@FindBy(xpath = "//select[@name='earningType']/following-sibling::span/span[1]")
	public WebElement earningtypearrowLink;
	
	@FindBy(xpath = "//select[@name='taxabilityType']/following-sibling::span/span[1]")
	public WebElement taxabletypearrowLink;

	@FindBy(xpath = "//label[@for='No_subjectToFederalTax']")
	public List<WebElement> noSubjectFederaltax;
	public void addEarning(int index) {
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelEarnings");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(companyEarningForm));
			

			try {
				boolean flag=earningTypeDropDown.isDisplayed();
				if(flag) {
				Select earningType = new Select(earningTypeDropDown);
				earningType.selectByVisibleText(map.get("EarningType").get(index));
				}
				else
				{
					function.clickUsingJavascript(earningtypearrowLink, "earning Type arrow");
					//earningtypearrowLink.click();
					driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("EarningType").get(index)+"')]")).click();
				}
					earningName.clear();
					earningName.sendKeys(map.get("EarningName").get(index));
					displayOrder.sendKeys(map.get("DisplayOrder").get(index));			
				
				if(noSubjectFederaltax.size()>0)
				{
					noSubjectFederaltax.get(0).click();
				}
			} catch (Exception e) {
			
			e.printStackTrace();
			
			}
			
		
			/*
			if(map.get("FrequentlyUsed").get(index).equalsIgnoreCase("yes")) {
				yesForFrequentlyUsed.click();
			}else {
				noForFrequentlyUsed.click();
			}
			*/
			
			if(map.get("EarningType").get(index).equalsIgnoreCase("Other")) {
				if(map.get("PaidEarning").get(index).equalsIgnoreCase("Yes")) {
					yestForPaidEarning.click();
				}else {
					noForPaidEarning.click();
				}
				if(map.get("HourlyBasedEarning").get(index).equalsIgnoreCase("Yes")) {
					yesForHourlyEarning.click();
				}else {
					noForHourlyEarning.click();
				}
				Thread.sleep(2000);
				
				Thread.sleep(2000);
				if(map.get("TaxabilityType").get(index).equalsIgnoreCase("Yes")) {
					boolean flag=taxabilityType.isDisplayed();
					if(flag) {
					Select taxable = new Select(taxabilityType);
					taxable.selectByValue("TAXABLE");
					}
					else
					{
						taxabletypearrowLink.click();
					driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'Taxable')]")).click();
					}
					
				}else {
					boolean flag=taxabilityType.isDisplayed();
					if(flag) {
					Select taxable = new Select(taxabilityType);
					taxable.selectByValue("NON_TAXABLE");
					}
					else
					{
						taxabletypearrowLink.click();
					driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'Non-Taxable')]")).click();
					}
				}
				if(map.get("DisposableEarning").get(index).equalsIgnoreCase("Yes")) {
					yesForDisposable.click();
				}else {
					noForDisposable.click();
				}
				//GA- A new mandatory field has been added. i.e. W2 Box.
				function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2box']/following-sibling::span")), "Clicked on W2 Box drop down");
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
				
			}
			saveAndExitBtn.click();
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}

