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
 * @author anil.mishra
 *
 */

public class PayrollAddDeductionsDraftPage extends CommonPageObjects{

	/**
	 * Parameterized constructor of PayrollAddDeductionsPageObjects class
	 * 
	 * @param driver
	 * 
	 */
	public PayrollAddDeductionsDraftPage(WebDriver driver) {
		this.driver = driver;
	}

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

	@FindBy(xpath = "//select[@id='deductionMethod']/following-sibling::span/span[1]")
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

	@FindBy(xpath = "//select[@name='masterDeductionTypeList']/following-sibling::span/span[1]")
	public WebElement deductypetypearrowLink;
	
	@FindBy(id="garnishmentType")
	public WebElement garnishmenttypedd;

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
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","CompanyLevelDeductions");
			(new WebDriverWait(this.driver, Duration.ofSeconds(30))).until(ExpectedConditions.visibilityOf(deductionType));
			deductionType.click();
			driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("Master Deductions List").get(index)+"')]")).click();
			if(map.get("Auto Sync").get(index).toString().equals("No"))
			{
				if(map.get("Master Deductions List").get(index).equals("Other")) {
				deductypetypearrowLink.click(); 
				Thread.sleep(3000);
				driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[starts-with(text(),'"+map.get("Deduction Type").get(index)+"')]")).click();
				//GA- A new mandatory field has been added. i.e. W2 Box.
				function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
				
				}
				
				
				
				Thread.sleep(3000);
				driver.findElement(By.id("deductionDisplayName")).clear();
				driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
				//deductionPriority.clear();
				//deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				
				if(map.get("Master Deductions List").get(index).equals("Garnishment")) {
					
					function.selectDropDownValue(garnishmenttypedd, "Child Support Order", "Garnishment type dropdown");
					
					
					}
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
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
				Thread.sleep(2000);
				deductionPriority.clear();
				deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
					methodDropDown.click();
					driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Method").get(index)+"')]")).click();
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
			
			int arrearsize=driver.findElements(By.xpath("//label[@for='arrearsApplicableNo']")).size();
			
			if(arrearsize>0)
			{
				driver.findElement(By.xpath("//label[@for='arrearsApplicableNo']")).click();
			}
			
			saveAndExitBtn.click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void addDeductionGarnishment(int index) {

		ApplicationCommonFunction function=new ApplicationCommonFunction();
		try {
			Thread.sleep(7000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","GarnishmentDeductions");
			deductionType.click();
			driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("Master Deductions List").get(index)+"')]")).click();
			if(map.get("Auto Sync").get(index).toString().equals("No"))
			{
				if(map.get("Master Deductions List").get(index).equals("Other")) {
				deductypetypearrowLink.click(); 
				Thread.sleep(3000);
				driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[starts-with(.,'"+map.get("Deduction Type").get(index)+"')]")).click();
				//GA- A new mandatory field has been added. i.e. W2 Box.
				function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
				
			}
				
				
				
				Thread.sleep(3000);
				driver.findElement(By.id("deductionDisplayName")).clear();
				driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
                 
				deductionPriority.clear();
				deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				
				
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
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
            if(map.get("Master Deductions List").get(index).equals("Garnishment")) {
					

            	WebElement element=driver.findElement(By.xpath("//span[@id='garnishmentType-button']/span[1]"));
            	function.clickUsingJavascript(element, "Garnishment Type Dropdown");
            	driver.findElement(By.xpath("//div[contains(text(),'Child Support Order')]")).click();
            	
					
			}
				driver.findElement(By.id("deductionDisplayName")).clear();
				driver.findElement(By.id("deductionDisplayName")).sendKeys(map.get("Deduction Name").get(index));
				//deductionPriority.clear();
				//deductionPriority.sendKeys(map.get("Deduction Priority").get(index));
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("NA")) {
					methodDropDown.click();
					driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Method").get(index)+"')]")).click();
					//GA- A new mandatory field has been added. i.e. W2 Box.
					//function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2Box']/following-sibling::span")), "Clicked on W2 Box drop down");
					//function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");
					
					if(map.get("Method").get(index).equalsIgnoreCase("Fixed")) {
						flatDollarInput.sendKeys(map.get("Amount Per Pay").get(index));
						
					}else {
						percentageInput.sendKeys(map.get("Amount Per Pay").get(index));
					}
					if(map.get("Assign to employees").get(index).equalsIgnoreCase("Yes")) {
						assignToEmployeesYes.click();
					}else {
						//assignToEmployeesNo.click();
					}
					
				}
				if(map.get("Auto Sync").get(index).equalsIgnoreCase("No")) {
					autoSyncNo.click();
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
			
			int arrearssize=driver.findElements(By.xpath("//label[@for='arrearsApplicableNo']")).size();
			if(arrearssize>0)
			{
				driver.findElement(By.xpath("//label[@for='arrearsApplicableNo']")).click();
			}
			saveAndExitBtn.click();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
}
