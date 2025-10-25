package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;
/**
 * 
 * This class contains all the page objects for CSR login page
 * @author Gaurav Arora
 *
 */
public class CSRLoginPageObjects extends BaseTestClass {

	
	
	@FindBy(how = How.ID, using ="username")
	WebElement CSRUserName;
	
	@FindBy(how = How.ID, using ="password")
	WebElement Password;
	
	@FindBy(how = How.ID, using ="signInButton")
	WebElement LoginBtn;
	
	@FindBy(how = How.XPATH, using ="//li[@class='userInfo']/a")
	WebElement userName;
	
	public String LoggedInuserName;
	
	@Parameters("Environment")
	public void openLoginPage(String Environment) {
	driver.get(Reusables.DevPropReader("URL", Environment)+"/exchange-admin");	
	}
	
	
	
	
	
	
	@Parameters("Environment")
	public void CSRLogin(String Environment) {
		(new WebDriverWait(driver,Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(CSRUserName));
		CSRUserName.sendKeys(Reusables.DevPropReader("CSRUserId", Environment));
		Password.sendKeys(Reusables.DevPropReader("CSRpassword", Environment));
		LoginBtn.click();
		(new WebDriverWait(driver,Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(userName));
		LoggedInuserName = userName.getText();
	}
}
