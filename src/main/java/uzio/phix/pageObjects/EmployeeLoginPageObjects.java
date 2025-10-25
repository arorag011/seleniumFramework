package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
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
public class EmployeeLoginPageObjects extends CommonPageObjects {
	
	/**
	 * Parameterized constructor of EmployerLoginPageObjects class
	 * @param driver
	 */
	
	
	public EmployeeLoginPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	

	@FindBy(xpath = "//label[@for='showagain']")
	public WebElement donotshowagaincb;
	@FindBy(xpath = "//span[@class='close']")
	public WebElement closebutton;
	
	@FindBy(id="email")
	WebElement authBaseduserEmail;
	
	@FindBy(id="password")
	WebElement authBasedpassword;
	
	@FindBy(id = "btn-login")
	WebElement authBasedloginBtn;
	
	
	@Parameters("Environment")
	public void openemployeeLoginPage(String Environment) {
	driver.get(Reusables.DevPropReader("URL", Environment)+"/employee");	
	}
	
	@Parameters("Environment")
	public void openemployerLoginPage(String Environment) {
	driver.get(Reusables.DevPropReader("URL", Environment)+"/employer");	
	}
	
	
	@Parameters("Environment")
	public void openBrokerLoginPage(String Environment) {
	driver.get(Reusables.DevPropReader("URL", Environment)+"/broker");	
	}
	
	public void AuthEmployee_login(String Environment) throws InterruptedException {
		authBaseduserEmail.sendKeys(Reusables.DevPropReader("EmployerUserName", Environment));
		authBasedpassword.sendKeys(Reusables.DevPropReader("EmployerPassword", Environment));
		Thread.sleep(5000);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(authBasedloginBtn, "");
	}
	
	
	
	public void employeeOREmployerLoginUsingTestData(String userName,String Password) throws InterruptedException {
		authBaseduserEmail.sendKeys(userName);
		authBasedpassword.sendKeys(Password);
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
	}
	
}
