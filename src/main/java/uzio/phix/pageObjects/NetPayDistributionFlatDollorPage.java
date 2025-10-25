package uzio.phix.pageObjects;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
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

public class NetPayDistributionFlatDollorPage extends BaseTestClass {




	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Employees')]")
	public WebElement eesidemenuLink;

	@FindBy(xpath = "//a[contains(.,'Adam Bar')]")
	public WebElement adambarLink;

	@FindBy(xpath = "//li/a[contains(text(),'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrolltabLink;

	@FindBy(xpath = "//a/span[contains(text(),'Payment Method')]")
	public WebElement paymentmethodLink;

	@FindBy(xpath = "//button[contains(text(),'Edit Payment Method Set Up')]")
	public WebElement editpaymentmethodLink;



	ApplicationCommonFunction function=new ApplicationCommonFunction();


	@FindBy(xpath = "//label[@for='payDistributionMethodDollar']")
	public WebElement flatdollorrb;

	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;

	@FindBy(xpath = "//p[contains(.,'Payment method Setup updated successfully.')]")
	public WebElement paymentmethodsavedsuccessfullytxt;

	public void flatDollorScenario1()
	{


		NetPayDistributionPage page=PageFactory.initElements(driver, NetPayDistributionPage.class);
		Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");

		function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
		function.clickUsingJavascript(adambarLink, "Adam Bar EE Link");
		function.clickUsingJavascript(payrolltabLink, "Payroll Tab Link");
		function.clickUsingJavascript(paymentmethodLink, "Payment method Link");
		function.clickUsingJavascript(editpaymentmethodLink, "Edit payment method Link");
		function.clickUsingJavascript(flatdollorrb, "Flat dollor radio button");


		function.enterDataUsingwait(page.routingnumber1txtbox, maptestData.get("Routing number").get(0), "Routing number entered in textbox");
		function.clickUsingJavascript(page.accounttype1arrowlink, " Account type arrow link");
		function.clickUsingwait(page.savingaccount1link, "Saving link");

		function.enterDataUsingwait(page.accountnumber1txtbox, maptestData.get("Account Number").get(0), "account number entered in textbox");
		function.enterDataUsingwait(page.reaccountnumber1txtbox,maptestData.get("Account Number").get(0), "re account number entered in textbox");
		function.enterDataUsingwait(page.priority1txtbox, maptestData.get("Priority").get(0), "Priority entered in textbox");

		function.clickUsingJavascript(updatebutton, "Update button");
		function.isElementPresent(paymentmethodsavedsuccessfullytxt, "Payment method Setup updated successfully.");



	}

	@FindBy(xpath = "//button[contains(.,'Add Another Bank Account')]")
	public WebElement addanotherbankaccountbutton;

	@FindBy(xpath = "//div[@class='popover-content']/span[contains(.,'Please enter a valid amount.')]")
	public WebElement validamountpopup;
	public void flatDollorScenario2()
	{

		Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");

		NetPayDistributionPage page=PageFactory.initElements(driver, NetPayDistributionPage.class);
		function.clickUsingJavascript(editpaymentmethodLink, "Edit payment method Link");
		function.clickUsingJavascript(flatdollorrb, "Flat dollor radio button");
		function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank account button");

		function.enterDataUsingwait(page.routingnumber2txtbox, maptestData.get("Routing number").get(1), "Routing number entered in textbox");
		function.clickUsingJavascript(page.accounttype2arrowlink, " Account type arrow link");
		function.clickUsingwait(page.savingaccount2link, "Add another bank Account link");

		function.enterDataUsingwait(page.accountnumber2txtbox, maptestData.get("Account Number").get(1), "account number entered in textbox");
		function.enterDataUsingwait(page.reaccountnumber2txtbox,maptestData.get("Account Number").get(1), "re account number entered in textbox");
		function.enterDataUsingwait(page.priority2txtbox, maptestData.get("Priority").get(1), "Priority entered in textbox");
		function.clickUsingJavascript(updatebutton, "Update button");
		function.isElementPresent(validamountpopup, " Please enter a valid amount .Pop up");

	}

	public void flatDollorScenario3()
	{
		Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");


		NetPayDistributionPage page=PageFactory.initElements(driver, NetPayDistributionPage.class);
		function.clickUsingJavascript(addanotherbankaccountbutton, "Add another bank Account link");
		function.enterDataUsingwait(page.paycheckaccount2txtbox, "15", "Paycheck Amount 15 entered in textbox");
		function.clickUsingJavascript(page.paycheckaccount1txtbox, "");
		function.moveToElement(page.paycheckaccount1txtbox, "");
		function.enterDataUsingwait(page.paycheckaccount1txtbox, "10", "Paycheck Amount 10 entered in textbox");


		function.enterDataUsingwait(page.routingnumber3txtbox, maptestData.get("Routing number").get(2), "Routing number entered in textbox");
		function.clickUsingJavascript(page.accounttype3arrowlink, " Account type arrow link");
		function.clickUsingwait(page.savingaccount3link, "Add another bank Account link");

		function.enterDataUsingwait(page.accountnumber3txtbox, maptestData.get("Account Number").get(2), "account number entered in textbox");
		function.enterDataUsingwait(page.reaccountnumber3txtbox,maptestData.get("Account Number").get(2), "re account number entered in textbox");
		function.enterDataUsingwait(page.priority3txtbox, maptestData.get("Priority").get(2), "Priority entered in textbox");

		function.clickUsingJavascript(updatebutton, "Update button");
		function.isElementPresent(paymentmethodsavedsuccessfullytxt, "Payment method Setup updated successfully.");



	}



	@FindBy(xpath = "//input[@class='customabc']")
	public WebElement datacb;

	@FindBy(xpath = "//input[@name='oneTimeDedAmount0']")
	public WebElement deductiontxtbox1;

	@FindBy(xpath = "//input[@name='oneTimeDedAmount1']")
	public WebElement deductiontxtbox2;

	@FindBy(xpath = "//input[@name='oneTimeDedAmount2']")
	public WebElement deductiontxtbox3;


	@FindBy(xpath = "//input[@name='oneTimeContrAmount0']")
	public WebElement contrtxtbox1;

	@FindBy(xpath = "//input[@name='oneTimeContrAmount1']")
	public WebElement contrtxtbox2;

	@FindBy(xpath = "//input[@name='oneTimeContrAmount2']")
	public WebElement contrtxtbox3;

	@FindBy(xpath = "//a[contains(.,'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//a[contains(.,'Regular Payroll Summary')]")
	public WebElement regularpayrollsummaryLink;	

	@FindBy(xpath = "(//button[contains(.,'Back')])[1]")
	public WebElement backbutton;

	public void flatDollorScenario5()
	{


		try {

			function.clickUsingJavascript(regularpayrollsummaryLink, "Regular Payroll Summar Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(backbutton, "Back button");
			Thread.sleep(17000);

			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");


			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Mileage reimbursement", "");
			Thread.sleep(3000);
			WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='Mileage reimbursement']]/div/div/input/.."));
			function.clickUsingwait(columndatacb, "");



			WebElement mileage=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(mileage, "");
			Thread.sleep(7000);
			Actions ac=new Actions(driver);
			ac.moveToElement(mileage).doubleClick(mileage).build().perform();
			function.enterDataUsingwait(datacb,"0", "0 hour");
			WebElement mileage1=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(mileage1, "");
			WebElement columndatacb1=driver.findElement(By.xpath("//div[span[text()='Mileage reimbursement']]/div/div/input/.."));

			function.clickUsingwait(columndatacb1, "");

			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Group Term Life Insurance", "");
			Thread.sleep(3000);
			WebElement lifeinsurance=driver.findElement(By.xpath("//div[span[text()='Group Term Life Insurance']]/div/div/input/.."));
			function.clickUsingwait(lifeinsurance, "");


			WebElement lifeinsurancetxtbox=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(lifeinsurancetxtbox, "");
			Thread.sleep(7000);
			ac.moveToElement(lifeinsurancetxtbox).doubleClick(lifeinsurancetxtbox).build().perform();
			function.enterDataUsingwait(datacb,"0", "0 ");


			WebElement lifeinsurancetxtbox2=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(lifeinsurancetxtbox2, "");

			WebElement lifeinsurancecb=driver.findElement(By.xpath("//div[span[text()='Group Term Life Insurance']]/div/div/input/.."));

			function.clickUsingwait(lifeinsurancecb, "");

			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Actions", "");
			Thread.sleep(3000);
			WebElement actions=driver.findElement(By.xpath("//div[span[text()='Actions']]/div/div/input/.."));
			function.clickUsingwait(actions, "");

			WebElement deduction=driver.findElement(By.xpath("(//span[contains(text(),'Ded')])[1]"));
			function.clickUsingwait(deduction, "");

			function.enterDataUsingwait(deductiontxtbox1, "1000", "1000 eneterd");
			function.enterDataUsingwait(deductiontxtbox2, "0", "0 entered");
			function.enterDataUsingwait(deductiontxtbox3, "0", "0 entered");
			function.clickUsingwait(savebutton, "Save button");
			Thread.sleep(10000);
			WebElement contribution=driver.findElement(By.xpath("(//span[contains(text(),'Contr')])[1]"));
			function.clickUsingwait(contribution, "");

			function.enterDataUsingwait(contrtxtbox1, "1000", "1000 eneterd");
			function.enterDataUsingwait(contrtxtbox2, "0", "0 entered");
			function.enterDataUsingwait(contrtxtbox3, "0", "0 entered");

			function.clickUsingwait(savebutton, "Save button");
			WebElement actions1=driver.findElement(By.xpath("//div[span[text()='Actions']]/div/div/input/.."));
			function.clickUsingwait(actions1, "");

			function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,"Regular Wage", "");
			Thread.sleep(3000);
			WebElement regularwage=driver.findElement(By.xpath("//div[span[text()='Regular Wage']]/div/div/input/.."));
			function.clickUsingwait(regularwage, "");



			WebElement regularwagetxtbxox1=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(regularwagetxtbxox1, "");
			Thread.sleep(7000);
			ac.moveToElement(regularwagetxtbxox1).doubleClick(regularwagetxtbxox1).build().perform();
			function.enterDataUsingwait(datacb,"1000", "1000");

			WebElement regularwagetxtbxox2=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(regularwagetxtbxox2, "");

			WebElement regularwage1=driver.findElement(By.xpath("//div[span[text()='Regular Wage']]/div/div/input/.."));

			function.clickUsingwait(regularwage1, "");
			PayrollRunGridVerificationALPage page = PageFactory.initElements(driver, PayrollRunGridVerificationALPage.class);
			page.clickOnContinueButton();
			page.clickOnContinueButton();
			Thread.sleep(15000);
			function.clickUsingwait(adameeLink, "Adam Bar Link");
			Thread.sleep(7000);
			WebElement elenetpay=driver.findElement(By.xpath("//div[div[contains(text(),'Total Net Pay')]]/div/span"));
			function.moveToElement(elenetpay, "");
			String netpaytext=driver.findElement(By.xpath("//div[div[contains(text(),'Total Net Pay')]]/div/span")).getText();
			getScreenshot("NetPayDistributionZero");
			if(netpaytext.equals("$0.00")) {

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Total  Net Pay UI ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to verify  Total Net Pay Amount in UI ", ExtentColor.RED));

			}

			WebElement ytdnetpay=driver.findElement(By.xpath("//div[div[contains(text(),'YTD Net Pay')]]/div[2]"));
			String actualYTDAmount=ytdnetpay.getText();

			if(actualYTDAmount.equals("$0.00")) {

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified YTD Net Pay UI ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Sucessfully Verified YTD Net Pay Amount in UI ", ExtentColor.RED));

			}
			Thread.sleep(7000);
			function.clickUsingJavascript(regularpayrollsummaryLink, "Regular Payroll Summar Link");
			Thread.sleep(7000);

			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);

			approvepage.clickonApprovePayroll();
			Thread.sleep(7000);
			approvepage.clickonYesButton();
			Thread.sleep(7000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//a[contains(.,'Adam')]")
	public WebElement adameeLink;


	public void unCheckEE()
	{

		WebElement elementee2=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[3]"));
		WebElement elementee3=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[4]"));
		WebElement elementee4=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[5]"));
		WebElement elementee5=driver.findElement(By.xpath("(//div[@class='ag-wrapper ag-input-wrapper ag-checkbox-input-wrapper ag-checked'])[6]"));
		function.clickUsingwait(elementee2, "");
		function.clickUsingwait(elementee3, "");
		function.clickUsingwait(elementee4, "");
		function.clickUsingwait(elementee5, "");
	}

	public void flatDollorScenario4()
	{
		try {



			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("paymentMethodForNetPay", "PaymentMethods_scenario2");

			function.clickUsingwait(adameeLink, "Adam Bar Link");

			String netpaytext=driver.findElement(By.xpath("//div[div[contains(text(),'Total Net Pay')]]/div/span")).getText();
			String netpay=netpaytext.replace("$", "").replace(",", "");
			getScreenshot("NetPayDistributionWithThreeAccount");
			double thirdaccountamount=Double.parseDouble(netpay)-10.00-15.00;

			DecimalFormat df = new DecimalFormat("#,###.00");

			String amount="$"+df.format(thirdaccountamount);

			WebElement firstaccount=driver.findElement(By.xpath("//div[div[contains(text(),'Savings')]][div[contains(text(),'"+maptestData.get("Routing number").get(0)+"')]][div[contains(text(),'"+maptestData.get("Account Number").get(0)+"')]]/div[contains(text(),'$10.0')]"));

			WebElement secondaccount=driver.findElement(By.xpath("//div[div[contains(text(),'Savings')]][div[contains(text(),'"+maptestData.get("Routing number").get(1)+"')]][div[contains(text(),'"+maptestData.get("Account Number").get(1)+"')]]/div[contains(text(),'$15.0')]"));

			WebElement thirdaccount=driver.findElement(By.xpath("//div[div[contains(text(),'Savings')]][div[contains(text(),'"+maptestData.get("Routing number").get(2)+"')]][div[contains(text(),'"+maptestData.get("Account Number").get(2)+"')]]/div[contains(text(),'"+amount+"')]"));

			WebElement ytdnetpay=driver.findElement(By.xpath("//div[div[contains(text(),'YTD Net Pay')]]/div[2]"));
			String actualYTDAmount=ytdnetpay.getText();

			function.isElementPresent(firstaccount, "$10.00 is displaying with routing and First account details");
			function.isElementPresent(secondaccount, "$15.00 is displaying with routing and Second account details");
			function.isElementPresent(thirdaccount, ""+amount+" is displaying with routing and Third account details");
			if(actualYTDAmount.equals(netpaytext)) {

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified YTD Net Pay UI "+netpaytext, ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To  Verify YTD Net Pay Amount in UI "+netpaytext, ExtentColor.RED));

			}


		} catch (Exception e) {
			e.printStackTrace();
		}


	}







}
