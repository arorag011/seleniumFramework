package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * This class contains all the page object of company information form at the time of payroll setup.
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollCompanyInfoPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of PayrollCompanyInfoPageObjects class.
	 * 
	 * @param driver
	 */

	public PayrollCompanyInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "//input[contains(@id,'addressLine1')]")
	WebElement primaryAddressLine1;

	@FindBy(xpath = "//input[contains(@id,'addressLine2')]")
	WebElement primaryAddressLine2;

	@FindBy(how = How.ID, using= "sameAsPrimaryAddress")
	WebElement sameasPrimaryAddressCheckBox;

	@FindBy(how = How.ID, using = "filingAddress.addressLine1")
	WebElement filingAddressLine1;

	@FindBy(how = How.ID, using = "filingAddress.addressLine2")
	WebElement filingAddressLine2;

	@FindBy(xpath = "//input[contains(@name,'zip')]")
	WebElement filingAddressZipCode;

	@FindBy(xpath = "//select[contains(@id,'county')]/following-sibling::span/span[1]")
	WebElement filingAddressCountyDropDown;	

	@FindBy(xpath = "//input[contains(@id,'city')]")
	WebElement filingAddressCity;

	@FindBy(how = How.XPATH, using = "//span[text()='Save']")
	WebElement saveBtn;

	@FindBy(id="workLocationnAddressLine1_0")
	public WebElement secondaryworkLocationAddressLine1_txtbox;

	@FindBy(id="workLocationnAddressLine2_0")
	public WebElement secondaryworkLocationAddressLine2_txtbox;

	@FindBy(id="workLocationCity_0")
	public WebElement secondaryworkLocationcity_txtbox;

	public void addCompanyInfo(String xlsName,String sheetName) throws InterruptedException {
		Thread.sleep(5000);
		//(new WebDriverWait(driver, Duration.ofSeconds(30))).until(ExpectedConditions.elementToBeClickable(primaryAddressLine1)).click();
		Map<String, String> map = new LinkedHashMap<String, String>();
		map = ExcelUtils.getPayrollSetupData(xlsName,sheetName);
		primaryAddressLine1.clear();
		primaryAddressLine1.sendKeys(map.get("Primary Address Line 1"));
		primaryAddressLine2.clear();
		primaryAddressLine2.sendKeys(map.get("Primary Address Line 2"));
		//filingAddressLine1.sendKeys(map.get("Filing Address Line 1"));
		//filingAddressLine2.sendKeys(map.get("Filing Address Line 2"));
		//filingAddressZipCode.click();
		Thread.sleep(5000);
		filingAddressZipCode.click();
		filingAddressZipCode.sendKeys(map.get("Filing Address ZipCode"));
		Thread.sleep(5000);
		filingAddressZipCode.sendKeys(Keys.TAB);
		filingAddressCountyDropDown.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@aria-hidden='false']/li/div[text()='"+map.get("Filing Address County")+"']")));
		Thread.sleep(1000);
		this.driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[text()='"+map.get("Filing Address County")+"']")).click();
		//filingAddressCity.sendKeys(map.get("Filing Address City"));

	}

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void addSecondWorkLocationData(String xlsFileName,String sheetname)
	{
		try {
		Map<String, List<String>> secondaryLocmap = ExcelUtils.getMultipleRowsFromExcel(xlsFileName,sheetname);
		Map<Integer, List<String>> secondarymapdata = ExcelUtils.readxlsAllrowDataWithoutHeader(xlsFileName,sheetname);

	   
		
		for (int i=0;i<secondarymapdata.size();i++) {
			
			function.enterDataUsingwait(driver.findElement(By.id("workLocationnAddressLine1_"+i)), secondaryLocmap.get("Address Line 1").get(i), "Address Line 1 For Secondary Work Location");
			if(!secondaryLocmap.get("Address Line 2").get(0).toString().isEmpty()) {
				function.enterDataUsingwait(driver.findElement(By.id("workLocationnAddressLine2_"+i)), secondaryLocmap.get("Address Line 2").get(i).toString(), "Address Line 2 For Secondary Work Location");
			}
			function.enterDataUsingwait(driver.findElement(By.id("workLocationCity_"+i)), secondaryLocmap.get("City").get(i).toString(), "City of Secondary Work Location");
			
		}
		
			/*
			 * Map<String, List<String>>
			 * map=ExcelUtils.getMultipleRowsFromExcel(xlsFileName, sheetname);
			 * 
			 * function.enterDataUsingwait(secondaryworkLocationAddressLine1_txtbox,
			 * map.get("Address Line 1").get(0).toString(),
			 * "Address Line 1 For Secondary Work Location");
			 * if(!map.get("Address Line 2").isEmpty()) {
			 * function.enterDataUsingwait(secondaryworkLocationAddressLine2_txtbox,
			 * map.get("Address Line 2").get(0).toString(),
			 * "Address Line 2 For Secondary Work Location"); }
			 * function.enterDataUsingwait(secondaryworkLocationcity_txtbox,
			 * map.get("City").get(0).toString(), "City of Secondary Work Location");
			 */


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void clickOnSaveButton()
	{
		try {
			saveBtn.click();
			Thread.sleep(25000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
