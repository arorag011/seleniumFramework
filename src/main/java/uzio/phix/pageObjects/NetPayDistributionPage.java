package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class NetPayDistributionPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(.,'Setup')]")
	public WebElement paysetuplink;
	
	@FindBy(xpath = "//a[contains(text(),'Employees Payroll Setup')]")
	public WebElement employeepayrollsetupsidemenulink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Adam')]]/td/div/button[@class='hc-three-dots']")
	public WebElement adamthreedotlink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Adam')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Payroll Set Up')]")
	public WebElement adampayrollsetuplink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Aiken')]]/td/div/button[@class='hc-three-dots']")
	public WebElement aikenthreedotlink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Aiken')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Payroll Set Up')]")
	public WebElement aikenpayrollsetuplink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Aaron')]]/td/div/button[@class='hc-three-dots']")
	public WebElement aaronthreedotlink;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Aaron')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Payroll Set Up')]")
	public WebElement aaronpayrollsetuplink;
	
	
	@FindBy(xpath = "//a[contains(.,'Payment Method')]")
	public WebElement paymentmethodLink;
	
	
	
	@FindBy(xpath = "//button[contains(.,'Edit Payment Method Setup')]")
	public WebElement editpaymentmethodsetupbutton;
	
	
	@FindBy(xpath = "//label[@for='payDistributionMethodDollar']")
	public WebElement flatdollorrb;
	
	
	
	
	
	@FindBy(xpath = "//input[@name='routingNumber']")
	public WebElement routingnumber1txtbox;
	
	
	@FindBy(xpath = "//input[@name='routingNumber0']")
	public WebElement routingnumber2txtbox;
	
	
	@FindBy(xpath = "//input[@name='routingNumber1']")
	public WebElement routingnumber3txtbox;
	
	
	
	@FindBy(xpath = "//select[@id='accountType']/following-sibling::span/span[1]")
	public WebElement accounttype1arrowlink;
	
	@FindBy(xpath = "//select[@id='accountType0']/following-sibling::span/span[1]")
	public WebElement accounttype2arrowlink;
	
	@FindBy(xpath = "//select[@id='accountType1']/following-sibling::span/span[1]")
	public WebElement accounttype3arrowlink;
	
	
	@FindBy(xpath = "//input[@name='accountNumber']")
	public WebElement accountnumber1txtbox;
	
	@FindBy(xpath = "//input[@name='accountNumber0']")
	public WebElement accountnumber2txtbox;
	
	@FindBy(xpath = "//input[@name='accountNumber1']")
	public WebElement accountnumber3txtbox;
	
	
	@FindBy(xpath = "//input[@name='reAccountNumber']")
	public WebElement reaccountnumber1txtbox;
	
	@FindBy(xpath = "//input[@name='reAccountNumber0']")
	public WebElement reaccountnumber2txtbox;
	
	@FindBy(xpath = "//input[@name='reAccountNumber1']")
	public WebElement reaccountnumber3txtbox;
	
	
	
	@FindBy(xpath = "//input[@name='flatDollar_1']")
	public WebElement paycheckaccount1txtbox;
	
	@FindBy(xpath = "//input[@name='flatDollar0_1']")
	public WebElement paycheckaccount2txtbox;
	
	@FindBy(xpath = "//input[@name='flatDollar1_1']")
	public WebElement paycheckaccount3txtbox;
	
	
	@FindBy(id="accountPriority")
	public WebElement priority1txtbox;
	
	@FindBy(id="accountPriority0")
	public WebElement priority2txtbox;
	
	
	@FindBy(id="accountPriority1")
	public WebElement priority3txtbox;
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;
	
	
	
	
	
	@FindBy(xpath = "//button[contains(.,'Add Another Bank Account')]")
	public WebElement addanotherbankaccountbutton;
	
	@FindBy(id="percentage_1")
	public WebElement percentage1txtbox;
	
	@FindBy(id="percentage0_1")
	public WebElement percentage2txtbox;
	
	@FindBy(id="percentage1_1")
	public WebElement percentage3txtbox;
	
	@FindBy(xpath = "(//div[contains(text(),'Saving')])[1]")
	public WebElement savingaccount1link;
	
	@FindBy(xpath = "(//div[contains(text(),'Saving')])[2]")
	public WebElement savingaccount2link;
	
	@FindBy(xpath = "(//div[contains(text(),'Saving')])[3]")
	public WebElement savingaccount3link;
	
	@FindBy(xpath = "//input[@name='earning_2_4']")
	public WebElement earningtxtbox;

	

    ApplicationCommonFunction function=new ApplicationCommonFunction();

    /**
	 * Aiken Braden
	 */
	
	public void netpaydistributionPaycheckScenario2()
	{
		
		try {
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");
            NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
    		ApplicationCommonFunction.waitForElement(10);
    		function.scrollIntoElement(uipage.payrolliconimage, "Payroll main menu link");
            function.moveToElement(uipage.payrolliconimage, "Payroll main menu link");
			function.clickUsingJavascript(employeepayrollsetupsidemenulink, "Employee payroll setup");
			function.clickUsingJavascript(aikenthreedotlink, "Aiken three dot Link");
			function.clickUsingJavascript(aikenpayrollsetuplink, "Aiken payroll setup Link");
			function.clickUsingJavascript(paymentmethodLink, "Payment method Link");
			function.clickUsingJavascript(editpaymentmethodsetupbutton, "Edit payment method Link");
			function.clickUsingJavascript(flatdollorrb, "Flat dollor radio button");
			function.enterDataUsingwait(paycheckaccount1txtbox, maptestData.get("Paycheck Amount").get(0), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority1txtbox, maptestData.get("Priority").get(0), "Priority entered in textbox");
			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");
			

			function.enterDataUsingwait(routingnumber2txtbox, maptestData.get("Routing number").get(1), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype2arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount2link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber2txtbox, maptestData.get("Account Number").get(1), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber2txtbox,maptestData.get("Account Number").get(1), "re account number entered in textbox");
			function.enterDataUsingwait(paycheckaccount2txtbox, maptestData.get("Paycheck Amount").get(1), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority2txtbox, maptestData.get("Priority").get(1), "Priority entered in textbox");
			
			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");


			function.enterDataUsingwait(routingnumber3txtbox, maptestData.get("Routing number").get(2), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype3arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount3link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber3txtbox, maptestData.get("Account Number").get(2), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber3txtbox,maptestData.get("Account Number").get(2), "re account number entered in textbox");
			//function.enterDataUsingwait(paycheckaccount3txtbox, maptestData.get("Paycheck Amount").get(2), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority3txtbox, maptestData.get("Priority").get(2), "Priority entered in textbox");
			function.clickUsingJavascript(updatebutton, "update button");
			ApplicationCommonFunction.waitForElement(10);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	
	/**
	 * Adam Bar EE
	 */
	public void netpaydistributionPaycheckScenario1()
	{
		
		try {
			NewUIUXPayrollPage uiPage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario1");
			ApplicationCommonFunction.waitForElement(15);
			uiPage.payrollDashboard();
			function.clickUsingJavascript(paysetuplink, "employee payroll setup Link");
			function.scrollIntoElement(employeepayrollsetupsidemenulink, "");
			function.clickUsingJavascript(employeepayrollsetupsidemenulink, "Employee payroll setup");
			function.clickUsingJavascript(adamthreedotlink, "Adam three dot Link");
			function.clickUsingJavascript(adampayrollsetuplink, "Adam payroll setup Link");
			function.clickUsingJavascript(paymentmethodLink, "Payment method Link");
			
			function.clickUsingJavascript(editpaymentmethodsetupbutton, "Edit payment method Link");
			function.enterData(percentage1txtbox, maptestData.get("Paycheck Percentage").get(0), "Percentage entered in textbox");
			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");
			

			function.enterDataUsingwait(routingnumber2txtbox, maptestData.get("Routing number").get(1), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype2arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount2link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber2txtbox, maptestData.get("Account Number").get(1), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber2txtbox,maptestData.get("Account Number").get(1), "re account number entered in textbox");
			function.enterDataUsingwait(percentage2txtbox,maptestData.get("Paycheck Percentage").get(1), "Percentage entered in textbox");

			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");


			function.enterDataUsingwait(routingnumber3txtbox, maptestData.get("Routing number").get(2), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype3arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount3link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber3txtbox, maptestData.get("Account Number").get(2), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber3txtbox,maptestData.get("Account Number").get(2), "re account number entered in textbox");
			function.enterDataUsingwait(percentage3txtbox,maptestData.get("Paycheck Percentage").get(2), "Percentage entered in textbox");
			function.clickUsingJavascript(updatebutton, "update button");

			ApplicationCommonFunction.waitForElement(10);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void clickonPayrollDashboardSideMenu()
	{
		
		NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
        function.scrollIntoElement(uipage.payrolliconimage, "Payroll main menu link");
        function.moveToElement(uipage.payrolliconimage, "Payroll main menu link");
		function.clickUsingJavascript(uipage.payrolldashboardLink, "Payroll Dashboard menu link");

	}

	/**
	 * Aaron Bradley
	 */
	
	public void netpaydistributionPaycheckScenario3()
	{
		
		try {
			ApplicationCommonFunction.waitForElement(10);
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");
            NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
            function.scrollIntoElement(uipage.payrolliconimage, "Payroll main menu link");
            function.moveToElement(uipage.payrolliconimage, "Payroll main menu link");
			function.scrollIntoElement(employeepayrollsetupsidemenulink, "");
			function.clickUsingJavascript(employeepayrollsetupsidemenulink, "Employee payroll setup");
			function.clickUsingJavascript(aaronthreedotlink, "Aaron three dot Link");
			function.clickUsingJavascript(aaronpayrollsetuplink, "Aaron payroll setup Link");
			function.clickUsingJavascript(paymentmethodLink, "Payment method Link");
			function.clickUsingJavascript(editpaymentmethodsetupbutton, "Edit payment method Link");
			function.clickUsingJavascript(flatdollorrb, "Flat dollor radio button");
			function.enterDataUsingwait(paycheckaccount1txtbox, maptestData.get("Paycheck Amount").get(0), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority1txtbox, maptestData.get("Priority").get(0), "Priority entered in textbox");
			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");
			

			function.enterDataUsingwait(routingnumber2txtbox, maptestData.get("Routing number").get(1), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype2arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount2link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber2txtbox, maptestData.get("Account Number").get(1), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber2txtbox,maptestData.get("Account Number").get(1), "re account number entered in textbox");
			function.enterDataUsingwait(paycheckaccount2txtbox, maptestData.get("Paycheck Amount").get(1), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority2txtbox, maptestData.get("Priority").get(1), "Priority entered in textbox");
			
			function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");


			function.enterDataUsingwait(routingnumber3txtbox, maptestData.get("Routing number").get(2), "Routing number entered in textbox");
			function.clickUsingJavascript(accounttype3arrowlink, " Account type arrow link");
			function.clickUsingwait(savingaccount3link, "Add another bank Account link");

			function.enterDataUsingwait(accountnumber3txtbox, maptestData.get("Account Number").get(2), "account number entered in textbox");
			function.enterDataUsingwait(reaccountnumber3txtbox,maptestData.get("Account Number").get(2), "re account number entered in textbox");
			//function.enterDataUsingwait(paycheckaccount3txtbox, maptestData.get("Paycheck Amount").get(2), "Paycheck Amount entered in textbox");
			function.enterDataUsingwait(priority3txtbox, maptestData.get("Priority").get(2), "Priority entered in textbox");
			function.clickUsingJavascript(updatebutton, "update button");

			Thread.sleep(7000);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	
	public void enterAmountForAaron()
	{
		
		
		try {
			Actions action=new Actions(driver);
			earningtxtbox.click();
			action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
			action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
			earningtxtbox.sendKeys("300");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	public void adamEE()
	{
		
		try {
			
			netPayDistribution("Adam", "Adam");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void aikenEE()
	{
		
		try {
			
			netPayDistribution("Aiken", "Aiken");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void aaronEE()
	{
		
		try {
			
			netPayDistribution("Aaron", "Aaron");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	public void netPayDistribution(String ee1,String subSheetName)
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("paymentMethodForNetPay", subSheetName);

		try {
			
			
			int rowsize=driver.findElements(By.xpath("//div[contains(@class,'gutter10 ng-scope')]")).size();
			
			for(int i=1;i<=rowsize;i++)
			{
			List<String> list=new ArrayList<String>();
			int colsize=driver.findElements(By.xpath("(//div[contains(@class,'gutter10 ng-scope')])["+i+"]/div/div")).size();

			
			for(int j=1;j<=colsize;j++)
			{
				
				
			String text=driver.findElement(By.xpath("(//div[contains(@class,'gutter10 ng-scope')])["+i+"]/div/div["+j+"]")).getText();	
			list.add(text);	
			}
			map.put(i, list);
			
			
			
			}
			Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
		
			List<String> list1=map.get(1);
			List<String> list2=map.get(2);
			List<String> list3=map.get(3);
			List<String> list4=map.get(4);
			List<String> list5=map.get(5);
			list4.remove(0);
			list5.remove(0);
			List<String> row1 = Stream.of(list1,list4,list5)
	                .flatMap(Collection::stream)
	                .collect(Collectors.toList()); 
			uiMap.put(1, row1);
			uiMap.put(2, list2);
			uiMap.put(3, list3);
			
			if(uiMap.equals(data))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid for Net Pay distrinution For "+ee1+" EE ", ExtentColor.GREEN));
	
			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid for Net Pay distrinution For "+ee1+" EE ", ExtentColor.RED));

			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	

}

