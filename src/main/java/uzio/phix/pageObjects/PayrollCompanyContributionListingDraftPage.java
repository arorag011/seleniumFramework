package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
	 * @author anil.mishra
	 *
	 */
	public class PayrollCompanyContributionListingDraftPage extends CommonPageObjects{

		/**
		 * Parameterized constructor of PayrollAddContributionPageObjects class
		 * 
		 * @param WebDriver
		 */
		public PayrollCompanyContributionListingDraftPage(WebDriver driver) {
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
		
		@FindBy(xpath = "//select[@id='contributionMethodType']/following-sibling::span/span[1]")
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
				//Thread.sleep(60000);
				Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
				map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelContributions");
				if(map.get("AssignContribution").get(index).toString().equals("No"))
				{
					contributionName.sendKeys(map.get("ContributionName").get(index));
					
					if(map.get("Method").get(index).toString().equals("Formula")) 
					{
						Map<String, List<String>> deductionmap=new LinkedHashMap<String, List<String>>();
						deductionmap = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelDeductions");
					     System.out.println(deductionmap);
						/*	
						boolean flag=linktoCompanyDeductiondd.isDisplayed();
						if(flag) {
						Select select=new Select(linktoCompanyDeductiondd);
					    select.selectByVisibleText(deductionmap.get("Deduction Name").get(index).toString());
						}
						else {
						linktoCompanyDeductionddarrowLink.click();
						driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+deductionmap.get("Deduction Name").get(index).toString()+"')]")).click();
						}
						*/
						methoddArrowLink.click();
					   driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("Method").get(index).toString()+"')]")).click();
					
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
						deductionmap = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelDeductions");
						System.out.println(deductionmap);
						//boolean flag=linktoCompanyDeductiondd.isDisplayed();
						/*
						if(flag)
						{
						Select select=new Select(linktoCompanyDeductiondd);
					    select.selectByVisibleText(deductionmap.get("Deduction Name").get(index).toString());
						}
						else {
					    linktoCompanyDeductionddarrowLink.click();
						driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+deductionmap.get("Deduction Name").get(index).toString()+"')]")).click();
						}
						*/
						methoddArrowLink.click();
						Thread.sleep(3000);
						driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("Method").get(index).toString()+"')]")).click();
						amountperPaytxtbox.sendKeys(map.get("Amount Per Pay").get(index).toString());
						contributioncallNorb.click();
						
					}
					if(map.get("Method").get(index).toString().equals("% of Gross Pay")) 
					{
						 methoddArrowLink.click();
						driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("Method").get(index).toString()+"')]")).click();
						grosspaytxtbox.sendKeys(map.get("Amount Per Pay").get(index).toString());
						contributioncallNorb.click();
						
					}
					
				}
				else {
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
				linktoCompanyDeductionddarrowLink.click();
				String space=" ";
				driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("LinkedDeduction").get(index).toString()+"')][not(contains(.,'"+map.get("LinkedDeduction").get(index).toString()+""+space+"'))]")).click();
				}
				
				
				}
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				List<WebElement> list=driver.findElements(By.xpath("//select[@name ='w2BoxName']/following-sibling::span[@aria-disabled='false']"));
				int size=driver.findElements(By.xpath("//label[@for='applicableSCorpno']")).size();
				if(size>0)
				{
					driver.findElement(By.xpath("//label[@for='applicableSCorpno']")).click();	
				}
				if(list.size()>0)
				{
					function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2BoxName']/following-sibling::span")), "Clicked on W2 Box drop down");
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
					
				}
				saveAndExitBtn.click();
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
	}
