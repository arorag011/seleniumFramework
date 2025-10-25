package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 
 * This class contains all the page objecct of company earning listing page
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollCompanyEarningListPageObjects extends CommonPageObjects{

	/**
	 * 
	 * Parameterized constructor of CompanyEarningListPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollCompanyEarningListPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//a[contains (text(),'Add Earning')]")
	WebElement addEarningBtn;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@ng-click, 'performSetupCompleteAction')]")
	WebElement setupDoneBtn;
	
	@FindBy(how = How.XPATH, using = "//span[@ng-bind-html='message.detailMessage']")
	WebElement successMsg;
	
	@FindBy(how = How.XPATH, using = "//div[@role='alert']/button[@class='close']")
	WebElement closeMessage;
	
	public void addEarnings() throws InterruptedException {
		Thread.sleep(3000);
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addEarningBtn));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(addEarningBtn)).click();
	}
	public String successMessage() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(successMsg));
		String message = successMsg.getText();
		closeMessage.click();
		return(message);
	}
	
	public void doneWithTheSetup() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(setupDoneBtn));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(setupDoneBtn)).click();
	}
}	
