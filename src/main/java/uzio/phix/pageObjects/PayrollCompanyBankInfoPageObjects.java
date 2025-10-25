package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

public class PayrollCompanyBankInfoPageObjects extends CommonPageObjects{
	
	public PayrollCompanyBankInfoPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.ID, using = "routingNumber0")
	WebElement routingNumber;
	
	@FindBy(how = How.XPATH, using = "//select[@id = 'accountType0']/following-sibling::span")
	WebElement accountTypeSelector;
	
	@FindBy(how = How.XPATH, using = "//div[text()='Savings']")
	WebElement accountTypeSavings;
	
	@FindBy(how = How.XPATH, using = "//div[text()='Checking']")
	WebElement accountTypeChecking;
	
	@FindBy(how = How.ID, using = "accountNumber0")
	WebElement accountNumber;
	
	@FindBy(how = How.XPATH, using = "//select[@id = 'applicableFor0']/following-sibling::div/button")
	WebElement applicableForSelector;
	
	@FindBy(how = How.XPATH, using = "//label[text()=' Select All']")
	WebElement selectAllAccountTypes;
	
	@FindBy(how = How.XPATH, using = "//button[contains(text(),'Save')]")
	WebElement saveBtn;
	
	@FindBy(how = How.XPATH, using = "//button[contains(text(),'Update')]")
	WebElement updateBtn;
	
	@FindBy(how = How.XPATH, using = "//button[@title = 'Edit Bank Information']")
	WebElement editAccountInfobtn;
	
	public void addCompanyAccountInfo() {
		try {
		Map<String, String> map = ExcelUtils.getPayrollSetupData("PayrollSetupData","CompanyBankAccountInfo");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(routingNumber));
		Thread.sleep(5000);
		//routingNumber.click();
		routingNumber.sendKeys(map.get("RoutingNumber"));
		accountTypeSelector.click();
		if(map.get("AccountType").equalsIgnoreCase("Savings")) {
			accountTypeSavings.click();
		}else {
			accountTypeChecking.click();
		}
		accountNumber.sendKeys(map.get("AccountNumber"));
		applicableForSelector.click();
		selectAllAccountTypes.click();
		saveBtn.click();
		
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void approveBankAccountDetails() {
		try {
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(editAccountInfobtn));
			function.clickUsingJavascript(editAccountInfobtn, "");
			Thread.sleep(10000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(updateBtn)).click();
			Thread.sleep(15000);
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}
}
