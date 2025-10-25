package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.Reusables;
/**
 * 
 * This class contains all the page objects of CSR employer listing page.
 * 
 * @author Gaurav Arora
 *
 */
public class CSREmployerListingPageObjects extends CommonPageObjects {

	/**
	 * 
	 * Parameterized constructor of CSRTeamAdminExchangePageObjects class.
	 * 
	 * @param driver
	 * 
	 */
	
	public CSREmployerListingPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using="//h2[@class='tableHead']")
	WebElement pageHeading;
	
	@FindBy(how = How.ID, using = "searchByDropdown")
	WebElement searchDropDown;
	
	@FindBy(how = How.ID, using = "companyName")
	WebElement searchByCompanyName;
	
	@FindBy(how = How.ID, using = "search_box")
	WebElement searchEmployerBox;
	
	@FindBy(how = How.ID, using  = "searchEmployers")
	WebElement searchButton;
	
	@FindBy(how = How.XPATH, using ="//a[text()='Impersonate Link']")
	WebElement impersonateEmployerLink;
	
	@FindBy(how = How.XPATH, using = "///div[contains(@class, ' alert-relative')]/strong")
	WebElement impersonationAlert;
	
	public String companyname;
	
	public void searchEmployer() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(searchDropDown));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(searchDropDown)).click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(searchByCompanyName)).click();
		searchEmployerBox.sendKeys(Reusables.compName+" company");
		searchButton.click();
	}
	
	
	
	public void impersonateEmployer() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='"+Reusables.compName+" company"+"']")));
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(impersonateEmployerLink)).click();
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(impersonationAlert));
		companyname = impersonationAlert.getText();
		
	}
}