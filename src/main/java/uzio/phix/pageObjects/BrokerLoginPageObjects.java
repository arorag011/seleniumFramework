package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import uzio.phix.utilities.Reusables;
/**
 * 
 * This class contains all the page objects of broker login page.
 * 
 * @author Gaurav Arora
 *
 */
public class BrokerLoginPageObjects extends CommonPageObjects {
	
	/**
	 * Parameterize constructor of BrokerLoginPageObjects class.
	 * @param driver
	 */
	
	public  BrokerLoginPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.ID, using="username")
	WebElement formBasedEmailId;
	
	@FindBy(how = How.ID, using = "password")
	WebElement formBasedpassword;
	
	@FindBy(how = How.XPATH, using = "//input[@value='Sign In']")
	WebElement formBasedloginBtn;
	
	@FindBy(how = How.ID, using = "email")
	WebElement authBasedEmail;
	
	@FindBy(how = How.ID, using = "password")
	WebElement authBasedPassword;
	
	@FindBy(how = How.ID, using = "btn-login")
	WebElement authBasedLoginBtn;
	
	
	@Parameters("Environment")
	public void openBrokerLoginPage(String Environment) {
		this.driver.get(Reusables.DevPropReader("URL", Environment)+"/broker");
	}
	@Parameters("Environment")
	public void authBRlogin(String Environment) throws InterruptedException{
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(authBasedEmail));
		authBasedEmail.sendKeys(Reusables.DevPropReader("BRUserId", Environment));
		System.out.println(Environment+" ==Test==="+Reusables.DevPropReader("BRUserId", Environment));
		authBasedPassword.sendKeys(Reusables.DevPropReader("BRpassword", Environment));
		Thread.sleep(3000);
		authBasedLoginBtn.click();
		Thread.sleep(10000);
		
	}
	@Parameters("Environment")
	public void formBRLogin(String Environment) {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedEmailId));
		formBasedEmailId.sendKeys(Reusables.DevPropReader("BRUserId", Environment));
		formBasedpassword.sendKeys(Reusables.DevPropReader("BRpassword", Environment));
		formBasedloginBtn.click();
	}

}
