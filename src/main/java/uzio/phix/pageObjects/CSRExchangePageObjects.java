package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.BaseTestClass;

/**
 * 
 * This class contains all the page objects of Exchange details page.
 * 
 * @author Gaurav Arora
 */
public class CSRExchangePageObjects extends BaseTestClass {

	
	@FindBy(how = How.XPATH, using = "//*[@id='employer']/a")
	WebElement employerLink;
	
	@FindBy(how = How.XPATH, using ="//*[@id='agency']/a")
	WebElement agencyLink;
	
	
	
	
	public void navigateToEmployerListing() {
		
		try {
			Thread.sleep(3000);
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(employerLink));
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(employerLink)).click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void navigateToAgencyListing() {
		try {
			Thread.sleep(3000);
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(agencyLink));
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(agencyLink)).click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
