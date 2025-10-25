package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.BaseTestClass;

/**
 * This class contains all the page objects of client listing page in a broker flow.(Login as broker)
 * 
 * @author Gaurav Arora
 *
 */
public class BrokerClientListingPageObjects extends BaseTestClass {

	/**
	 * Parameterized constructor of BrokerClientListingPageObjects class.
	 * @param driver
	 */

	public String searchedEmployerEmail;
	public String alertMessage;
	
	@FindBy(how = How.XPATH, using ="//button[text()='Add Employer']")
	WebElement addEmployerBtn;

	@FindBy(how = How.XPATH, using = "//tbody/tr[@role='row']")
	WebElement firstRow;

	@FindBy(how = How.ID, using = "searchEmployers")
	WebElement searchBox;

	@FindBy(how = How.XPATH, using = "//span[@class='input-group-btn']")
	WebElement searchBtn;

	@FindBy(how = How.XPATH, using ="//div[text()='1 Result(s)']")
	WebElement waitForResultCountTo1;
	
	@FindBy(how = How.XPATH, using ="//tbody/tr[@role='row']/td[5]/a")
	WebElement searchedEmployerEmailId;

	@FindBy(how = How.XPATH, using = "//button[@class='hc-three-dots']")
	WebElement actionsBtn;

	@FindBy(how = How.XPATH, using = "//button[text()='Give Access to Employer']")
	WebElement giveAccessLink;

	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']")
	WebElement confirmationForAccessPopup;

	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']//button[text()='Yes']")
	WebElement popupAccept;

	@FindBy(how = How.XPATH, using= "//div[contains(@class, 'alert-success')]/span[@class='ng-binding']")
	WebElement accessGrantedSuccessAlert;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'viewEmployerDetails')]")
	WebElement searchedEmployerName;
	
	@FindBy(how = How.ID, using = "filterType")
	WebElement searchBy;
	
	@FindBy(how = How.XPATH, using = "//label[@for ='status_employeeName']")
	WebElement searchEmployerWithEmailId;
	
	@FindBy(how = How.XPATH, using = "//a[text()='Act on behalf of the employer']")
	WebElement impersonateEmployerBtn;
	
	public void navigateToAddEmployerPage() {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addEmployerBtn));
		addEmployerBtn.click();
	}
	
	public void SearchforClient(String email) {
		try {
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(firstRow));
			Thread.sleep(3000);
			searchBy.click();
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(searchEmployerWithEmailId));
			searchEmployerWithEmailId.click();
			searchBox.click();
			searchBox.sendKeys(email);
			searchBtn.click();
			//(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(waitForResultCountTo1));
			searchedEmployerEmail=	searchedEmployerEmailId.getText();
            Thread.sleep(3000);

		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public void EmployerProvideAccess() {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(actionsBtn)).click();
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(giveAccessLink));
		giveAccessLink.click();
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(confirmationForAccessPopup));
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(popupAccept));	
		popupAccept.click();
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(accessGrantedSuccessAlert));
		alertMessage = accessGrantedSuccessAlert.getText();
	}
	
	public void brokerImpersonatingEmployer() {
		try {
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(actionsBtn)).click();
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(impersonateEmployerBtn));
			impersonateEmployerBtn.click();
            Thread.sleep(3000);

		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	public void BrokerNavigatingEmployerDetails() {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(searchedEmployerName));
		searchedEmployerName.click();
	}
}
