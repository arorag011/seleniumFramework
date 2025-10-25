package uzio.phix.pageObjects;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.MobileBaseClass;

public class MobileAppTimeTrackingPage  extends MobileBaseClass {

	@FindBy(xpath ="//[@text='Time Tracking']")
	public WebElement pageHeading;

	@FindBy(xpath ="//android.view.ViewGroup[2]/android.widget.TextView[2]")
	public WebElement date;
	
	



	public String getDate() {
		WebDriverWait wait = new WebDriverWait(dvr, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOf(date));
		return date.getText();

	}

	public static void main(String args[]) {  
		Date date = new Date();
		DateFormat dateformat = new SimpleDateFormat("EEEEE, MMM dd, yyyy");
		//date = reuse.getDateFormat(date, "EEEEE, MMM dd, yyyy");
		System.out.println(dateformat.format(date));
	}


}
