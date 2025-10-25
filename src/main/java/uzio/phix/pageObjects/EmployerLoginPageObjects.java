package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.Reusables;

/**
 * 
 * This class contains all the page objects of employer login page
 * 
 * @author Gaurav Arora
 *
 */
public class EmployerLoginPageObjects extends CommonPageObjects {
	
	/**
	 * Parameterized constructor of EmployerLoginPageObjects class
	 * @param driver
	 */
	public EmployerLoginPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(xpath = "//span[@class='close']")
	public WebElement closebutton;
	
	@FindBy(how = How.ID, using="email")
	WebElement authBaseduserEmail;
	
	@FindBy(how = How.ID, using ="password")
	WebElement authBasedpassword;
	
	@FindBy(how = How.ID, using = "btn-login")
	WebElement authBasedloginBtn;
	
	@FindBy(how = How.ID, using = "username")
	WebElement formBasedUserEmail;
	
	@FindBy(how = How.ID, using = "password")
	WebElement formBasedPassword;
	
	@FindBy(how = How.XPATH, using = "//input[@value='Sign In']")
	WebElement formBasedLoginBtn;
	
	@FindBy(xpath = "//label[@for='showagain']")
	public WebElement donotshowagaincb;
	
	@Parameters("Environment")
	public void openEmployerLoginPage(String Environment) {
		this.driver.get(Reusables.DevPropReader("URL", Environment)+"/employer");
	}

	public void AuthEmployer_login(String Environment) throws InterruptedException {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(authBaseduserEmail));
		authBaseduserEmail.sendKeys(Reusables.DevPropReader("EmployerUserName", Environment));
		authBasedpassword.sendKeys(Reusables.DevPropReader("EmployerPassword", Environment));
		Thread.sleep(5000);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(authBasedloginBtn, "");
		Thread.sleep(9000);
	int size=driver.findElements(By.xpath("//div[contains(.,'serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']")).size();
		
		if(size>0)
		{
			
	try {
		boolean flag=driver.findElement(By.xpath("//div[contains(.,'serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']")).isDisplayed();
		if(flag)
		{
			function.clickUsingwait(donotshowagaincb, "");
			function.clickUsingJavascript(closebutton, "close button");
			}
	} catch (Exception e) {
		
	}
		}
	
		//authBasedloginBtn.click();
	}
	public void FormEmployer_login() {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedUserEmail));
		formBasedUserEmail.sendKeys(Reusables.EmployerEmail);
		formBasedPassword.sendKeys("Qwerty@12");
		formBasedLoginBtn.click();
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		int size=driver.findElements(By.xpath("//span[@class='close']")).size();
		if(size>0)
		{
		function.clickUsingJavascript(closebutton, "close button");
		}
	}
	@Parameters("Environment")
	public void ExistingEmployerFormBasedLogin(String Environment) {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedUserEmail));
		formBasedUserEmail.sendKeys(Reusables.DevPropReader("EmployerUserName", Environment));
		formBasedPassword.sendKeys(Reusables.DevPropReader("EmployerPassword", Environment));
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(formBasedLoginBtn, "");
		//formBasedLoginBtn.click();
	int size=driver.findElements(By.xpath("//div[contains(.,'UZIO Team thanks you for the opportunity to serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']")).size();
		
		if(size>0)
		{
			
	try {
		boolean flag=driver.findElement(By.xpath("//div[contains(.,'UZIO Team thanks you for the opportunity to serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']")).isDisplayed();
		if(flag)
		{
			function.clickUsingJavascript(closebutton, "close button");
			}
	} catch (Exception e) {
		
	}
		}
	
	}
	@Parameters("Environment")
	public void ExistingEmployerAuthBasedLogin(String Environment) throws InterruptedException {
		(new WebDriverWait(driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(formBasedUserEmail));
		authBaseduserEmail.sendKeys(Reusables.DevPropReader("EmployerUserName", Environment));
		authBasedpassword.sendKeys(Reusables.DevPropReader("EmployerPassword", Environment));
		Thread.sleep(2000);
		authBasedloginBtn.click();
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		int size=driver.findElements(By.xpath("//span[@class='close']")).size();
		if(size>0)
		{
		function.clickUsingJavascript(closebutton, "close button");
		}
	}
}
