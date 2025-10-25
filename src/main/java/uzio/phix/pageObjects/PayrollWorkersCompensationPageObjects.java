package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;

public class PayrollWorkersCompensationPageObjects extends CommonPageObjects{

	public  PayrollWorkersCompensationPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//a[contains(text(), 'Done')]")
	WebElement doneWithSetupBtn;
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void clickOnDoneWithSetup() {
		try {
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(doneWithSetupBtn));
			function.clickUsingJavascript(doneWithSetupBtn, "");
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
}
