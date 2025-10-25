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
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

/**
 * This class contains all the page objects of add deductions page objects
 * 
 * @author Gaurav Arora
 *
 */

public class PayrollAddDeductionsPageObjects extends CommonPageObjects{

	/**
	 * Parameterized constructor of PayrollAddDeductionsPageObjects class
	 * 
	 * @param driver
	 * 
	 */
	public PayrollAddDeductionsPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "//select[@id='eligibleEarning']/following-sibling::div/button/div")
	public WebElement earningeligiblearrowLink;
	
	@FindBy(xpath = "//label[contains(text(),'Overtime')][not(contains(.,'Double'))]")
	public WebElement otcb;
	@FindBy(how = How.ID, using = "masterDeduction-button")
	WebElement deductionType;

	@FindBy(how = How.ID, using = "deductionDisplayName")
	WebElement deductionName;

	@FindBy(how = How.ID, using = "deductionPriority")
	WebElement deductionPriority;

	@FindBy(how = How.XPATH, using="//label[@for ='syncFromBenefitno']")
	WebElement autoSyncNo;

	@FindBy(how = How.XPATH, using = "//label[@for ='syncFromBenefityes']")
	WebElement autoSyncYes;

	@FindBy(xpath = "//span[@id='deductionMethod-button']/span[1]")
	WebElement methodDropDown;

	@FindBy(how = How.XPATH, using  = "//label[@for='autoAssignToEEyes']")
	WebElement assignToEmployeesYes;

	@FindBy(how = How.XPATH, using = "//label[@for='autoAssignToEEno']")
	WebElement assignToEmployeesNo;
	
	@FindBy(how = How.ID, using = "percentageAmount_1")
	WebElement percentageInput;
	
	@FindBy(how=How.XPATH, using ="//input[@name='amount_1']")
	WebElement flatDollarInput;
	
	@FindBy(how = How.XPATH, using = "//button[text()='Save and Exit']")
	WebElement saveAndExitBtn;

	@FindBy(xpath = "//span[@id='masterDeductionTypeList-button']/span[1]")
	public WebElement deductypetypearrowLink;
	
	@FindBy(xpath = "//label[@for='arrearsApplicableNo']")
	public List<WebElement> arrearsnorb;

	/**
	 * 
	 * This method is used only to add deduction which can be auto synced.
	 * 
	 * @param index
	 * @throws InterruptedException 
	 */
	
	
	public void addDeduction(int index) {

		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
			Thread.sleep(7000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelDeductions");
			(new WebDriverWait(this.driver, Duration.ofSeconds(30))).until(ExpectedConditions.visibilityOf(deductionType));
			function.clickUsingJavascript(deductionType, "");
			Thread.sleep(7000);
			driver.findElement(By.xpath("//div[starts-with(.,'"+map.get("Master Deductions List").get(index)+"')]")).click();
			if(map.get("Auto Sync").get(index).toString().equals("No"))
			{
				
				if(map.get("Master Deductions List").get(index).equals("Other")) {
				deductypetypearrowLink.click(); 
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[starts-with(.,'"+map.get("Deduction Type").get(index)+"')]")).click();
				//GA- A new mandatory field has been added. i.e. W2 Box.
				function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
				
				}
				Thread.sleep(15000);
				driver.findElement(By.id("deductionDisplayName")).clear();
				driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
				//deductionPriority.clear();
				//deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
					methodDropDown.click();
					Thread.sleep(7000);
					driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Method").get(index)+"')]")).click();
					if(map.get("Method").get(index).equalsIgnoreCase("Fixed")) {
						flatDollarInput.sendKeys(map.get("Amount Per Pay").get(index));
					}else {
						percentageInput.sendKeys(map.get("Amount Per Pay").get(index));
					}
					if(map.get("Assign to employees").get(index).equalsIgnoreCase("Yes")) {
						assignToEmployeesYes.click();
					}else {
						assignToEmployeesNo.click();
					}
					WebElement element=driver.findElement(By.id("w2Label"));
					function.enterData(element, "Test", "w2 box");
				}
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("No")) {
					
					int noradioBtnsize=driver.findElements(By.xpath("//label[contains(.,'No')]/input[@name='syncFromBenefit']")).size();
					if(noradioBtnsize>0)
					{
						driver.findElement(By.xpath("//label[contains(.,'No')]/input[@name='syncFromBenefit']")).click();
					}
					methodDropDown.click();
					driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Method").get(index)+"')]")).click();

					if(map.get("Method").get(index).equalsIgnoreCase("Fixed")) {
						flatDollarInput.sendKeys(map.get("Amount Per Pay").get(index));
					}else {
						percentageInput.sendKeys(map.get("Amount Per Pay").get(index));
					}
					if(map.get("Assign to employees").get(index).equalsIgnoreCase("Yes")) {
						assignToEmployeesYes.click();
					}else {
						assignToEmployeesNo.click();
					}
					
				}	
			}
			else
			{
				Thread.sleep(2000);
				driver.findElement(By.id("deductionDisplayName")).clear();
				driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
				//deductionPriority.clear();
				//deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
					methodDropDown.click();
					driver.findElement(By.xpath("//li[contains(text(),'"+map.get("Method").get(index)+"')]")).click();
					//GA- A new mandatory field has been added. i.e. W2 Box.
					function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
					function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
					
					if(map.get("Method").get(index).equalsIgnoreCase("Fixed")) {
						flatDollarInput.sendKeys(map.get("Amount Per Pay").get(index));
						
					}else {
						percentageInput.sendKeys(map.get("Amount Per Pay").get(index));
					}
					if(map.get("Assign to employees").get(index).equalsIgnoreCase("Yes")) {
						assignToEmployeesYes.click();
					}else {
						assignToEmployeesNo.click();
					}
					
				}
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("No")) {
					autoSyncNo.click();
					methodDropDown.click();
					driver.findElement(By.xpath("//li[contains(text(),'"+map.get("Method").get(index)+"')]")).click();
					if(map.get("Method").get(index).equalsIgnoreCase("Fixed")) {
						flatDollarInput.sendKeys(map.get("Amount Per Pay").get(index));
					}else {
						percentageInput.sendKeys(map.get("Amount Per Pay").get(index));
					}
					if(map.get("Assign to employees").get(index).equalsIgnoreCase("Yes")) {
						assignToEmployeesYes.click();
					}else {
						assignToEmployeesNo.click();
					}
					
				}
			}
			List<WebElement> list=driver.findElements(By.id("w2Label"));
			if(list.size()>0)
			{
			WebElement element=driver.findElement(By.id("w2Label"));
			boolean flag=element.isDisplayed();
			if(flag)
			{
			function.enterData(element, "Test", "w2 box");
			}
			}
			if(map.get("OT").get(index).equalsIgnoreCase("Yes")) {
				
				function.clickUsingJavascript(earningeligiblearrowLink, "Eligible earning Arrow link");
				function.clickUsingJavascript(otcb, "OT checkbox");
				function.clickUsingJavascript(earningeligiblearrowLink, "Eligible earning Arrow link");
				Thread.sleep(5000);

			
			}
			
			if(arrearsnorb.size()>0)
			{
			WebElement arrearnobutton=driver.findElement(By.xpath("//label[@for='arrearsApplicableNo']"));
			function.clickUsingJavascript(arrearnobutton, "No radio button for arrear");
			}
			saveAndExitBtn.click();
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	
	
	
	public void addAllSyncDeduction(int index)
	{
		
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
			
			Thread.sleep(7000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData","CompanyLevelDeductions");
			(new WebDriverWait(this.driver, Duration.ofSeconds(30))).until(ExpectedConditions.visibilityOf(deductionType));
			Thread.sleep(2000);
			function.clickUsingJavascript(deductionType, "");
			Thread.sleep(2000);
			WebElement deductionnamelink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("Master Deductions List").get(index)+"')]"));
			function.scrollIntoElement(deductionnamelink, "");
			function.clickUsingwait(deductionnamelink, "");
			Thread.sleep(2000);
			driver.findElement(By.id("deductionDisplayName")).clear();
			driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
			//deductionPriority.clear();
			//deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
			if(map.get("Master Deductions List").get(index).equals("Flexible Spending Account (FSA) Pre-tax"))
			{
			WebElement element=driver.findElement(By.id("w2Label"));
			function.enterData(element, "Test", "w2 box");
			}
			Thread.sleep(3000);
			List<WebElement> element=driver.findElements(By.xpath("//label[@for='arrearsApplicableNo']"));
			if(element.size()>0)
			{
			function.clickUsingJavascript(element.get(0), "");
			}
			
			int sizemethod=driver.findElements(By.xpath("//span[@id='deductionMethod-button'][@aria-disabled='false']/span[1]")).size();
			if(sizemethod>0)
			{
			methodDropDown.click();
			driver.findElement(By.xpath("//div[contains(text(),'Fixed $')]")).click();
			//GA- A new mandatory field has been added. i.e. W2 Box.
			function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
			//function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
			
				flatDollarInput.sendKeys("100");
				assignToEmployeesNo.click();
			}
			saveAndExitBtn.click();
			Thread.sleep(5000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	
	
	
}
