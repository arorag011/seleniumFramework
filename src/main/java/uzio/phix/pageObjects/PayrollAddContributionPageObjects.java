package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * 
 * This class contains all the page objects of add contribution page.
 * 
 * @author Gaurav Arora
 *
 */
public class PayrollAddContributionPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of PayrollAddContributionPageObjects class
	 * 
	 * @param WebDriver
	 */
	public PayrollAddContributionPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.ID, using = "displayName")
	WebElement contributionName;
	
	@FindBy(how = How.ID, using = "deductionLink")
	WebElement linkedDeduction;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Save and Exit']")
	WebElement saveAndExitBtn;
	
	@FindBy(name="amount_1")
	public WebElement amountperPaytxtbox;
	
	@FindBy(xpath = "//label[@for='autoAssignToEEno']")
	public WebElement contributioncallNorb;
	
	@FindBy(name="companyContri0_1")
	public WebElement formulatxtbox;
	
	@FindBy(name="employeeContri0_1")
	public WebElement deductionuptotxtbox;
	
	@FindBy(name="percentageGrossAmount_1")
	public WebElement grosspaytxtbox;
	
	@FindBy(xpath = "//span[@id='contributionMethodType-button']/span[1]")
	public WebElement methoddArrowLink;
	
	@FindBy(xpath ="//select[@id='deductionLink']")
	public WebElement linktoCompanyDeductiondd;
	
	@FindBy(id="companyContri0_1")
	public WebElement formuladeductiontxtbox;
	
	@FindBy(id="employeeContri0_1")
	public WebElement formuladeductionuptotxtbox;
	
	@FindBy(xpath = "//select[@id='deductionLink']/following-sibling::span/span[1]")
	public WebElement linktoCompanyDeductionddarrowLink;
	
	
	public void addContribution(int index) {
		try {
			//Link to Company Deduction taking time to display all value in dd
			Thread.sleep(9000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelContributions");
			if(map.get("AssignContribution").get(index).toString().equals("No"))
			{
				contributionName.sendKeys(map.get("ContributionName").get(index));
				
				if(map.get("Method").get(index).toString().equals("Formula")) 
				{
					Map<String, List<String>> deductionmap=new LinkedHashMap<String, List<String>>();
					deductionmap = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelDeductions");
					driver.findElement(By.xpath("//label[@for='linkContributionyes']")).click();
					boolean flag=linktoCompanyDeductiondd.isDisplayed();
					if(flag) {
					Select select=new Select(linktoCompanyDeductiondd);
				    select.selectByVisibleText(deductionmap.get("Deduction Name").get(index).toString());
					}
					else {
						Thread.sleep(3000);
						driver.findElement(By.xpath("//label[@for='linkContributionyes']")).click();

					linktoCompanyDeductionddarrowLink.click();
					driver.findElement(By.xpath("//div[starts-with(.,'"+deductionmap.get("Deduction Name").get(index).toString()+"')]")).click();
					}
					methoddArrowLink.click();
					Thread.sleep(3000);
				   WebElement methoddd=driver.findElement(By.xpath("//li/div[starts-with(.,'"+map.get("Method").get(index).toString()+"')][@class='ui-menu-item-wrapper']"));
				  if(map.get("Method").get(index).toString().equalsIgnoreCase("formula"))
				  {
					  
					   WebElement ddd=driver.findElement(By.xpath("//li/div[starts-with(.,'Fixed $')][@class='ui-menu-item-wrapper']"));
	  
					   Actions ac=new Actions(driver);
					   ac.moveToElement(ddd).clickAndHold(ddd).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).click().build().perform();
				  }
				  else
				  {
				   function.clickUsingJavascript(methoddd, "");
				  }
				formuladeductiontxtbox.clear();
				formuladeductiontxtbox.click();
				formuladeductiontxtbox.sendKeys(map.get("Formula").get(index).toString());
				formuladeductionuptotxtbox.clear();
				formuladeductionuptotxtbox.click();
				formuladeductionuptotxtbox.sendKeys(map.get("DeductionUpTo").get(index).toString());
				
				
				
				}
				if(map.get("Method").get(index).toString().equals("Fixed $")) 
				{
					Map<String, List<String>> deductionmap=new LinkedHashMap<String, List<String>>();
					deductionmap = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelDeductions");
					driver.findElement(By.xpath("//label[@for='linkContributionyes']")).click();

					boolean flag=linktoCompanyDeductiondd.isDisplayed();
					if(flag)
					{
					Select select=new Select(linktoCompanyDeductiondd);
				    select.selectByVisibleText(deductionmap.get("Deduction Name").get(index).toString());
					}
					else {
					Thread.sleep(3000);
				    linktoCompanyDeductionddarrowLink.click();
					driver.findElement(By.xpath("//div[starts-with(.,'"+deductionmap.get("Deduction Name").get(index).toString()+"')]")).click();
					}
					methoddArrowLink.click();
					driver.findElement(By.xpath("//div[starts-with(.,'"+map.get("Method").get(index).toString()+"')]")).click();
					amountperPaytxtbox.sendKeys(map.get("Amount Per Pay").get(index).toString());
					contributioncallNorb.click();
					
				}
				if(map.get("Method").get(index).toString().equals("% of Gross Pay")) 
				{
					 methoddArrowLink.click();
					driver.findElement(By.xpath("//div[starts-with(.,'"+map.get("Method").get(index).toString()+"')]")).click();
					grosspaytxtbox.sendKeys(map.get("Amount Per Pay").get(index).toString());
					contributioncallNorb.click();
					
				}
				
			}
			else {
				ApplicationCommonFunction function1=new ApplicationCommonFunction();
				

				WebElement yesrb=driver.findElement(By.xpath("//label[@for='linkContributionyes']"));
				function1.clickUsingJavascript(yesrb, "");
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(contributionName));
			contributionName.sendKeys(map.get("ContributionName").get(index));
			boolean flag=linkedDeduction.isDisplayed();
			if(flag)
			{
			Select deductionList = new Select(linkedDeduction);
			deductionList.selectByVisibleText(map.get("LinkedDeduction").get(index));
			}
			else
			{
				Thread.sleep(3000);
				driver.findElement(By.xpath("//label[@for='linkContributionyes']")).click();

			linktoCompanyDeductionddarrowLink.click();
			String space=" ";
			driver.findElement(By.xpath("//div[starts-with(.,'"+map.get("LinkedDeduction").get(index).toString()+"')][not(contains(.,'"+map.get("LinkedDeduction").get(index).toString()+""+space+"'))]")).click();
			}
			
			
			}
			
			List<WebElement> list=driver.findElements(By.xpath("//select[@name ='w2BoxName']/following-sibling::span[@aria-disabled='false']"));

			if(list.size()>0)
			{
				function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2BoxName']/following-sibling::span")), "Clicked on W2 Box drop down");
				Thread.sleep(5000);
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 14 - Other']")), "Selected W2 Box type");
				
			}
			int labelsize=driver.findElements(By.name("w2Label")).size();
			if(labelsize>0)
			{
				driver.findElement(By.name("w2Label")).sendKeys("Label");
			}
			saveAndExitBtn.click();
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	
	
	public void addAllSyncContribution(int index)
	{
		
		
		try {
			Actions ac=new Actions(driver);
			Thread.sleep(7000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData","CompanyLevelContributions");
			Thread.sleep(7000);
			driver.findElement(By.xpath("//label[@for='linkContributionyes']")).click();

			linktoCompanyDeductionddarrowLink.click();
			Thread.sleep(3000);
			WebElement element=driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("LinkedDeduction").get(index).toString()+"')]"));
			ac.moveToElement(element).click(element).build().perform();
			//ApplicationCommonFunction function=new ApplicationCommonFunction();
			//function.clickUsingwait(element, "");
			contributionName.sendKeys(map.get("ContributionName").get(index));
			int size=driver.findElements(By.xpath("//span[@id='contributionMethodType-button'][@aria-disabled='false']")).size();
			if(size>0)
			{
			methoddArrowLink.click();
			Thread.sleep(3000);
		 
			   WebElement ddd=driver.findElement(By.xpath("//li/div[starts-with(.,'Fixed $')][@class='ui-menu-item-wrapper']"));
                ddd.click();
				amountperPaytxtbox.sendKeys("50");

		  }
			Thread.sleep(3000);
			saveAndExitBtn.click();
			Thread.sleep(5000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
