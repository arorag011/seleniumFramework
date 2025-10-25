package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PayrollEmployeeEarningSetupPageObjects extends CommonPageObjects {

	public PayrollEmployeeEarningSetupPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.XPATH, using = "//button[text()='Add Earning']")
	WebElement addEarningBtn;
	
	@FindBy(how = How.XPATH, using= "//button[text()='Back']")
	WebElement backButton;
	
	
	public void navigateToAddEarningForm() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(addEarningBtn));
		addEarningBtn.click();
	}
	
	public void backToEmployeeList() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(backButton));
		backButton.click();
	}
}
