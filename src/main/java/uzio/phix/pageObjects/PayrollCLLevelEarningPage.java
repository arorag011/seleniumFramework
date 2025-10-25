package uzio.phix.pageObjects;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollCLLevelEarningPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(@href,'Earning')]")
	public WebElement companyearningLink;

	@FindBy(xpath = "//a[contains(.,'Add Earning')]")
	public WebElement addearningBtn;

	@FindBy(id="earningType")
	public WebElement earningTypedd;

	@FindBy(name="earningName")
	public WebElement earningNametxtbox;

	@FindBy(name="displayOrder")
	public WebElement displayOrderTxtbox;

	@FindBy(xpath = "//label[@for='Yes_paidEarning']")
	public WebElement paidearningRb;

	@FindBy(xpath = "//label[@for='Yes_frequentlyUsed']")
	public WebElement frequentlyusedearningRb;

	@FindBy(xpath = "//label[@for='Yes_timeBounded']")
	public WebElement hourlyBasedearningRb;

	@FindBy(name="wageDeterminationFactor")
	public WebElement ratedeterminefactordd;

	@FindBy(xpath = "//div[label[contains(.,'Rate')]]//input[@type='text']")
	public WebElement rateTxtbox;

	@FindBy(xpath = "//label[@for='Yes_disposable']")
	public WebElement yesdisposableRb;

	@FindBy(xpath = "//label[@for='No_disposable']")
	public WebElement nodisposableRb;

	@FindBy(name="taxabilityType")
	public WebElement taxableTypedd;

	@FindBy(xpath = "//button[contains(.,'Save & Exit')]")
	public WebElement saveexitbtn;

	@FindBy(xpath = "//span[@id='earningType-button']/span[1]")
	public WebElement earningtpearrowLink;

	@FindBy(xpath = "//select[@name='wageDeterminationFactor']/following-sibling::span/span[1]")
	public WebElement ratedeterfactorarrowLink;;

	@FindBy(xpath = "//select[@name='taxabilityType']/following-sibling::span/span[1]")
	public WebElement taxabilitytypearrowLink;

	@FindBy(xpath = "//select[@name='w2box']")
	public WebElement w2Box;





	public boolean addEarningCLLevel() {

		ApplicationCommonFunction function=new ApplicationCommonFunction();
		boolean flag=false;
		try {
			NewUIUXPayrollPage page = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			//Adding Deduction at EE level
			Thread.sleep(7000);
			page.payrollSetup();
			page.clickOnCompanyEarning();
			Thread.sleep(7000);


			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelEarningAfterPayroll");                                                                            
			int totalearning = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelEarningAfterPayroll").get("Earning Type").size();
			for(int i=0;i<totalearning;i++)
			{
				Thread.sleep(7000);
				  function.moveToElement(addearningBtn, "");
				function.clickUsingJavascript(addearningBtn,"add earning Button");
				Thread.sleep(5000);
				if(i==0 || i==1)
				{
                    function.moveToElement(earningtpearrowLink, "");
					function.clickUsingJavascript(earningtpearrowLink, "Earning Type dropdown");
					Thread.sleep(3000);
					function.clickUsingwait(driver.findElement(By.xpath("//ul[@id='earningType-menu'][@aria-hidden='false']/li[starts-with(.,'"+map.get("Earning Type").get(i).toString()+"')]")), sysdate);
					//driver.findElement(By.xpath("//ul[@id='earningType-menu'][@aria-hidden='false']/li[starts-with(.,'"+map.get("Earning Type").get(i).toString()+"')]")).click();
					//function.selectDropDownValue(earningTypedd, map.get("Earning Type").get(i).toString(), "Earning Type dropdown");
					function.enterData(earningNametxtbox, map.get("Earning Name").get(i).toString(), "Earning Name Textbox");
					function.enterData(displayOrderTxtbox, map.get("Display Order").get(i).toString(), "Display Order Textbox");
					function.clickUsingJavascript(paidearningRb, "Paid earning Yes radio button");
					//function.clickUsingwait(frequentlyusedearningRb, "Frequently Used earning Yes radio button");
					function.clickUsingJavascript(hourlyBasedearningRb, "Hourly Based Earning Yes radio button");
					// function.selectDropDownValue(ratedeterminefactordd, map.get("Rate Determination Factor").get(i).toString(), "Rate Determination Factor dropdown");
					function.clickUsingJavascript(ratedeterfactorarrowLink, "Rate Determination Factor dropdown");
					Thread.sleep(7000);

					driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("Rate Determination Factor").get(i).toString()+"')]")).click();

					Thread.sleep(7000);
					rateTxtbox.click();
					function.enterData(rateTxtbox, map.get("Rate").get(i).toString(), "Rate Textbox");
					function.clickUsingJavascript(nodisposableRb, "disposable income No radio button");
					//function.selectDropDownValue(taxableTypedd, map.get("Taxability Type").get(i).toString(), "Taxability Type dropdown");
					function.clickUsingJavascript(taxabilitytypearrowLink, "Taxability Type dropdown");
					function.scrollIntoElement(driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("Taxability Type").get(i).toString()+"')]")), "Scroll to taxability dropdown");
					function.clickUsingwait(driver.findElement(By.xpath("//div[starts-with(text(),'"+map.get("Taxability Type").get(i).toString()+"')]")), "Click on taxability type");
					
					
					//GA- A new mandatory field has been added. i.e. W2 Box.
					function.clickUsingJavascript(driver.findElement(By.xpath("//select[@name ='w2box']/following-sibling::span")), "Clicked on W2 Box drop down");
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='Box 7 - Social security tips']")), "Selected W2 Box type");

				}
				/*
				if(i==2)
				{

					function.clickUsingJavascript(earningtpearrowLink, "Earning Type dropdown");
					Thread.sleep(3000);
					driver.findElement(By.xpath("//ul[@id='earningType-menu'][@aria-hidden='false']/li[starts-with(.,'"+map.get("Earning Type").get(i).toString()+"')]")).click();

					//function.selectDropDownValue(earningTypedd, map.get("Earning Type").get(i).toString(), "Earning Type dropdown");
					function.enterData(earningNametxtbox, map.get("Earning Name").get(i).toString(), "Earning Name Textbox");
					function.enterData(displayOrderTxtbox, map.get("Display Order").get(i).toString(), "Display Order Textbox");
					function.clickUsingwait(frequentlyusedearningRb, "Frequently Used earning Yes radio button");
					function.clickUsingwait(yesdisposableRb, "disposable income Yes radio button");

				}
				
				*/


				function.clickUsingwait(saveexitbtn, "Save And exit button");
				Thread.sleep(3000);


			}

			flag=true;


		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;


	} 	




}
