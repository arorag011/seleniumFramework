package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;
/**
 * 
 * This class contains all the page objects of CSR Agency listing page
 * @author Gaurav Arora
 *
 */
public class CSRAgencyListingPageObjects extends BaseTestClass {

	/**
	 * Parameterized constructor of CSRAgencyListingPageObjects class.
	 * @param driver
	 */
	
	@FindBy(how = How.ID, using = "container")
	WebElement container;
	
	@FindBy(how = How.XPATH, using = "//div[text()='Search by']")
	WebElement searchDropDown;
	
	@FindBy(how = How.ID, using = "agency-name")
	WebElement searchByAgencyName;
	
	@FindBy(how = How.ID, using = "searchAgencyValueBox")
	WebElement searchAgencyBox;
	
	@FindBy(how = How.XPATH, using  = "//span[@class='icon-searchBTN']")
	WebElement searchButton;
	
	@FindBy(how = How.XPATH, using ="//a[text()='Impersonate Link']")
	WebElement impersonateAgencyLink;
	
	@Parameters("Environment")
	public void searchAgency(String Environment) throws InterruptedException {
		Thread.sleep(2000);
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(searchDropDown));
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(searchDropDown)).click();
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(searchByAgencyName)).click();
		searchAgencyBox.sendKeys(Reusables.DevPropReader("BRUserName", Environment));
		searchButton.click();
	}
	public void impersonatAgency() throws InterruptedException {
		Thread.sleep(3000);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(impersonateAgencyLink, "");
	}
}
