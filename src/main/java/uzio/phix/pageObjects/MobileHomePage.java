package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.MobileBaseClass;

public class MobileHomePage extends MobileBaseClass{


	
	@FindBy(xpath = "//*[@text='Uzio']")
	public WebElement uzioAppIcon;
	
	public void openUzioApp(){
		WebDriverWait wait = new WebDriverWait(dvr, Duration.ofSeconds(60)); 
		wait.until(ExpectedConditions.visibilityOf(uzioAppIcon));
		uzioAppIcon.click();
	}

}
