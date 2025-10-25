package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
/**
 * This class contains all page object of payroll initializer page.
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollInitializerPageObjects extends CommonPageObjects {
	
	/**
	 * parameterized constructor of PayrollInitializerPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollInitializerPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'payrollSetup')]")
	WebElement getStartedBtn;
	
	public void navigateToPayrollSetup() {
		try {
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(getStartedBtn));
			Thread.sleep(7000);
			getStartedBtn.click();
			Thread.sleep(2000);

		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
}
