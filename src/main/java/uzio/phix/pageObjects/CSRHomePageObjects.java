package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;

/**
 * This class contains all the page objects of CSR home page
 * 
 * @author Gaurav Arora
 *
 */
public class CSRHomePageObjects extends BaseTestClass {

	
 
	@FindBy(how = How.XPATH, using = "//button[@title ='Sign Out']")
	WebElement logoutBtn;
	
	@Parameters("Environment")
	public void enterExchange(String Environment)
	{
		try {
			Thread.sleep(3000);
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@href,'"+Reusables.DevPropReader("ExchangeID", Environment)+"')]")));
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'"+Reusables.DevPropReader("ExchangeID", Environment)+"')]"))).click();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		}
	public void csrLogout() {
		try {
			Thread.sleep(3000);
			(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(logoutBtn));
			logoutBtn.click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
