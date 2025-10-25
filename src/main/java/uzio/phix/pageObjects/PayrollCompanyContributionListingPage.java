package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class contains all the page objects of company contribution listing page
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollCompanyContributionListingPage extends CommonPageObjects{

	/**
	 * Parameterized constructor of PayrollCompanyContributionListingPage class
	 * 
	 * @param WebDriver
	 */
	public PayrollCompanyContributionListingPage(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//button[text()='Add Contribution']")
	WebElement addContributionBtn;
	
	@FindBy(how = How.XPATH, using = "//a[contains(text(), 'Done')]")
	WebElement doneWithSetupBtn;
	
	@FindBy(how = How.XPATH, using = "//span[@ng-bind-html='message.detailMessage']")
	WebElement successMsg;
	
	@FindBy(how = How.XPATH, using = "//div[@role='alert']/button[@class='close']")
	WebElement closeMessage;
	
	@FindBy(xpath = "//a[contains(@href,'ContributionsListing')][contains(.,'Start')]")
    public WebElement contributionstartLink;	
	
	public void addContribution() {
		try {
			Thread.sleep(7000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addContributionBtn));
			addContributionBtn.click();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}
	public void contributionStartLink() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(contributionstartLink));
		contributionstartLink.click();
	}
	
	public String successMessage() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(successMsg));
		String message = successMsg.getText();
		closeMessage.click();
		return(message);
	}
	
	public void doneWithSetup() {
		try {
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(doneWithSetupBtn));
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(doneWithSetupBtn)).click();
		     Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
