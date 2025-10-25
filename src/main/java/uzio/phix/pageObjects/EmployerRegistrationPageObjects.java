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
 * This class contains all the page objects of Employer registration page.
 * @author Gaurav Arora
 *
 */
public class EmployerRegistrationPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of EmployerRegistrationPageObjects class
	 * @param driver
	 */
	public EmployerRegistrationPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.ID, using ="userId")
	WebElement formBasedUserEmail;
	
	@FindBy(how = How.ID, using = "password")
	WebElement formBasedPassword;
	
	@FindBy(how = How.ID, using ="confirmPassword")
	WebElement formBasedCnfrmPswd;
		
	@FindBy(how = How.ID, using = "create_account")
	WebElement formBasedRegisterBtn;
	
	@FindBy(how = How.ID, using = "emailId")
	WebElement formBasedEmailId;
	
	@FindBy(how = How.XPATH, using = "//input[@name='emailId']")
	WebElement authBasedUserEmail;
	
	@FindBy(how = How.XPATH, using = "//input[@name='password']")
	WebElement authBasedPassword;
	
	@FindBy(how = How.XPATH, using = "//input[@name='confirmPassword']")
	WebElement authBasedCnfrmPassword;
	
	@FindBy(how = How.XPATH, using = "//input[@value='Register as Employer']")
	WebElement authBasedRegisterButton;
	
	@FindBy(how = How.ID, using = "conditions")
	WebElement authBasedTnCCheckBox; 
	
	@FindBy(how = How.XPATH, using = "//p[@class='lead offsetB5  grayText']")
	WebElement successMessageBlock;

	@FindBy(how = How.ID, using = "signupForm")
	WebElement formBasedSignUpForm;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Create Account']")
	WebElement formBasedCreateAccountButton;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Skip the tour']")
	WebElement skipTheTourButton;
	

	
	public String successfulRegistrationMessage;
	public String fetchedEmailId;
	
	
	public void openRegistrationPage(String URL) {
		this.driver.get(URL);
	}
	/**
	 * 
	 * @return user email id
	 */
	public String getUserEmail() {
		return(authBasedUserEmail.getAttribute("value"));
	}
	
	public void authBasedRegisterEmployer() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(authBasedPassword));
		authBasedPassword.sendKeys("Qwerty@12");
		authBasedCnfrmPassword.sendKeys("Qwerty@12");
		authBasedTnCCheckBox.click();
		authBasedRegisterButton.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(successMessageBlock));
		successfulRegistrationMessage = successMessageBlock.getText();
		
	}	
	public void formBasedRegistration() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedUserEmail));
		formBasedUserEmail.sendKeys(Reusables.EmployerEmail);
		formBasedPassword.sendKeys("Qwerty@12");
		formBasedCnfrmPswd.sendKeys("Qwerty@12");
		formBasedRegisterBtn.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedSignUpForm));
		fetchedEmailId  = formBasedEmailId.getAttribute("value");
		formBasedCreateAccountButton.click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(skipTheTourButton));
		skipTheTourButton.click();
	}
}
