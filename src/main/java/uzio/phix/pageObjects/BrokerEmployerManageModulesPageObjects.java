package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 
 * This class contains all the page objects of Manage modules of an employer
 * @author Gaurav Arora
 *
 */
public class BrokerEmployerManageModulesPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of BrokerEmployerManageModulesPageObjects class.
	 * @param driver
	 */
	public BrokerEmployerManageModulesPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//label[text()='Uzio Payroll']")
	WebElement uzioPayrollOption;
	@FindBy(how = How.XPATH, using = "//label[text()='Uzio Payroll']/input")
	WebElement uzioPayrollCheckBox;
	
	@FindBy(how = How.XPATH, using ="//button[text()='Submit']")
	WebElement submitBtn;
	
	public void providePayrollAccess() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(uzioPayrollOption));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(uzioPayrollOption)).click();
		submitBtn.click();
	}
}
