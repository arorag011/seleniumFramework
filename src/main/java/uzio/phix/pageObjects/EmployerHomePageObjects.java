package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;

/**
 * 
 * This class contains all the page objects of an employer's home page.
 * 
 * @author Gaurav Arora
 */
public class EmployerHomePageObjects extends CommonPageObjects {

	/**
	 * Parametarized constructor of EmployerHomePageObjects object class.
	 * @param Webdriver webdriver instance of test class
	 */
	public EmployerHomePageObjects(WebDriver driver){
		this.driver = driver;
	}

	@FindBy (how = How.XPATH, using = "//button[@value='Submit']")
	WebElement updateAccountBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Skip the tour']")
	WebElement skipTourBtn;

	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'employee/list')]")
	WebElement employeesMenuLink;

	@FindBy(xpath = "//a[span[contains(text(),'Payroll')]]")
	WebElement payrollMenuLink;
	
	@FindBy(xpath = "//a/span[contains(text(),'Payroll')]")
	WebElement payrollmainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll Setup')][contains(@href,'payrollInitializer')]")
	WebElement payrollsetuplink;

	@FindBy(how = How.ID, using = "navbar")
	WebElement navigationBar;

	@FindBy(how = How.XPATH, using = "//span[text()='Exit Workflow']")
	WebElement exitWorkFlow;
	
	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']")
	WebElement exitWorkflowConfrmPopup;
	
	@FindBy(how = How.XPATH,using = "//button[text()='Yes']")
	WebElement acceptPopup;
    @FindBy(xpath = "//button[contains(.,'Back')]")
    public WebElement back_button;

	/**
	 * This method is called when we are using auth based server
	 * 
	 */
	public void skipToHome() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(updateAccountBtn));
		updateAccountBtn.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(skipTourBtn));
		skipTourBtn.click();
	}
	public void navigateToEmployeeLisiting() throws InterruptedException {
		Thread.sleep(1000);
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(employeesMenuLink));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(employeesMenuLink)).click();
	}
	public void navigateToPayrollInitializer() throws InterruptedException {
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollmainMenuLink, "Payroll main menu link");
		Thread.sleep(3000);
		function.clickUsingJavascript(payrollsetuplink, "Payroll main menu link");
		Thread.sleep(3000);
	}
	public void exit() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(exitWorkFlow));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(exitWorkFlow)).click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(exitWorkflowConfrmPopup));
		acceptPopup.click();
	}
}
