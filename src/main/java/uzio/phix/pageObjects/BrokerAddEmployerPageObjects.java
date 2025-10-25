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
 * This class contains all the page objects of add employer as broker page.
 * @author Gaurav Arora
 *
 */
public class BrokerAddEmployerPageObjects extends CommonPageObjects {
	
	/**
	 * Parameterized constructor of BrokerAddEmployerPageObjects class.
	 * @param driver
	 */
	public BrokerAddEmployerPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.companyName']")
	WebElement employerName;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.sic']")
	WebElement employerSic ;

	@FindBy(how = How.XPATH, using = "//a[@title = 'STEEL FOUNDRIES, NEC (3325)']")
	WebElement employerSelectSic;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.currentFullTimeEmployees']")
	WebElement employerStrength ;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.address.zip']")
	WebElement employerZip;

	@FindBy(how = How.XPATH, using = "//*[@id='ui-id-2067-button']/span[@class='ui-selectmenu-text']")
	WebElement employerCountyAutoSelect;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.firstName']")
	WebElement employerFirstName;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.lastName']")
	WebElement employerLastName;

	@FindBy(how = How.XPATH, using = "//input[@name ='employer.emailId']")
	WebElement employerEmailId;

	@FindBy(how = How.XPATH, using = "//button[text()='Add to Client List']")
	WebElement addEmployerButton;

	@FindBy(how = How.XPATH, using = "//div[@class='modal-content']")
	WebElement popup;

	@FindBy(how = How.XPATH, using = "//button[text()='Ok']")
	WebElement popupOkBtn;

	@FindBy(how = How.XPATH, using = "//button[contains(@href, 'addEmployer')]")
	WebElement enterManuallyBtn;

	public void addEmployer() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(enterManuallyBtn));
		enterManuallyBtn.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(employerName));
		employerName.sendKeys(Reusables.compName+" company");
		employerSic.sendKeys("ST");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(employerSelectSic));
		employerSelectSic.click();
		employerStrength.sendKeys("100");
		employerZip.click();
		employerZip.sendKeys("20001");
		employerFirstName.click();
		employerFirstName.sendKeys("test");
		employerLastName.sendKeys("employer");
		employerEmailId.sendKeys(Reusables.EmployerEmail);
		addEmployerButton.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(popup));
		popupOkBtn.click();
	}

}
