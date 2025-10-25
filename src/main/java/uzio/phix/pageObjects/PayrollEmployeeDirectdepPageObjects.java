package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

public class PayrollEmployeeDirectdepPageObjects extends CommonPageObjects {

	public PayrollEmployeeDirectdepPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.XPATH, using = "//label[@for='paymentMethodDirectDeposit']")
	WebElement directDepRadioBtn;

	@FindBy(how = How.XPATH, using = "//label[@for='paymentMethodCheque']")
	WebElement checkRadioBtn;

	@FindBy(how = How.XPATH, using ="//label[@for='payDistributionMethodPercentage']")
	WebElement percentageRadioBtn;

	@FindBy(how = How.XPATH, using = "//label[@for='payDistributionMethodDollar']")
	WebElement flatDollarRadioBtn;


	@FindBy(how = How.ID, using = "routingNumber")
	WebElement routingNumber;

	@FindBy(how = How.XPATH, using = "//select[@id ='accountType']/following-sibling::span")
	WebElement accountTypeDropDown;

	@FindBy(how = How.XPATH,using = "//div[text()='Savings']")
	WebElement savingAccnt;

	@FindBy(how = How.XPATH,using = "//div[text()='Checking']")
	WebElement checkingAccnt;

	@FindBy(how = How.ID, using = "accountNumber")
	WebElement accountNumber;

	@FindBy(how = How.ID, using = "reAccountNumber")
	WebElement confirmAccntNumber;

	@FindBy(how = How.ID, using = "percentage_1")
	WebElement paycheckPercentage;

	@FindBy(how = How.XPATH, using ="//input[@name='flatDollar_1']")
	WebElement paycheckAmount;

	@FindBy(how = How.XPATH, using = "//button[text()='Save']")
	WebElement saveBtn;

	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'earnings')]")
	WebElement earningLink;
	
	@FindBy(how = How.XPATH, using = "//button[contains(@title,'Edit Payment Method Set Up')]")
	WebElement editPaymentMethod;

	public void navigateToEarnings() {
		this.driver.navigate().refresh();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(earningLink));
		earningLink.click();

	}
	public void setupPaymentMethod(int index) {
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeePaymentMethods");
			
			NewHirePayrollSavePage newhirepage=PageFactory.initElements(driver, NewHirePayrollSavePage.class);
            ApplicationCommonFunction function=new ApplicationCommonFunction();
			Thread.sleep(7000);
			function.clickUsingJavascript(newhirepage.paymentMethodSidemnuLink, "Payment Side Menu Link");

			if(map.get("Payment Method").get(index).equalsIgnoreCase("direct")) {
				Thread.sleep(7000);
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(directDepRadioBtn));
				routingNumber.sendKeys("0"+map.get("Routing number").get(index));
				Thread.sleep(5000);
				accountTypeDropDown.click();
				Thread.sleep(5000);
				if(map.get("Account Type").get(index).equalsIgnoreCase("savings")) {
					savingAccnt.click();
				}else {
					checkingAccnt.click();
				}
				accountNumber.sendKeys(map.get("Account Number").get(index));
				confirmAccntNumber.sendKeys(map.get("Account Number").get(index));	
				if(map.get("Paycheck distribution type").get(index).equalsIgnoreCase("flat dollar")) {
					flatDollarRadioBtn.click();
					(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(paycheckAmount));
					paycheckAmount.clear();
					paycheckAmount.sendKeys(map.get("Paycheck Amount").get(index));
				}else {
					paycheckPercentage.clear();
					paycheckPercentage.sendKeys(map.get("Paycheck Percentage").get(index));
				}
				saveBtn.click();
			}else {
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(checkRadioBtn));
				checkRadioBtn.click();
				saveBtn.click();
			}
			//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editPaymentMethod));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	} 	
	
	
	
	public void setupPaymentMethod_VA(int index) {
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeePaymentMethods_VA");
			if(map.get("Payment Method").get(index).equalsIgnoreCase("direct")) {
				Thread.sleep(7000);
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(directDepRadioBtn));
				routingNumber.sendKeys("0"+map.get("Routing number").get(index));
				Thread.sleep(5000);
				accountTypeDropDown.click();
				Thread.sleep(5000);
				if(map.get("Account Type").get(index).equalsIgnoreCase("savings")) {
					savingAccnt.click();
				}else {
					checkingAccnt.click();
				}
				accountNumber.sendKeys(map.get("Account Number").get(index));
				confirmAccntNumber.sendKeys(map.get("Account Number").get(index));	
				if(map.get("Paycheck distribution type").get(index).equalsIgnoreCase("flat dollar")) {
					flatDollarRadioBtn.click();
					(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(paycheckAmount));
					paycheckAmount.clear();
					paycheckAmount.sendKeys(map.get("Paycheck Amount").get(index));
				}else {
					paycheckPercentage.clear();
					paycheckPercentage.sendKeys(map.get("Paycheck Percentage").get(index));
				}
				saveBtn.click();
			}else {
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(checkRadioBtn));
				checkRadioBtn.click();
				saveBtn.click();
			}
			//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editPaymentMethod));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	} 	
	
	
	
	public void setupPaymentMethod_MN(int index) {
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeePaymentMethods_MN");
			if(map.get("Payment Method").get(index).equalsIgnoreCase("direct")) {
				Thread.sleep(7000);
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(directDepRadioBtn));
				routingNumber.sendKeys("0"+map.get("Routing number").get(index));
				accountTypeDropDown.click();
				if(map.get("Account Type").get(index).equalsIgnoreCase("savings")) {
					savingAccnt.click();
				}else {
					checkingAccnt.click();
				}
				accountNumber.sendKeys(map.get("Account Number").get(index));
				confirmAccntNumber.sendKeys(map.get("Account Number").get(index));	
				if(map.get("Paycheck distribution type").get(index).equalsIgnoreCase("flat dollar")) {
					flatDollarRadioBtn.click();
					(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(paycheckAmount));
					paycheckAmount.clear();
					paycheckAmount.sendKeys(map.get("Paycheck Amount").get(index));
				}else {
					paycheckPercentage.clear();
					paycheckPercentage.sendKeys(map.get("Paycheck Percentage").get(index));
				}
				saveBtn.click();
			}else {
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(checkRadioBtn));
				checkRadioBtn.click();
				saveBtn.click();
			}
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editPaymentMethod));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	} 	
	
	
	public void setupPaymentMethod_Common(int index,String subsheetname) {
		try {
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup",subsheetname );
			if(map.get("Payment Method").get(index).equalsIgnoreCase("direct")) {
				Thread.sleep(9000);
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(directDepRadioBtn));
				routingNumber.sendKeys("0"+map.get("Routing number").get(index));
				accountTypeDropDown.click();
				if(map.get("Account Type").get(index).equalsIgnoreCase("savings")) {
					savingAccnt.click();
				}else {
					checkingAccnt.click();
				}
				accountNumber.sendKeys(map.get("Account Number").get(index));
				confirmAccntNumber.sendKeys(map.get("Account Number").get(index));	
				if(map.get("Paycheck distribution type").get(index).equalsIgnoreCase("flat dollar")) {
					flatDollarRadioBtn.click();
					(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(paycheckAmount));
					paycheckAmount.clear();
					paycheckAmount.sendKeys(map.get("Paycheck Amount").get(index));
				}else {
					paycheckPercentage.clear();
					paycheckPercentage.sendKeys(map.get("Paycheck Percentage").get(index));
				}
				saveBtn.click();
			}else {
				(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(checkRadioBtn));
				checkRadioBtn.click();
				saveBtn.click();
			}
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editPaymentMethod));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	} 	
	
}
