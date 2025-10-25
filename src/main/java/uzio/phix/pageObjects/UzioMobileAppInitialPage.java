package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.MobileBaseClass;

public class UzioMobileAppInitialPage extends MobileBaseClass {
	
	@FindBy(xpath = "//*[@text='Skip']")
	WebElement skipBtn;
	
	public void skipToLogin(){
		WebDriverWait wait = new WebDriverWait(dvr, Duration.ofSeconds(60)); 
		wait.until(ExpectedConditions.visibilityOf(skipBtn));
		skipBtn.click();
	}

}
