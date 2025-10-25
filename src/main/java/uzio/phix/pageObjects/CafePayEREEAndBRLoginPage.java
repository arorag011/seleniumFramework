package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class CafePayEREEAndBRLoginPage extends BaseTestClass {
	
	
	
	@FindBy(id="email")
	public WebElement usernametxtbox;
	
	@FindBy(id="password")
	public WebElement passwordtxtbox;
	
	
	@FindBy(id="btn-login")
	public WebElement loginbutton;
	
	
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void commonLoginPage(String Enviornment,String username,String password)
	{
		
		try {
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			page.ValidateBeforeloginPageHelpAndTermAndPrivacyLink();
			function.enterData(usernametxtbox, username, username);
			function.enterData(passwordtxtbox, password, password);
			function.clickUsingwait(loginbutton, "Login button");
			Thread.sleep(5000);
			getScreenshot("Login Page");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@FindBy(xpath = "//img[@src='https://app.cafepay.io/staticContent/broker/exchange/cafepay/logo.svg']")
    public WebElement cafepaybrokerportallogo;
	
	@FindBy(xpath = "//span[contains(.,'Welcome')]/span[contains(text(),'Test Broker')]")
	public WebElement brokerportalloginusernametxt;
	
	@FindBy(xpath = "//a/b[@class='caret']")
	public WebElement brokerlogooutarrowLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Log out')]")
	public WebElement brokerlogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logoutbrpagevalidation;
	public void validateBRHomePageonProd()
	{
		String oldwindow=driver.getWindowHandle();
		CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
		page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForBRAndER();
		driver.switchTo().window(oldwindow);
		function.isElementPresent(cafepaybrokerportallogo, "CafePay Logo");
		function.isElementPresent(brokerportalloginusernametxt, "Welcome Test Broker");
		function.clickUsingJavascript(brokerlogooutarrowLink ,"");
		function.clickUsingwait(brokerlogoutLink, "Logout link");
		function.isElementPresent(logoutbrpagevalidation, "Welcome to CafePay!");
		getScreenshot("Logout");
		
	}
	

	@FindBy(xpath = "//img[@src='https://app.cafepay.io/staticContent/broker/exchange/cafepay/logo.svg']")
    public WebElement cafepayERportallogo;
	
	@FindBy(xpath = "//span[contains(.,'Welcome')]/span[contains(text(),'Test Broker')]")
	public WebElement erportalloginusernametxt;
	
	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement erlogooutarrowLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Log out')]")
	public WebElement erlogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logouterpagevalidation;
	
	public void validateERHomePageonProd()
	{
		
		CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
		page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForER();
		function.isElementPresent(cafepayERportallogo, "CafePay Logo");
		function.isElementPresent(erportalloginusernametxt, "Welcome Test Broker");
		function.clickUsingwait(erlogooutarrowLink, "Employer Logout Arrow Link");
		function.clickUsingwait(erlogoutLink, "Logout link");
		function.isElementPresent(logouterpagevalidation, "Welcome to CafePay!");
		getScreenshot("Logout");
		
		
	}
	
	@FindBy(xpath = "(//img[@src='https://app.cafepay.io/staticContent/employee/exchange/cafepay/logo.svg'])[1]")
    public WebElement cafepayeeportallogo;
	
	@FindBy(xpath = "//span[contains(text(),'Jamie Tartt')][contains(text(),'Welcome')]")
	public WebElement eeportalloginusernametxt;
	
	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement eelogooutarrowLink;
	
	
	@FindBy(xpath = "//a[contains(.,'Log Out')]")
	public WebElement eelogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logouteepagevalidation;
	
	
	public void validateEEHomePageonProd()
	{
		String oldwindow=driver.getWindowHandle();
		CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
		page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForEE();
		driver.switchTo().window(oldwindow);
		function.isElementPresent(cafepayeeportallogo, "CafePay Logo");
		function.isElementPresent(eeportalloginusernametxt, "Welcome Jamie Tartt");
		function.clickUsingwait(eelogooutarrowLink, "EE Logout Arrow Link");
		function.clickUsingwait(eelogoutLink, "Logout link");
		function.isElementPresent(logouteepagevalidation, "Welcome to CafePay!");
		getScreenshot("Logout");
		
		
	}
	
	@FindBy(xpath = "//a[@href='/broker/broker/home#/clients/employers']")
	public WebElement clientLink;
	
	@FindBy(xpath = "//span[@class='caret']")
	public WebElement compnaynamearrowLink;
	
	@FindBy(xpath = "//label[@for='status_employeeName']")
	public WebElement emailNamecb;
	
	@FindBy(id="searchEmployers")
	public WebElement searchemployertxtbox;
	
	@FindBy(xpath = "//span[@class='uzlogo icn-uzio']")
	public WebElement erimpersonationlogo;
	
	@FindBy(xpath = "(//span[contains(text(),'TT')])[1]")
	public WebElement employerimpersonationusernametxt;
	
	public void validateimperdonationERHomePageonProd(String employerEmail)
	{
		
		try {
			
			function.clickUsingJavascript(clientLink, "Client Link");
			function.clickUsingJavascript(compnaynamearrowLink, "Company Name arrow Link");
			function.clickUsingwait(emailNamecb, "Email checkbox");
			function.enterDataUsingwait(searchemployertxtbox,employerEmail, ""+employerEmail+" Search Employer Textbox");
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+employerEmail+"')]]//button"));
			function.clickUsingJavascript(threedotLink, ""+employerEmail+" three dot link");
			
			WebElement actonbehalfofemployerLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+employerEmail+"')]]//button/following-sibling::ul/li/a[contains(text(),'Act on behalf of the employer')]"));
			function.clickUsingJavascript(actonbehalfofemployerLink, "Act on the Behalf of employer");
			function.isElementPresent(erimpersonationlogo, "Cafepay Logo for Employer Impersonation");
			function.isElementPresent(employerimpersonationusernametxt, "ER UserName in Home Page");
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@FindBy(xpath = "//a[@href='/employer/home#/workflow/employee/list']")
	public WebElement eeLink;
	
	@FindBy(xpath = "//button[contains(text(),'Confirm')]")
	public WebElement confirmbutton;
	
	@FindBy(xpath = "(//img[@src='https://app.cafepay.io/staticContent/employee/exchange/cafepay/logo.svg'])[1]")
	public WebElement cafepayeeimpersonationlogo;
	
	@FindBy(xpath = "//span[contains(.,'Test Broker')]")
	public WebElement brokerEEImpesonationusername;
	
	
	public void validateimperdonationEEHomePageonProd(String eeName)
	{
		
		try {
			
			function.clickUsingJavascript(eeLink, "Employeee Link");
			WebElement eeLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(eeLink, ""+eeName+" for three dot link");
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]]//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Act on behalf of the employee')]"));
			function.clickUsingJavascript(threedotLink, "Three Dot Link");
			function.clickUsingwait(confirmbutton, "Confirm Button");
			function.isElementPresent(cafepayeeimpersonationlogo, "Cafepay Logo for EE Impersonation");
			function.isElementPresent(brokerEEImpesonationusername, "Broker EE Impersonation UserName");
			WebElement eeUserName=driver.findElement(By.xpath("//div[contains(.,'You are acting as')]/strong[contains(.,'"+eeName+"')]"));
			function.isElementPresent(eeUserName, "You are acting as "+eeName+"");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
}
