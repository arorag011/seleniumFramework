package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class contains all the page objects for Employer dashboard page of a broker.
 * 
 * @author Gaurav Arora
 *
 */
public class BrokerEmployerDashboardPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of BrokerEmployerDashboardPageObjects class.
	 * @param driver
	 */
	public BrokerEmployerDashboardPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//a[contains(@href,'manageFeatureModules')]")
	WebElement manageModulesLink;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@href,'workflow/employee')]")
	WebElement manageEmployeesLink;
	
	
	@FindBy(how = How.XPATH, using = "//span[text()='Exit Workflow']")
	WebElement exitWorkflow;
	
	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']")
	WebElement exitWorkflowConfrmPopup;
	
	@FindBy(how = How.XPATH,using = "//button[text()='Yes']")
	WebElement acceptPopup;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Back']")
	WebElement backBtn;
	
	public void navigateToManageModules() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(manageModulesLink));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(manageModulesLink)).click();
	}
	
	public void navigateToEmployeeListing() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(manageEmployeesLink));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(manageEmployeesLink)).click();
	}
	
	public void navigateBackToClientListing() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(backBtn));
		backBtn.click();
	}
	
	public void ExitFlow() {
		this.driver.navigate().refresh();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(exitWorkflow));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(exitWorkflow)).click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(exitWorkflowConfrmPopup));
		acceptPopup.click();
	}
}
