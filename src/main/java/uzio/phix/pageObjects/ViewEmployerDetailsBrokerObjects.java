package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 
 * This class contains all the page objects of view employer details broker page objects.
 * 
 * @author Gaurav Arora
 *
 */
public class ViewEmployerDetailsBrokerObjects extends CommonPageObjects {
	
	/**
	 * Parameterized constructor of ViewEmployerDetailsBrokerObjects class.
	 * 
	 * @param driver
	 */
	public ViewEmployerDetailsBrokerObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//div[@class='icon-client-createPackage']")
	WebElement createProposal;
	
	public void clickOnCreateProposal() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(createProposal));
		createProposal.click();
	}

}
