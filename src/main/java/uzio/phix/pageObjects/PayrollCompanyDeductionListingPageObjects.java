package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class contains all the page objects of company level deductions listing page
 * 
 * @author gaurav.arora
 *
 */
public class PayrollCompanyDeductionListingPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of PayrollCompanyDeductionListingPageObjects class
	 * 
	 * @param webdriver
	 * 
	 */
	public PayrollCompanyDeductionListingPageObjects (WebDriver driver) {
		this.driver =  driver;
	}
	
	@FindBy(how = How.XPATH, using ="//button[text()='Add Deduction']")
	WebElement addDeductions;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@ng-click, 'markDeductionSetupCompleted')]")
	WebElement doneWithSetupBtn;
	
	@FindBy(how = How.XPATH, using = "//span[@ng-bind-html='message.detailMessage']")
	WebElement successMsg;
	
	@FindBy(how = How.XPATH, using = "//div[@role='alert']/button[@class='close']")
	WebElement closeMessage;
	
	public void addDeduction() {
		try {
			Thread.sleep(3000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addDeductions));
			Thread.sleep(1000);
			addDeductions.click();
			Thread.sleep(1000);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	public String successMessage() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(successMsg));
		String message = successMsg.getText();
		closeMessage.click();
		return(message);
	}
	
	public void doneWithDeductionSetup() {
		try {
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(doneWithSetupBtn));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(doneWithSetupBtn)).click();
		    Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
