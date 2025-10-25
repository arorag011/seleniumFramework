package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.map.HashedMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * 
 * This class contains all the page objects of employee tax withholding page.
 * @author Gaurav Arora
 *
 */
public class PayrollWithHoldingInformationPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of PayrollWithHoldingInformationPageObjects class
	 * 
	 * @param WebDriver
	 */
	public PayrollWithHoldingInformationPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	/*=====================================================================================================*/
	//Common page objects.


	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'directdep')]")
	WebElement paymentMehtodLink;

	@FindBy(how = How.XPATH, using = "//button[contains(text(),'Save')]")
	WebElement saveBtn; 

	@FindBy(how = How.XPATH, using = "//select[@name='w4Version']/following-sibling::span")
	WebElement fedVersionSelector;

	@FindBy(how = How.XPATH, using = "//label[text()='Federal Filing Status ']/following-sibling::div//span[@class='ui-selectmenu-text']")
	WebElement defaultFilingStatus;

	@FindBy(how = How.XPATH, using ="//select[@name='federalFillingStatus']/following-sibling::span/span[1]")
	WebElement fedFilingStatusSelectorPrior2020;

	@FindBy(how = How.ID, using = "federalWithholdingExemtion-button")
	WebElement fedWithholdingExemptionSelector;

	@FindBy(how = How.XPATH, using = "//div[text()='Yes']")
	WebElement fedWithholdingYes;

	@FindBy(how = How.XPATH, using = "//div[text()='No']")
	WebElement fedWithholdingNo;

	@FindBy(how =How.XPATH, using = "//label[@for='yesAlien']")
	WebElement yesWithholdForNonResidendAlien;

	@FindBy(how =How.XPATH, using = "//label[@for='noAlien']")
	WebElement noWithholdForNonResidendAlien;

	@FindBy(how = How.XPATH, using = "//input[@name='federalAdditionalPay_1']")
	WebElement fedAdditionalPay;

	/*=====================================================================================================*/
	//Page Objects for federal input for W4 version = effective 2020

	/**
	 * 
	 * Default filing status when Effective 2020 is selected.
	 * 
	 */

	public String currentYearDefaultFilingStatusText;

	@FindBy(how = How.XPATH, using = "//div[text()='Effective 2020']")
	WebElement effective2020;

	@FindBy(how = How.XPATH, using ="//select[@name='federalFillingStatus2020']/following-sibling::span/span[1]")
	WebElement fedFilingStatusSelectorEff2020;

	@FindBy(how = How.XPATH, using = "//div[contains(text(),'Married filing jointly')]")
	WebElement filingStatusFilingJointly;

	@FindBy(how = How.XPATH, using = "//div[text()='Single or Married filing separately']")
	WebElement filingStatusFilingSeparately;

	@FindBy(how = How.XPATH, using = "//div[text()='Head of household']")
	WebElement filingStatusHeadOfHousehold;

	@FindBy(how = How.XPATH, using = "//label[contains(text(), 'multiple jobs') or(contains(.,'Multiple Jobs'))]")
	WebElement selectForMultipleJobsCheckBox;

	@FindBy(how = How.XPATH, using ="//input[@name='childAndDependentTaxCredit_1']")
	WebElement childAndDependentTaxCredit;

	@FindBy(how = How.XPATH, using="//input[@name='otherIncome_1']")
	WebElement otherIncome;

	@FindBy(how = How.XPATH, using = "//input[@name='deductionsOverStandard_1']")
	WebElement deductionsOverStandard;

	@FindBy(xpath = "//select[@name='federalFillingStatus']/following-sibling::span/span[1]")
	public WebElement filingStatusLink;

	/*=====================================================================================================*/
	//Page Objects for federal input for W4 version = prior to 2020

	/**
	 * 
	 * Default filing status when prior to 2020 is selected.
	 * 
	 */
	//public String previousYearDefaultFilingStatusText;

	@FindBy(how = How.XPATH, using = "//div[text()='Prior to 2020']")
	WebElement priorTo2020;

	@FindBy(how = How.XPATH, using = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']//div[text()='Married']")
	WebElement filingStatusMarried;

	@FindBy(how = How.XPATH, using = "//div[@class='ui-selectmenu-menu ui-front ui-selectmenu-open']//div[text()='Married but withhold as Single']")
	WebElement filingStatusMarrieButWithholdSingle;

	@FindBy(how = How.XPATH, using = "//div[text()='Single']")
	WebElement filingStatusSingle;

	@FindBy(how = How.ID, using = "federalWithholdingAllowance")
	WebElement fedWithholdingAllowance;

	@FindBy(how = How.XPATH, using = "//button[contains(@title,'Edit Tax Withholding Set up')]")
	WebElement editWithholdingInfo;

	@FindBy(xpath = "//select[@id='palowIncomeExemption']/following-sibling::span/span[1]")
	public WebElement lowincomeexemption_arrow;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Yes')]")
	public WebElement yesbtn;

	@FindAll({
		@FindBy(xpath = "//span[contains(text(),'Save')]"),
		@FindBy(xpath = "//button[contains(text(),'Save')]")
	})

	public WebElement saveNewbutton;

	@FindBy(xpath = "//span[contains(text(),'Save')]")

	public WebElement savesocbutton;


	@FindBy(xpath = "//select[@name='federalFillingStatus2020']/following-sibling::span/span[1]")
	public WebElement filingstatusarrowlink;

	@FindBy(xpath = "//div[contains(.,'Single or Married filing separately')]")
	public WebElement singlemarriedlink;

	public void fitPagedata()
	{

		filingstatusarrowlink.click();
		singlemarriedlink.click();



	}

	public void saveTaxWithHoldingPage() {
		try {


			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(saveNewbutton));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(saveNewbutton)).click();
			//Thread.sleep(3000);
			//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editWithholdingInfo));
			Thread.sleep(3000);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	public void saveTaxWithHoldingPagewithLowIncome() {
		try {
			Thread.sleep(7000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(lowincomeexemption_arrow, "");
			yesbtn.click();

			int size=driver.findElements(By.xpath("//label[@for='payHomeTaxesYes']")).size();
			if(size>0)
			{
				WebElement element=driver.findElement(By.xpath("//label[@for='payHomeTaxesYes']"));
				function.clickUsingJavascript(element, "");
			}
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(saveBtn));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
			//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editWithholdingInfo));
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//span[contains(text(),'SOC Code')]")
	public List<WebElement> soccodeLink;

	@FindBy(name="socCode")
	public WebElement soccodetextbox;

	@FindBy(id="effectiveDate")
	public WebElement soccodedatetextbox;
	public void setSOCCodeAndnavigateToPaymentMethod() {

		try {
			Thread.sleep(15000);

			if(soccodeLink.size()>0)
			{
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				function.clickUsingJavascript(soccodeLink.get(0), "");
				Thread.sleep(11000);
				soccodetextbox.sendKeys("11315");
				Thread.sleep(9000);
				String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
				soccodedatetextbox.sendKeys(todayDate);
				Thread.sleep(3000);
				function.clickUsingJavascript(savesocbutton, "");
			}


			Thread.sleep(7000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(paymentMehtodLink));
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(paymentMehtodLink, "");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	

	public void addPriorFedWithholdingData(int index) {

		Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior2020");

		try {
			Thread.sleep(7000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(fedVersionSelector, "");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(priorTo2020)).click();
		//previousYearDefaultFilingStatusText = defaultFilingStatus.getText();
		//fedFilingStatusSelectorPrior2020.click();
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("single")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusSingle));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusSingle)).click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("married")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarried)).click();
		}else {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarrieButWithholdSingle)).click();
		}
		fedWithholdingAllowance.sendKeys(map.get("Federal Withholding Allowance").get(index));
		fedAdditionalPay.sendKeys(map.get("Additional Withholding").get(index));
		fedWithholdingExemptionSelector.click();
		if(map.get("Federal Tax Withholding exempt").get(index).equalsIgnoreCase("yes")) {
			fedWithholdingYes.click();
		}else {
			fedWithholdingNo.click();
		}
		if(map.get("Withhold tax of non resident alien").get(index).equalsIgnoreCase("yes")) {
			yesWithholdForNonResidendAlien.click();
		}else {
			noWithholdForNonResidendAlien.click();
		}
	}

	public void addPriorFedWithholdingData_VA(int index) {

		Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_VA");

		try {
			Thread.sleep(7000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(fedVersionSelector, "");
			Thread.sleep(7000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(priorTo2020)).click();
		//previousYearDefaultFilingStatusText = defaultFilingStatus.getText();
		//fedFilingStatusSelectorPrior2020.click();
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("single")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusSingle));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusSingle)).click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("married")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarried)).click();
		}else {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarrieButWithholdSingle)).click();
		}
		fedWithholdingAllowance.sendKeys(map.get("Federal Withholding Allowance").get(index));
		fedAdditionalPay.sendKeys(map.get("Additional Withholding").get(index));
		fedWithholdingExemptionSelector.click();
		if(map.get("Federal Tax Withholding exempt").get(index).equalsIgnoreCase("yes")) {
			fedWithholdingYes.click();
		}else {
			fedWithholdingNo.click();
		}
		if(map.get("Withhold tax of non resident alien").get(index).equalsIgnoreCase("yes")) {
			yesWithholdForNonResidendAlien.click();
		}else {
			noWithholdForNonResidendAlien.click();
		}
	}

	public void addCurrentFedTaxWithholdingData(int index) {
		Map<String, List<String>> map = new HashedMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataEff2020");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(fedVersionSelector)).click();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedVersionSelector.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedFilingStatusSelectorEff2020.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusFilingSeparately));
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing seperately")) {
			filingStatusFilingSeparately .click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing Jointly")) {
			filingStatusFilingJointly.click();
		}else {
			filingStatusHeadOfHousehold.click();
		}
		if(map.get("MultipleJobsCheckBox").get(index).equalsIgnoreCase("yes")) {
			selectForMultipleJobsCheckBox.click();
		}
		childAndDependentTaxCredit.sendKeys(map.get("childAndDependentTaxCredit").get(index));
		otherIncome.sendKeys(map.get("otherIncome").get(index));
		deductionsOverStandard.sendKeys(map.get("deductionsOverStandard").get(index));
	}





	public void addCurrentFedTaxWithholdingData_VA(int index) {
		Map<String, List<String>> map = new HashedMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataEff2020_VA");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(fedVersionSelector)).click();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedVersionSelector.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedFilingStatusSelectorEff2020.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusFilingSeparately));
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing seperately")) {
			filingStatusFilingSeparately .click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing Jointly")) {
			filingStatusFilingJointly.click();
		}else {
			filingStatusHeadOfHousehold.click();
		}
		if(map.get("MultipleJobsCheckBox").get(index).equalsIgnoreCase("yes")) {
			selectForMultipleJobsCheckBox.click();
		}
		childAndDependentTaxCredit.sendKeys(map.get("childAndDependentTaxCredit").get(index));
		otherIncome.sendKeys(map.get("otherIncome").get(index));
		deductionsOverStandard.sendKeys(map.get("deductionsOverStandard").get(index));
	}














	public void addPriorFedWithholdingData_MN(int index) {

		Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_MN");

		try {
			Thread.sleep(3000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(fedVersionSelector)).click();
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(priorTo2020)).click();
		//previousYearDefaultFilingStatusText = defaultFilingStatus.getText();
		//fedFilingStatusSelectorPrior2020.click();
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("single")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusSingle));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusSingle)).click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("married")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarried)).click();
		}else {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarrieButWithholdSingle)).click();
		}
		fedWithholdingAllowance.sendKeys(map.get("Federal Withholding Allowance").get(index));
		fedAdditionalPay.sendKeys(map.get("Additional Withholding").get(index));
		fedWithholdingExemptionSelector.click();
		if(map.get("Federal Tax Withholding exempt").get(index).equalsIgnoreCase("yes")) {
			fedWithholdingYes.click();
		}else {
			fedWithholdingNo.click();
		}
		if(map.get("Withhold tax of non resident alien").get(index).equalsIgnoreCase("yes")) {
			yesWithholdForNonResidendAlien.click();
		}else {
			noWithholdForNonResidendAlien.click();
		}
	}

	public void addCurrentFedTaxWithholdingData_MN(int index) {
		Map<String, List<String>> map = new HashedMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataEff2020_MN");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(fedVersionSelector)).click();
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedVersionSelector.click();
		fedFilingStatusSelectorEff2020.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusFilingSeparately));
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing seperately")) {
			filingStatusFilingSeparately .click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing Jointly")) {
			filingStatusFilingJointly.click();
		}else {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			filingStatusHeadOfHousehold.click();
		}
		if(map.get("MultipleJobsCheckBox").get(index).equalsIgnoreCase("yes")) {
			selectForMultipleJobsCheckBox.click();
		}
		childAndDependentTaxCredit.sendKeys(map.get("childAndDependentTaxCredit").get(index));
		otherIncome.sendKeys(map.get("otherIncome").get(index));
		deductionsOverStandard.sendKeys(map.get("deductionsOverStandard").get(index));
	}






	public void addPriorFedWithholdingData_Common(int index,String subsheetName) {

		Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", subsheetName);

		try {
			Thread.sleep(3000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(fedVersionSelector, "");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(priorTo2020)).click();
		//previousYearDefaultFilingStatusText = defaultFilingStatus.getText();
		//fedFilingStatusSelectorPrior2020.click();
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("single")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusSingle));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusSingle)).click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("married")) {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarried)).click();
		}else {
			filingStatusLink.click();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(filingStatusMarrieButWithholdSingle)).click();
		}
		fedWithholdingAllowance.sendKeys(map.get("Federal Withholding Allowance").get(index));
		fedAdditionalPay.sendKeys(map.get("Additional Withholding").get(index));
		fedWithholdingExemptionSelector.click();
		if(map.get("Federal Tax Withholding exempt").get(index).equalsIgnoreCase("yes")) {
			fedWithholdingYes.click();
		}else {
			fedWithholdingNo.click();
		}
		if(map.get("Withhold tax of non resident alien").get(index).equalsIgnoreCase("yes")) {
			yesWithholdForNonResidendAlien.click();
		}else {
			noWithholdForNonResidendAlien.click();
		}
	}

	public void addCurrentFedTaxWithholdingData_Common(int index,String subsheetName) {
		Map<String, List<String>> map = new HashedMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", subsheetName);
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(fedVersionSelector)).click();
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(effective2020)).click();
		fedVersionSelector.click();
		fedFilingStatusSelectorEff2020.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusFilingSeparately));
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing seperately")) {
			filingStatusFilingSeparately .click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing Jointly")) {
			filingStatusFilingJointly.click();
		}else {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			filingStatusHeadOfHousehold.click();
		}
		if(map.get("MultipleJobsCheckBox").get(index).equalsIgnoreCase("yes")) {
			selectForMultipleJobsCheckBox.click();
		}
		childAndDependentTaxCredit.sendKeys(map.get("childAndDependentTaxCredit").get(index));
		otherIncome.sendKeys(map.get("otherIncome").get(index));
		deductionsOverStandard.sendKeys(map.get("deductionsOverStandard").get(index));
	}



	public void addCurrentFedTaxWithholdingData_CurrentYear(int index,String subsheetName) {
		Map<String, List<String>> map = new HashedMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", subsheetName);
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		fedFilingStatusSelectorEff2020.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(filingStatusFilingSeparately));
		if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing seperately")) {
			filingStatusFilingSeparately .click();
		}else if(map.get("Fedral Filing Status").get(index).equalsIgnoreCase("Filing Jointly")) {
			filingStatusFilingJointly.click();
		}else {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			filingStatusHeadOfHousehold.click();
		}
		if(map.get("MultipleJobsCheckBox").get(index).equalsIgnoreCase("yes")) {
			selectForMultipleJobsCheckBox.click();
		}
		childAndDependentTaxCredit.sendKeys(map.get("childAndDependentTaxCredit").get(index));
		otherIncome.sendKeys(map.get("otherIncome").get(index));
		deductionsOverStandard.sendKeys(map.get("deductionsOverStandard").get(index));
	}








}
