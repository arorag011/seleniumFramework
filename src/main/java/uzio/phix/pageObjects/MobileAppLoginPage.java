package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.MobileBaseClass;

public class MobileAppLoginPage extends MobileBaseClass {

	@FindBy(xpath="//android.view.ViewGroup[1]/android.widget.EditText")
	WebElement username;
	
	@FindBy(xpath = "//android.view.ViewGroup[2]/android.widget.EditText")
	WebElement password;
	
	@FindBy(xpath = "//android.view.ViewGroup[4]/android.view.ViewGroup/android.view.ViewGroup")
	WebElement loginBtn;
	
	public void Login() {
		WebDriverWait wait = new WebDriverWait(dvr, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOf(username));
		//username.click();
		username.sendKeys("ayushi1@demo.com");
		//password.click();
		password.sendKeys("Qwerty12");
		loginBtn.click();
	}
	
}
