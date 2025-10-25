package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.BaseTestClass;
/**
 * This class contains all the page objects of a broker's home page
 * 
 * @author Gaurav Arora
 */
public class BrokerHomePageObjects extends BaseTestClass{
	
	/**
	 * Parameterized constructor of BrokerHomePageObjects class.
	 * @param driver
	 */
	

	@FindBy(how = How.XPATH, using = "//span[@class='displayname']")
	WebElement userName;
	
	@FindBy(how = How.XPATH, using = "//div[@class='localOverlay ng-hide']")
	WebElement overlay;
	
	@FindBy(how = How.XPATH, using= "//a[contains(@href, 'clients')]")
	WebElement clientLink;
	

	public void navigateToEmployersPage() {
		
		try {
			Thread.sleep(7000);
			(new WebDriverWait(driver, Duration.ofSeconds(80))).until(ExpectedConditions.invisibilityOf(overlay));
			(new WebDriverWait(driver, Duration.ofSeconds(80))).until(ExpectedConditions.elementToBeClickable(clientLink)).click();
            Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public String getUserName() {
		(new WebDriverWait(driver, Duration.ofSeconds(80))).until(ExpectedConditions.invisibilityOf(overlay));
		return(userName.getText());
	}
}
