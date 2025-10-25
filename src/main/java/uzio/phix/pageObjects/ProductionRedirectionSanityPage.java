package uzio.phix.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class ProductionRedirectionSanityPage extends BaseTestClass {


	@FindBy(xpath = "//a[@class='ekit-menu-nav-link menu-link'][contains(.,'Login')]")
	public WebElement loginLink;
	
	@FindBy(xpath = "//li[@class='nav-item']/a[contains(text(),'Broker')]")
	public WebElement brokerLink;
	
	@FindBy(xpath = "//li[@class='nav-item']/a[contains(text(),'Employer')]")
	public WebElement employerLink;
	
	@FindBy(xpath = "//li[@class='nav-item']/a[contains(text(),'Employer')]/../following-sibling::li/a")
	public WebElement employeeLink;
	
	@FindBy(xpath = "//header[@role='banner'][h1[contains(text(),'Welcome to UZIO!')]]/p[contains(text(),'Login as')][span[contains(text(),'Broker')]]")
	public WebElement brokerheadertxt;
	
	@FindBy(xpath = "//header[@role='banner'][h1[contains(text(),'Welcome to UZIO!')]]/p[contains(text(),'Login as')][span[contains(text(),'Employer')]]")
	public WebElement employerheadertxt;
	
	@FindBy(xpath = "//header[@role='banner'][h1[contains(text(),'Welcome to UZIO!')]]/p[contains(text(),'Login as')][span[contains(text(),'Employee')]]")
	public WebElement employeeheadertxt;
	
	
	
	
	
	
	
	
	
	
	
	

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void checkBrokerPortalRedirection()
	{
		
		try {
			
			driver.get("https://www.uzio.com/");
	       	function.moveToElement(loginLink, "Uzio Login Link");
	       	function.clickUsingJavascript(brokerLink, "Broker Link");
			function.isElementPresent(brokerheadertxt, "Login As Broker");
			getScreenshot("Broker");
			CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
			cppage.validateForgotpasswordLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	public void checkemployerPortalRedirection()
	{
		
		try {
			
			driver.get("https://www.uzio.com/");
	       	function.moveToElement(loginLink, "Uzio Login Link");
	       	function.clickUsingJavascript(employerLink, "Employer Link");
			function.isElementPresent(employerheadertxt, "Login as Employer");
			getScreenshot("Employer");
			CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
			cppage.validateNeedHelpLogginginLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	public void checkEmployeePortalRedirection()
	{
		
		try {
			
			driver.get("https://www.uzio.com/");
	       	function.moveToElement(loginLink, "Uzio Login Link");
	       	function.clickUsingJavascript(employeeLink, "Employee Link");
			function.isElementPresent(employeeheadertxt, "Login as Employee");
			getScreenshot("Employee");
			CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
			cppage.validateNeedHelpLogginginLink();
			//cppage.validateSupportButton();
			cppage.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}

}
