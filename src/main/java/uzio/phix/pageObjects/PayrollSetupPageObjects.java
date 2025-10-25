package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
/**
 * This class contains all the page objects of the Payroll welcome page for an employer
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollSetupPageObjects extends CommonPageObjects {

	/**
	 * Parameterized constructor of PayrollSetupPageObjects class
	 * 
	 * @param driver
	 */
	public PayrollSetupPageObjects(WebDriver driver) {
		this.driver= driver;
	}

	@FindBy(how = How.XPATH, using ="//a[contains(@href,'payrollCompanyInfo')][contains(.,'Start')]")
	WebElement enterCompanyInfoButton;

	@FindBy(how = How.XPATH, using="//a[contains(@href,'federalCompanySetup')][contains(.,'Start')]")
	WebElement enterFederalTaxInfoButton;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'stateTaxInfo')][contains(.,'Start')]")
	WebElement enterStateTaxInfoButton;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'companyEarning')][contains(.,'Start')]")
	WebElement enterCompanyLevelEarningButton;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'companyDeductionsListing')][contains(.,'Start')]")
	WebElement enterCompanyLevelDeductionButton;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'companyContributionsListing')][contains(.,'Start')]")
	WebElement enterCompanyLevelContributionButton;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'employeeListing')][contains(.,'Start')]")
	WebElement employeesPayrollSetupButton;

	@FindBy(how = How.XPATH, using = "//a[@ng-click= 'goToPayrollCalendar()'][contains(.,'Start')]")
	WebElement payrollCalendarButton;

	@FindBy(how = How.XPATH, using ="//a[contains(@href,'companyBankInfo')][contains(.,'Start')]")
	WebElement setupCompanyBankAccountButton;

	@FindBy(how = How.XPATH, using = "//li[p[contains(.,'Employees Prior Payroll')]]//a")
	WebElement priorPayRollHistoryButton;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@href, 'workerCompensation')][contains(.,'Start')]")
	WebElement workerCompBtn;
	
	@FindBy(how = How.XPATH, using = "//ul[@class='customListItemIcon customListItembox']")
	WebElement setupPageList;
	
	@FindBy(how = How.XPATH, using = "//p[text()='Company Level Deductions']/preceding-sibling::span")
	WebElement checkBox;
	
	@FindBy(how = How.XPATH, using = "//button[@class='close']")
	WebElement closeMessage;
	
	@FindBy(xpath = "//button[contains(.,'Back')]")
    public WebElement backBtn;
	@FindBy(xpath = "//span[@class='ng-binding']")
    public WebElement companyLevelEarning_hdr;
	
	@FindBy(xpath = "//a[contains(.,'Company Earnings')]")
	public WebElement companyLevelEarningLink;
	
	@FindBy(xpath = "//a[contains(.,'Contributions')]")
	public WebElement companyLevelContributionLink;
	
	
	@FindBy(xpath = "//a[contains(.,'Deductions')]")
	public WebElement companyLevelDeductionLink;
	
	
	public void clickOnEnterCompanyInfo(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterCompanyInfoButton)).click();
	}
	public void clickOnBackbutton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(backBtn)).click();
	}

	public void clickOnEnterFederalTaxInfoButton(){
		try {
			Thread.sleep(10000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterFederalTaxInfoButton)).click();
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

	public void clickOnEnterStateTaxInfoButton(){
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.clickUsingJavascript(enterStateTaxInfoButton, "");
		//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterStateTaxInfoButton)).click();
	}

	public void clickOnEnterCompanyLevelEarningButton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterCompanyLevelEarningButton)).click();
	}

	public void clickOnEnterCompanyLevelDeductionButton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterCompanyLevelDeductionButton)).click();
	}

	public void clickOnEnterCompanyLevelContribution(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(enterCompanyLevelContributionButton)).click();
	}

	public void clickOnEmployeesPayrollSetupButton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(employeesPayrollSetupButton)).click();
	}

	public void clickOnPayrollCalendarButton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(payrollCalendarButton)).click();
	}

	public void clickOnSetupCompanyBankAccountButton(){
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(setupCompanyBankAccountButton)).click();
	}

	public void clickOnPriorPayRollHistoryButton(){
		try {
			Thread.sleep(17000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(priorPayRollHistoryButton)).click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	
	}
	
	public void clickOnWorkersCompButton(){
		try {
			ApplicationCommonFunction function=new ApplicationCommonFunction();
            Thread.sleep(30000);
			int size=driver.findElements(By.xpath("(//button[contains(text(),'Cancel')])[1]")).size();
			if(size>0)
			{
			WebElement element=driver.findElement(By.xpath("(//button[contains(text(),'Cancel')])[1]"));
			function.clickUsingJavascript(element, "");
			}
			Thread.sleep(15000);
			function.clickUsingJavascript(workerCompBtn, "");
		}
			catch(Exception e)
			{
			e.printStackTrace();
		}
	}
	
	
	public boolean checkTickMarkClassName(String setupPageName) {
		boolean flag=false;
		
		  String headertext=companyLevelEarning_hdr.getText();
		  if(headertext.equalsIgnoreCase(setupPageName)) 
		  { 
			  flag = true; 
		  }
		 
		return(flag);
	}
	
	public boolean verifySetupMark(String message)
	{
		boolean flag=false;
		try {
			flag=driver.findElement(By.xpath("//li[p[contains(.,'"+message+"')]]/span[@class='icon-marketPlace-RightCheckboxCircle offsetR10 inline-block']")).isDisplayed();
		
			if(flag)
			{
				flag=true;
			}
			
		} catch (Exception e) {
			flag=false;
		}
		return flag;
		
	}
	
	public boolean verifyStateTaxInformationTrick(String message)
	{
		boolean flag=false;
		try {
			flag=driver.findElement(By.xpath("	//span[@class='icon-marketPlace-RightCheckboxCircle offsetR10 inline-block']/following-sibling::p[contains(.,'State Taxation Information')]")).isDisplayed();
		
			if(flag)
			{
				flag=true;
			}
			
		} catch (Exception e) {
			flag=false;
		}
		return flag;
		
	}
	
	public void closeMessage() {
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(closeMessage));
		//closeMessage.click();
	}
}
