package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.ExcelUtils;

public class PayrollEEStateTaxWithHoldingPage extends CommonPageObjects {

	public PayrollEEStateTaxWithHoldingPage(WebDriver driver) {
		this.driver = driver;
	}

	
	@FindBy(xpath = "//a[contains(@href,'/stateTaxWithholding/')]")
	public WebElement statetaxwithholdingLink;
	
	@FindBy(xpath = "//label[@for='worklocationSUTAExemptYes']")
	public WebElement texasstateunemploymentrb;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement yesrb;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement norb;
	
	@FindBy(xpath = "//label[@for='residencyNo']")
	public WebElement nowithholdtax_rb;
	
	/**
	 * I have added code due to this issue PHIX-65567
	 * For "Non-Residency Certificate ?" radio button set NO
	 */
	public void navigateTostatetaxwithholding() {
		
		try {
			Thread.sleep(5000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(statetaxwithholdingLink));
			Thread.sleep(3000);
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(statetaxwithholdingLink, "");
			Thread.sleep(3000);
			
			int ddsize=driver.findElements(By.xpath("//select[@name='sitW4Version']/following-sibling::span/span[1]")).size();
			if(ddsize>0)
			{
				
				driver.findElement(By.xpath("//select[@name='sitW4Version']/following-sibling::span/span[1]")).click();
				driver.findElement(By.xpath("//div[contains(text(),'Prior to 2020')]")).click();
				
			}
			int size=driver.findElements(By.xpath("//label[@for='residencyNo']")).size();
			if(size>0)
			{
			
			nowithholdtax_rb.click();
			
			}
			Thread.sleep(3000);
			int sizerb=driver.findElements(By.xpath("//label[@for='employeeWithholdingCertificateNo']")).size();

			if(sizerb>0)
			{
			
				driver.findElement(By.xpath("//label[@for='employeeWithholdingCertificateNo']")).click();
			
			}
			int yessize=driver.findElements(By.xpath("//label[@for='payHomeTaxesYes']")).size();
			if(yessize>0)
			{
			WebElement element=driver.findElement(By.xpath("//label[@for='payHomeTaxesYes']"));
			function.clickUsingJavascript(element, "");
			}
			
			/*
			int sizedd=driver.findElements(By.xpath("//select[@id='metaxWithholdingExempt']/following-sibling::span/span[1]")).size();
			if(sizedd>0)
			{
				WebElement ddarrowsit=driver.findElement(By.xpath("//select[@id='metaxWithholdingExempt']/following-sibling::span/span[1]"));
				ddarrowsit.click();
				driver.findElement(By.xpath("//li/div[contains(.,'Yes')]")).click();
			}
						
			*/
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void clickonTexasStateUnemploymentTaxYesRB() {
		
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(texasstateunemploymentrb));
		texasstateunemploymentrb.click();

	}
	
    public void clickOnsaveButton() {
    	
		try {
			Thread.sleep(5000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(savebtn));
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(savebtn, "");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
	public void stateTaxExmptOption(int index)
	{
		 Map<String, List<String>> map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "stateTaxwithholding");

		if(map.get("Texas State Unemployment Tax").get(index).equalsIgnoreCase("yes")) {
			yesrb.click();
		}else {
			norb.click();
		}
	}
	
	
	
	
	
	
	
	
}
