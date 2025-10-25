package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.Reusables;

/**
 * 
 * This class contains all the page objects of employee listing page for a particular employees.
 * 
 * @author Gaurav Arora
 *
 */
public class EmployerEmployeesPageObjects extends CommonPageObjects {
	
	/**
	 * Parameterized constructor of EmployerEmployeesPageObjects class
	 * @param driver
	 */
	public EmployerEmployeesPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(), 'Approve Census')]//ancestor::label")
	WebElement approveCensusCheckbox;
	
	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']")
	WebElement popupToGiveAccessToEmployee;
	
	@FindBy(how = How.XPATH, using = "//button[@class='btn btn-primary continueButton']")
	WebElement giveAccessToEmployeeBtn;
	
	@FindBy(how = How.XPATH, using = "//div[@role='alert']/span[@class='icon-bulb offsetTM3 offsetR5']")
	WebElement accessProvidedConfirmation;

	@FindBy(how = How.XPATH, using = "//span[contains(@class, 'icon-ovaddEmployeeIcon')]/following-sibling::span")
	WebElement addEmployeeBtn;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Upload Census']")
	WebElement uploadEmployeeCensusBtn;
	
	@FindBy(how = How.XPATH, using ="//span[@name='employeeList']")
	WebElement browseFileBtn;
	@FindBy(how = How.ID, using = "browseField")
	WebElement fileInputLink;
	
	@FindBy(how = How.XPATH, using = "//p[text()='File selected:']")
	WebElement fileSelectedLink;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Start upload']")
	WebElement startUploadBtn;
	
	@FindBy(how = How.XPATH, using = "//div[@class='alert alert-success alertDark']")
	WebElement successMsgOnthePopup;
	
	@FindBy(how = How.XPATH, using = "(//span[@ng-switch-when='DONE'])[2]")
	WebElement successMessageOnthePage;
	
	@FindBy(how = How.XPATH, using = "//span[@class='icon-close-popup']")
	WebElement closePopup;
	
	@FindBy(how = How.XPATH, using = "//div[text()='Showing 1-4 of 4 employees']")
	WebElement tableInfo;
	
	@FindBy(how = How.XPATH, using ="//td[@class='dataTables_empty']")
	WebElement emptyEmployeeWebTable;
	
	public String successMessageOnCensusUpload;

	
	public void AddEmployees() throws InterruptedException {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addEmployeeBtn));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(uploadEmployeeCensusBtn));
		/*ExcelUtils excel = new ExcelUtils();
		excel.AddEmployeesDataToCensus();*/ // removed because we are using static census right now, but can be reused.
		uploadEmployeeCensusBtn.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(browseFileBtn));
		fileInputLink.sendKeys(Reusables.root+"/src/main/resources/Assets/Employee_Census.xlsm");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(fileSelectedLink));
		startUploadBtn.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(successMsgOnthePopup));
		closePopup.click();
		successMessageOnCensusUpload = successMessageOnthePage.getText();		
	}
}
