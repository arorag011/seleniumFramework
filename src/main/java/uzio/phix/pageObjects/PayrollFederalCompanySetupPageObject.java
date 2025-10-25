package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.Reusables;

/**
 * 
 * This class contains all the page objects of federal tax info while setting up payroll.
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollFederalCompanySetupPageObject extends CommonPageObjects {

	/**
	 * Parameterized constructor of FederalCompanySetupPageObject
	 * 
	 * @param driver
	 */
	public PayrollFederalCompanySetupPageObject(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.ID, using = "feinFormatted")
	WebElement ein;

	@FindBy(how = How.XPATH, using = "//input[@name = 'companyLegalName']")
	WebElement compLegalName;


	@FindBy(how = How.XPATH, using = "//button[text()='Save']")
	WebElement saveButton;

	public void addFedData(String Environment) throws InterruptedException  {
		//Map<String, String> map = new LinkedHashMap<String, String>();
		//map = ExcelUtils.getPayrollSetupData("PayrollSetupData","PayrollFederalTaxInfo");
		Thread.sleep(7000);
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(ein));
		ein.click();
		System.out.println(Integer.toString(Reusables.randomNumber));
		ein.sendKeys(Integer.toString(Reusables.randomNumber));
		compLegalName.clear();
		String ERName=Reusables.DevPropReader("EmployerUserName", Environment);
		//String empname=NewERCreationPage.employerName;
		compLegalName.sendKeys(ERName.replace("@mailinator.com", ""));
		Thread.sleep(7000);

		WebElement companytypelink=driver.findElement(By.xpath("//select[@name='companyType']/following-sibling::span/span[1]"));
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(companytypelink, "");
		WebElement nonprofit=driver.findElement(By.xpath("//li/div[contains(text(),'Non-Profit')]"));
		function.clickUsingwait(nonprofit, "");


		saveButton.click();
		int size=driver.findElements(By.xpath("//span[contains(.,'The EIN entered is associated with another client.')]")).size();
		if(size>0)
		{
			ein.sendKeys(Integer.toString(Reusables.randmon_number()));
			saveButton.click();
		}
		Thread.sleep(15000);
		WebElement element=driver.findElement(By.xpath("(//button[contains(text(),'Cancel')])[1]"));
		function.clickUsingJavascript(element, "");
	}
}
