package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class WhiteLabelCommonEREEAndBRLoginPage extends BaseTestClass {
	
	
	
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
	
	
	@FindBy(xpath = "//img[contains(@src,'logo.svg')]")
    public WebElement cafepaybrokerportallogo;
	
	@FindBy(xpath = "//span[contains(.,'Welcome')]/span[contains(text(),'automation brokerSanity')]")
	public WebElement brokerportalloginusernametxt;
	
	@FindBy(xpath = "//a/b[@class='caret']")
	public WebElement brokerlogooutarrowLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Log out')]")
	public WebElement brokerlogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logoutbrpagevalidation;
	
	public void validateBRHomePageonProd(String brName,String header)
	{
		try {
			String oldwindow=driver.getWindowHandle();
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForBRAndER();
			driver.switchTo().window(oldwindow);
			function.isElementPresent(cafepaybrokerportallogo, "BR Portal Logo");
			Thread.sleep(5000);
			WebElement brokerportalloginusernameeltxt=driver.findElement(By.xpath("//span[contains(.,'Welcome')]/span[contains(text(),'"+brName+"')]"));
			function.isElementPresent(brokerportalloginusernameeltxt, "Welcome Broker Page");
			function.clickUsingJavascript(brokerlogooutarrowLink ,"");
			function.clickUsingwait(brokerlogoutLink, "Logout link");
			WebElement headerlogout=driver.findElement(By.xpath("//h1[contains(.,'"+header+"')]"));
			function.isElementPresent(headerlogout, header);
			Thread.sleep(5000);
			getScreenshot("Logout");
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
	}
	

	@FindBy(xpath = "//div[@class='uzBrand']")
    public WebElement cafepayERportallogo;
	
	@FindBy(xpath = "//a/span[contains(text(),'UC')]")
	public WebElement erportalloginusernametxt;
	
	@FindBy(xpath = "//a[contains(@class,'caret')]")
	public WebElement erlogooutarrowLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Log Out')]")
	public WebElement erlogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logouterpagevalidation;
	
	public void validateERHomePageonProd(String header)
	{
		
		try {
			
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForER();
			Thread.sleep(7000);
			function.isElementPresent(cafepayERportallogo, "whitelabel Logo");
			function.clickUsingwait(erlogooutarrowLink, "Employer Logout Arrow Link");
			function.clickUsingwait(erlogoutLink, "Logout link");
			WebElement welcomeloginpage=driver.findElement(By.xpath("//h1[contains(.,'"+header+"')]"));
			function.isElementPresent(welcomeloginpage, ""+header+"");
			Thread.sleep(5000);
			getScreenshot("Logout");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	@FindBy(xpath = "(//img[contains(@src,'logo.svg')])[1]")
    public WebElement cafepayeeportallogo;
	
	@FindBy(xpath = "//span[contains(text(),'Eon Morgan')][contains(text(),'Welcome')]")
	public WebElement eeportalloginusernametxt;
	
	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement eelogooutarrowLink;
	
	
	@FindBy(xpath = "//a[contains(.,'Log Out')]")
	public WebElement eelogoutLink;
	
	@FindBy(xpath = "//h1[contains(.,'Welcome to CafePay!')]")
	public WebElement logouteepagevalidation;
	
	
	public void validateEEHomePageonProd(String eeName,String header)
	{
		try {
			String oldwindow=driver.getWindowHandle();
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			page.ValidateAfterloginPageHelpAndTermAndPrivacyLinkForEE();
			driver.switchTo().window(oldwindow);
			function.isElementPresent(cafepayeeportallogo, "WhiteLabel Logo");
			WebElement eewelcometext=driver.findElement(By.xpath("//span[contains(text(),'"+eeName+"')][contains(text(),'Welcome')]"));
			function.isElementPresent(eewelcometext, eeName);
			function.clickUsingwait(eelogooutarrowLink, "EE Logout Arrow Link");
			function.clickUsingwait(eelogoutLink, "Logout link");
			
			WebElement headertext=driver.findElement(By.xpath("//h1[contains(.,'"+header+"')]"));
			function.isElementPresent(headertext, header);
			Thread.sleep(5000);
			getScreenshot("Logout");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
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
	
	@FindBy(xpath = "(//span[contains(text(),'UC')])[1]")
	public WebElement employerimpersonationusernametxt;
	
	public void validateimperdonationERHomePageonProd(String companyName)
	{
		
		try {
			
			function.clickUsingJavascript(clientLink, "Client Link");
			function.clickUsingJavascript(compnaynamearrowLink, "Company Name arrow Link");
			function.clickUsingwait(emailNamecb, "Email checkbox");
			function.enterDataUsingwait(searchemployertxtbox,companyName, ""+companyName+" Search Employer Textbox");
			WebElement threedotLink=driver.findElement(By.xpath("//tr/td[a/span[contains(text(),'"+companyName+"')]]/following-sibling::td//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotLink, ""+companyName+" three dot link");
			
			WebElement actonbehalfofemployerLink=driver.findElement(By.xpath("//tr/td[a/span[contains(text(),'"+companyName+"')]]/following-sibling::td//button[@class='hc-three-dots']/following-sibling::ul/li/a[contains(text(),'Act on behalf of the employer')]"));
			function.clickUsingJavascript(actonbehalfofemployerLink, "Act on the Behalf of employer");
			function.isElementPresent(erimpersonationlogo, "Cafepay Logo for Employer Impersonation");
			WebElement erUserName=driver.findElement(By.xpath("//div[contains(.,'You are acting as')]/strong[contains(.,'"+companyName+"')]"));
			function.isElementPresent(erUserName, "You are acting as "+companyName+"");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@FindBy(xpath = "//a[@href='/employer/home#/workflow/employee/list']")
	public WebElement eeLink;
	
	@FindBy(xpath = "//button[contains(text(),'Confirm')]")
	public WebElement confirmbutton;
	
	@FindBy(xpath = "(//img[contains(@src,'logo.svg')])[1]")
	public WebElement cafepayeeimpersonationlogo;
	
	@FindBy(xpath = "//span[contains(.,'Test Broker')]")
	public WebElement brokerEEImpesonationusername;
	
	
	public void validateimperdonationEEHomePageonProd(String eeName,String erName)
	{
		
		try {
			
			function.clickUsingJavascript(eeLink, "Employeee Link");
			Thread.sleep(5000);
			WebElement eeLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(eeLink, ""+eeName+" for three dot link");
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]]//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Act on behalf of the employee')]"));
			function.clickUsingJavascript(threedotLink, "Three Dot Link");
			function.clickUsingwait(confirmbutton, "Confirm Button");
			function.isElementPresent(cafepayeeimpersonationlogo, "WhiteLabel Logo for EE Impersonation");
			
			WebElement eeUserName=driver.findElement(By.xpath("//div[contains(.,'You are acting as')]/strong[contains(.,'"+eeName+"')]/following-sibling::span[contains(.,'Client is:')]/strong[contains(.,'"+erName+"')]"));
			function.isElementPresent(eeUserName, "You are acting as "+eeName+"");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
}
